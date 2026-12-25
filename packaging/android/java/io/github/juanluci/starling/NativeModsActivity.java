package io.github.juanluci.starling;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.text.InputType;
import android.view.Gravity;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/**
 * Visual manager for the private native mods folder (files/native).
 * Supports activating/deactivating already-compiled builds without deleting or recompiling,
 * and importing builds from /storage/emulated/0/StarlingPreview/native-import/.
 */
public final class NativeModsActivity extends Activity {
    private static final String ROOT = "native";
    private static final String SHARED_IMPORT = "/storage/emulated/0/StarlingPreview/native-import";
    private static final int ADD = 1, IMPORT_ZIP = 2, EXPORT = 3;
    private static final long MAX_TEXT = 512 * 1024;

    private File root, current, exporting;
    private final List<File> entries = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private TextView path;
    private boolean busy, cut;
    private final List<File> selected = new ArrayList<>();
    private final List<File> clipboard = new ArrayList<>();
    /** Files NativeMods.java needs; the manager never changes them directly from the list. */
    private static final List<String> SYSTEM = Arrays.asList("current", "apk", "for", "starts");

    private interface Job { void run() throws IOException; }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        root = new File(getFilesDir(), ROOT);
        root.mkdirs();
        current = root;
        if (state != null) {
            current = new File(state.getString("current", root.getPath()));
            String file = state.getString("exporting");
            if (file != null) exporting = new File(file);
        }

        LinearLayout screen = new LinearLayout(this);
        screen.setOrientation(LinearLayout.VERTICAL);
        screen.setFitsSystemWindows(true);
        path = new TextView(this);
        path.setPadding(24, 24, 24, 8);
        screen.addView(path);

        LinearLayout bar = new LinearLayout(this);
        button(bar, "Voltar", this::up);
        button(bar, "Importar pasta", this::importShared);
        button(bar, "Adicionar", () -> pick(ADD, "*/*"));
        button(bar, "Importar ZIP", () -> pick(IMPORT_ZIP, "application/zip"));
        button(bar, "Exportar pasta", () -> export(current));
        button(bar, "Novo arquivo", () -> ask("Novo arquivo", "", name -> {
            if (!child(current, name).createNewFile()) throw new IOException("Já existe");
        }));
        button(bar, "Nova pasta", () -> ask("Nova pasta", "", name -> {
            if (!child(current, name).mkdir()) throw new IOException("Já existe");
        }));
        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.addView(bar);
        screen.addView(scroll);

        LinearLayout tools = new LinearLayout(this);
        button(tools, "Todos", () -> {
            selected.clear();
            selected.addAll(entries);
            refresh();
        });
        button(tools, "Copiar", () -> hold(false));
        button(tools, "Recortar", () -> hold(true));
        button(tools, "Colar", this::paste);
        button(tools, "Apagar", () -> {
            List<File> chosen = new ArrayList<>(selected);
            if (!chosen.isEmpty()) work(() -> {
                for (File file : chosen) trash(file);
            });
        });
        button(tools, "Mais", () -> {
            if (selected.size() == 1) menu(selected.get(0));
            else toast("Selecione um item (toque longo)");
        });
        button(tools, "Lixeira", this::showTrash);
        button(tools, "Buscar", () -> ask("Buscar nome", "", this::search));
        HorizontalScrollView second = new HorizontalScrollView(this);
        second.addView(tools);
        screen.addView(second);

        ListView list = new ListView(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<String>());
        list.setAdapter(adapter);
        list.setOnItemClickListener((p, v, position, id) -> {
            File file = entries.get(position);
            if (!selected.isEmpty()) {
                toggle(file);
            } else if (isBuildDir(file)) {
                buildMenu(file);
            } else if (file.isDirectory() && !link(file)) {
                current = file;
                refresh();
            } else {
                menu(file);
            }
        });
        list.setOnItemLongClickListener((p, v, position, id) -> {
            toggle(entries.get(position));
            return true;
        });
        screen.addView(list);
        setContentView(screen);
        refresh();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putString("current", current.getPath());
        if (exporting != null) state.putString("exporting", exporting.getPath());
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        if (current.equals(root)) super.onBackPressed();
        else up();
    }

    private void up() {
        if (!current.equals(root)) current = current.getParentFile();
        refresh();
    }

    private String activeKey() {
        File f = new File(root, "current");
        if (!f.isFile()) return null;
        try {
            return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            return null;
        }
    }

    private boolean isBuildDir(File file) {
        return current.equals(root)
                && file.isDirectory()
                && !link(file)
                && new File(file, NativeMods.LIBRARY).isFile();
    }

    private String currentVersion() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    private void activateBuild(File build) throws IOException {
        String key = build.getName();
        String version = currentVersion();
        String stamp = NativeMods.stamp(this);
        if (version != null) {
            Files.write(new File(build, "for").toPath(), version.getBytes(StandardCharsets.UTF_8));
        }
        if (stamp != null) {
            Files.write(new File(build, "apk").toPath(), stamp.getBytes(StandardCharsets.UTF_8));
        }
        Files.write(new File(root, "current").toPath(), key.getBytes(StandardCharsets.UTF_8));
        new File(root, "starts").delete();
        new File(root, "notice").delete();
    }

    private void deactivateBuild() {
        new File(root, "current").delete();
        new File(root, "starts").delete();
    }

    private void buildMenu(File build) {
        boolean active = build.getName().equals(activeKey());
        String[] actions = {
            active ? "Desativar" : "Ativar",
            "Abrir pasta",
            "Exportar",
            "Renomear",
            "Apagar"
        };
        new AlertDialog.Builder(this)
                .setTitle(build.getName() + (active ? " (Ativo)" : " (Desativado)"))
                .setItems(actions, (d, which) -> {
                    if (which == 0) {
                        work(() -> {
                            if (active) deactivateBuild();
                            else activateBuild(build);
                        });
                    } else if (which == 1) {
                        current = build;
                        refresh();
                    } else if (which == 2) {
                        export(build);
                    } else if (which == 3) {
                        ask("Renomear", build.getName(), name -> {
                            File target = child(build.getParentFile(), name);
                            if (target.exists() || !build.renameTo(target)) throw new IOException("Não renomeou");
                        });
                    } else {
                        work(() -> trash(build));
                    }
                }).show();
    }

    private void importShared() {
        File src = new File(SHARED_IMPORT);
        if (!src.isDirectory()) {
            toast("Pasta não encontrada: " + SHARED_IMPORT);
            return;
        }
        work(() -> {
            File[] items = src.listFiles();
            if (items == null || items.length == 0) {
                throw new IOException("Pasta de importação vazia");
            }
            for (File item : items) {
                if (link(item)) continue;
                File target = free(root, item.getName());
                copy(item, target);
            }
        });
    }

    private void refresh() {
        if (!current.isDirectory()) current = root;
        File[] files = current.listFiles();
        if (files == null) files = new File[0];
        Arrays.sort(files, (a, b) -> a.isDirectory() != b.isDirectory()
                ? (a.isDirectory() ? -1 : 1) : a.getName().compareToIgnoreCase(b.getName()));
        selected.removeIf(file -> !file.exists() || !current.equals(file.getParentFile()));
        entries.clear();
        adapter.clear();
        String active = activeKey();
        for (File file : files) {
            entries.add(file);
            String prefix = selected.contains(file) ? "✔ " : "";
            if (isBuildDir(file)) {
                String status = file.getName().equals(active) ? " [ATIVO]" : " [DESATIVADO]";
                adapter.add(prefix + "🧩 " + file.getName() + status);
            } else if (file.isDirectory()) {
                adapter.add(prefix + "📁 " + file.getName());
            } else {
                adapter.add(prefix + "📄 " + file.getName() + "  (" + (file.length() + 1023) / 1024 + " KB)");
            }
        }
        path.setText(ROOT + current.getPath().substring(root.getPath().length())
                + (files.length == 0 ? "  (vazia)" : ""));
    }

    private void button(LinearLayout bar, String text, Runnable action) {
        Button button = new Button(this);
        button.setText(text);
        button.setOnClickListener(v -> { if (!busy) action.run(); });
        bar.addView(button);
    }

    private void menu(File file) {
        if (system(file)) {
            toast("Arquivo do sistema: protegido");
            return;
        }
        String[] actions = {"Editar", "Exportar", "Renomear", "Apagar"};
        new AlertDialog.Builder(this).setTitle(file.getName()).setItems(actions, (d, which) -> {
            if (which == 0) edit(file);
            else if (which == 1) export(file);
            else if (which == 2) ask("Renomear", file.getName(), name -> {
                File target = child(file.getParentFile(), name);
                if (target.exists() || !file.renameTo(target)) throw new IOException("Não renomeou");
            });
            else work(() -> trash(file));
        }).show();
    }

    private void toggle(File file) {
        if (!selected.remove(file)) selected.add(file);
        refresh();
    }

    private boolean system(File file) {
        return SYSTEM.contains(file.getName()) && !file.isDirectory();
    }

    private void hold(boolean move) {
        if (selected.isEmpty()) return;
        clipboard.clear();
        for (File file : selected) {
            if (!system(file)) clipboard.add(file);
        }
        cut = move;
        selected.clear();
        refresh();
        toast(clipboard.size() + " item(ns). Abra o destino e toque em Colar");
    }

    private void paste() {
        List<File> items = new ArrayList<>(clipboard);
        File folder = current;
        boolean move = cut;
        if (items.isEmpty()) return;
        if (move) clipboard.clear();
        work(() -> {
            for (File file : items) {
                if ((folder.getPath() + "/").startsWith(file.getPath() + "/")) {
                    throw new IOException("Não dá para colar uma pasta dentro dela mesma");
                }
                if (move && folder.equals(file.getParentFile())) continue;
                File target = free(folder, file.getName());
                if (move) Files.move(file.toPath(), target.toPath());
                else copy(file, target);
            }
        });
    }

    private static File free(File folder, String name) throws IOException {
        File target = child(folder, name);
        for (int i = 2; target.exists(); i++) target = child(folder, i + "-" + name);
        return target;
    }

    private static void copy(File from, File to) throws IOException {
        if (link(from)) return;
        if (!from.isDirectory()) {
            Files.copy(from.toPath(), to.toPath());
            return;
        }
        Files.createDirectory(to.toPath());
        File[] files = from.listFiles();
        if (files == null) throw new IOException("Não foi possível ler " + from.getName());
        for (File file : files) copy(file, new File(to, file.getName()));
    }

    private File bin() {
        return new File(getFilesDir(), "native-trash");
    }

    private void trash(File file) throws IOException {
        if (system(file)) return;
        if (file.getName().equals(activeKey()) && current.equals(root)) {
            deactivateBuild();
        }
        File slot = new File(bin(), Long.toString(System.nanoTime()));
        File data = new File(slot, "data");
        if (!data.mkdirs()) throw new IOException("Lixeira indisponível");
        Files.write(new File(slot, "origin").toPath(),
                file.getPath().getBytes(StandardCharsets.UTF_8));
        Files.move(file.toPath(), new File(data, file.getName()).toPath());
    }

    private void showTrash() {
        List<File> items = new ArrayList<>();
        List<String> names = new ArrayList<>();
        File[] slots = bin().listFiles();
        if (slots != null) {
            for (File slot : slots) {
                File[] data = new File(slot, "data").listFiles();
                if (data == null || data.length == 0) continue;
                items.add(data[0]);
                names.add(data[0].getName());
            }
        }
        new AlertDialog.Builder(this).setTitle("Lixeira: toque para restaurar")
                .setItems(names.toArray(new String[0]), (d, which) -> work(() -> restore(items.get(which))))
                .setNeutralButton("Esvaziar", (d, w) -> new AlertDialog.Builder(this)
                        .setMessage("Apagar tudo da lixeira para sempre?")
                        .setPositiveButton("Apagar", (a, b) -> work(() -> {
                            if (bin().exists()) delete(bin());
                        }))
                        .setNegativeButton("Cancelar", null).show())
                .setNegativeButton("Fechar", null).show();
    }

    private void restore(File item) throws IOException {
        File slot = item.getParentFile().getParentFile();
        File origin = new File(new String(Files.readAllBytes(new File(slot, "origin").toPath()),
                StandardCharsets.UTF_8));
        File folder = origin.getParentFile();
        folder.mkdirs();
        Files.move(item.toPath(), free(folder, origin.getName()).toPath());
        delete(slot);
    }

    private void search(String query) throws IOException {
        List<File> found = new ArrayList<>();
        find(root, query.toLowerCase(java.util.Locale.ROOT), found);
        runOnUiThread(() -> {
            String[] names = new String[found.size()];
            for (int i = 0; i < names.length; i++) {
                names[i] = found.get(i).getPath().substring(root.getPath().length() + 1);
            }
            new AlertDialog.Builder(this).setTitle(names.length + " resultado(s)")
                    .setItems(names, (d, which) -> {
                        current = found.get(which).getParentFile();
                        selected.clear();
                        selected.add(found.get(which));
                        refresh();
                    }).show();
        });
    }

    private static void find(File folder, String query, List<File> found) {
        File[] files = folder.listFiles();
        if (files == null) return;
        for (File file : files) {
            if (file.getName().toLowerCase(java.util.Locale.ROOT).contains(query)) found.add(file);
            if (file.isDirectory() && !link(file)) find(file, query, found);
        }
    }

    private interface Named { void accept(String name) throws IOException; }

    private void ask(String title, String initial, Named action) {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setText(initial);
        new AlertDialog.Builder(this).setTitle(title).setView(input)
                .setPositiveButton("OK", (d, w) -> work(() -> action.accept(input.getText().toString())))
                .setNegativeButton("Cancelar", null).show();
    }

    private void edit(File file) {
        if (!file.isFile() || link(file) || file.length() > MAX_TEXT) {
            toast("Só é possível editar arquivos de texto até 512 KB");
            return;
        }
        String text;
        try {
            text = StandardCharsets.UTF_8.newDecoder()
                    .decode(ByteBuffer.wrap(Files.readAllBytes(file.toPath()))).toString();
        } catch (IOException e) {
            toast("Arquivo binário: exporte ou substitua");
            return;
        }
        if (text.indexOf('\0') >= 0) {
            toast("Arquivo binário: exporte ou substitua");
            return;
        }
        EditText editor = new EditText(this);
        editor.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE
                | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        editor.setGravity(Gravity.TOP);
        editor.setTypeface(Typeface.MONOSPACE);
        editor.setText(text);
        AlertDialog dialog = new AlertDialog.Builder(this).setTitle(file.getName()).setView(editor)
                .setPositiveButton("Salvar", (d, w) -> work(() -> {
                    File temp = File.createTempFile("edit", ".tmp", getCacheDir());
                    Files.write(temp.toPath(), editor.getText().toString().getBytes(StandardCharsets.UTF_8));
                    Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }))
                .setNegativeButton("Cancelar", null).create();
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
    }

    private void pick(int request, String type) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE).setType(type)
                .putExtra(Intent.EXTRA_ALLOW_MULTIPLE, request == ADD);
        startActivityForResult(intent, request);
    }

    private void export(File file) {
        exporting = file;
        boolean zip = file.isDirectory();
        startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE)
                .setType(zip ? "application/zip" : "application/octet-stream")
                .putExtra(Intent.EXTRA_TITLE, file.getName() + (zip ? ".zip" : "")), EXPORT);
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (result != RESULT_OK || data == null) return;
        Uri uri = data.getData();
        if (request == EXPORT && exporting != null && uri != null) {
            File source = exporting;
            work(() -> {
                try (OutputStream out = getContentResolver().openOutputStream(uri, "wt")) {
                    if (out == null) throw new IOException("Destino indisponível");
                    if (!source.isDirectory()) {
                        Files.copy(source.toPath(), out);
                        return;
                    }
                    try (ZipOutputStream zip = new ZipOutputStream(out)) {
                        zip(zip, source, "");
                    }
                }
            });
        } else if (request == ADD) {
            List<Uri> uris = new ArrayList<>();
            if (data.getClipData() != null) {
                for (int i = 0; i < data.getClipData().getItemCount(); i++) {
                    uris.add(data.getClipData().getItemAt(i).getUri());
                }
            } else if (uri != null) {
                uris.add(uri);
            }
            File folder = current;
            work(() -> {
                for (Uri one : uris) add(one, folder);
            });
        } else if (request == IMPORT_ZIP && uri != null) {
            File folder = current;
            new AlertDialog.Builder(this)
                    .setMessage("Arquivos com o mesmo nome serão substituídos. Importar?")
                    .setPositiveButton("Importar", (d, w) -> work(() -> unzip(uri, folder)))
                    .setNegativeButton("Cancelar", null).show();
        }
    }

    private void add(Uri uri, File folder) throws IOException {
        String name = "arquivo";
        try (Cursor cursor = getContentResolver().query(uri,
                new String[] {OpenableColumns.DISPLAY_NAME}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()) name = cursor.getString(0);
        }
        File target = child(folder, name);
        for (int i = 2; target.exists(); i++) target = child(folder, i + "-" + name);
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) throw new IOException("Origem indisponível");
            Files.copy(in, target.toPath());
        }
    }

    private void unzip(Uri uri, File folder) throws IOException {
        String base = folder.getCanonicalPath() + File.separator;
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) throw new IOException("Origem indisponível");
            ZipInputStream zip = new ZipInputStream(in);
            for (ZipEntry entry; (entry = zip.getNextEntry()) != null; ) {
                File target = new File(folder, entry.getName());
                if (!target.getCanonicalPath().startsWith(base)) {
                    throw new IOException("Caminho inválido no ZIP: " + entry.getName());
                }
                if (entry.isDirectory()) {
                    target.mkdirs();
                } else {
                    target.getParentFile().mkdirs();
                    Files.copy(zip, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
            }
        }
    }

    private static void zip(ZipOutputStream out, File folder, String prefix) throws IOException {
        File[] files = folder.listFiles();
        if (files == null) throw new IOException("Não foi possível ler " + folder.getName());
        for (File file : files) {
            if (link(file)) continue;
            String name = prefix + file.getName();
            if (file.isDirectory()) {
                out.putNextEntry(new ZipEntry(name + "/"));
                out.closeEntry();
                zip(out, file, name + "/");
            } else {
                out.putNextEntry(new ZipEntry(name));
                Files.copy(file.toPath(), out);
                out.closeEntry();
            }
        }
    }

    private static boolean link(File file) {
        return Files.isSymbolicLink(file.toPath());
    }

    private static File child(File folder, String name) throws IOException {
        if (name.isEmpty() || name.equals(".") || name.equals("..") || name.indexOf('/') >= 0) {
            throw new IOException("Nome inválido");
        }
        return new File(folder, name);
    }

    private static void delete(File file) throws IOException {
        if (file.isDirectory() && !link(file)) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File one : files) delete(one);
            }
        }
        Files.delete(file.toPath());
    }

    private void work(Job job) {
        if (busy) return;
        busy = true;
        toast("Processando...");
        new Thread(() -> {
            String message = "Pronto";
            try {
                job.run();
            } catch (IOException | RuntimeException e) {
                message = "Erro: " + e.getMessage();
            }
            String done = message;
            runOnUiThread(() -> {
                busy = false;
                toast(done);
                refresh();
            });
        }).start();
    }

    private void toast(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }
}

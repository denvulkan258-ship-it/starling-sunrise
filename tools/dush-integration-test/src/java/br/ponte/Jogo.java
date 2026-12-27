package br.ponte;

/**
 * Classe Java que expõe métodos nativos para o Rust chamar de volta.
 * O Rust registra esses métodos nativos via register_native_methods.
 */
public class Jogo {

    public static native void enviarMensagem(String msg);
    public static native double jogadorX();
    public static native double jogadorY();

    public static void enviar(String msg) {
        enviarMensagem(msg);
    }
}

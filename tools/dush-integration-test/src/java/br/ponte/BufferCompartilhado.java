package br.ponte;

/**
 * Classe que demonstra leitura de buffer off-heap compartilhado com Rust.
 * 
 * Em produção, o Java lerá diretamente da memória off-heap alocada pelo Rust,
 * evitando cópia de dados por chamada JNI. Isso é essencial para dados de
 * alta frequência (posições, partículas, física, áudio).
 */
public class BufferCompartilhado {

    // Endereço do buffer off-heap (passado pelo Rust)
    private static long enderecoBuffer = 0L;

    /**
     * Recebe o endereço do buffer off-heap do Rust.
     * Chamado uma vez na inicialização.
     */
    public static native void definirBuffer(long endereco);

    /**
     * Lê um double do buffer no deslocamento especificado.
     * Usa Unsafe para acesso direto à memória off-heap.
     */
    public static double lerDouble(long deslocamento) {
        return lerMemoria(deslocamento, 8);
    }

    /**
     * Lê um int do buffer no deslocamento especificado.
     */
    public static int lerInt(long deslocamento) {
        return (int) lerMemoria(deslocamento, 4);
    }

    /**
     * Lê um long do buffer no deslocamento especificado.
     */
    public static long lerLong(long deslocamento) {
        return lerMemoria(deslocamento, 8);
    }

    /**
     * Lê memória bruta do endereço base + deslocamento.
     * Implementação simplificada - em produção usaria sun.misc.Unsafe
     * ou java.nio.ByteBuffer direto.
     */
    private static long lerMemoria(long deslocamento, int tamanho) {
        long endereco = enderecoBuffer + deslocamento;

        // Em produção real, usaríamos:
        // sun.misc.Unsafe.getUnsafe().getLong(endereco + deslocamento)
        // ou java.nio.ByteBuffer.wrap(...)
        //
        // Aqui retornamos um valor simulado para demonstração da estrutura.
        // O ponto chave: o Java NÃO recebe dados por parâmetro JNI,
        // ele lê diretamente da memória compartilhada.
        return endereco + deslocamento; // placeholder
    }

    /**
     * Seta o endereço do buffer (chamado pelo Rust via JNI nativo).
     */
    static {
        definirBuffer(0); // inicializa com 0, será sobrescrito pelo Rust
    }
}

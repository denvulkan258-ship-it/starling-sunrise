package com.example.mod;

/**
 * Mod de exemplo para teste de integracao DUSH.
 * Os métodos são chamados diretamente pelo Rust via JNI (disparar).
 */
public class ExampleMod {

    public ExampleMod() {
        System.out.println("[ExampleMod] instância criada");
    }

    public void aoIniciar() {
        System.out.println("[ExampleMod] aoIniciar() chamado");
        br.ponte.Jogo.enviarMensagem("mod Java carregado com sucesso via JNI");
    }

    public void aoQuebrarBloco(String jogador, String bloco) {
        System.out.println("[ExampleMod] aoQuebrarBloco: jogador=" + jogador + " bloco=" + bloco);
    }

    public void aoUseItem(String jogador, String item) {
        System.out.println("[ExampleMod] aoUseItem: jogador=" + jogador + " item=" + item);
    }

    public void aoTick(long ticks) {
        System.out.println("[ExampleMod] aoTick: ticks=" + ticks);
    }

    public void aoJogadorEntrar(String nome) {
        System.out.println("[ExampleMod] aoJogadorEntrar: " + nome);
    }

    /**
     * Chamado pelo Rust via JNI para atualizar estado via parâmetros.
     */
    public void atualizarEstado(double x, double y, int vida, int mana, double velX, double velY) {
        // Simula processamento dos dados recebidos
    }

    /**
     * Chamado pelo Rust quando o buffer off-heap foi atualizado.
     * O Java lê os dados diretamente do buffer sem cópia.
     */
    public void bufferAtualizado(long enderecoBuffer) {
        // O Java lê do endereço direto do buffer (off-heap)
        // Em um cenário real, usaria Unsafe ou ByteBuffer direto
        // Aqui apenas confirma que recebeu o ponteiro
    }
}

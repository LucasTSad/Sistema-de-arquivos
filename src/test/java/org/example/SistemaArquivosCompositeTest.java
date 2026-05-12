package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaArquivosCompositeTest {

    @Test
    void arquivoRetornaNomeCorreto() {
        Arquivo arq = new Arquivo("relatorio.pdf", 2048);
        assertEquals("relatorio.pdf", arq.getNome());
    }

    @Test
    void arquivoRetornaTamanhoCorreto() {
        Arquivo arq = new Arquivo("foto.jpg", 5000);
        assertEquals(5000, arq.getTamanhoBytes());
    }

    @Test
    void arquivoComTamanhoZeroEValido() {
        Arquivo arq = new Arquivo("vazio.txt", 0);
        assertEquals(0, arq.getTamanhoBytes());
    }

    @Test
    void arquivoNomeNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Arquivo(null, 100));
    }

    @Test
    void arquivoTamanhoNegativoLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Arquivo("teste.txt", -1));
    }

    // -- Pasta vazia ------------------------------------------------------

    @Test
    void pastaVaziaTemTamanhoZero() {
        Pasta pasta = new Pasta("documentos");
        assertEquals(0, pasta.getTamanhoBytes());
    }

    @Test
    void pastaVaziaTemZeroFilhos() {
        Pasta pasta = new Pasta("documentos");
        assertEquals(0, pasta.totalFilhos());
    }

    @Test
    void pastaNomeNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pasta(null));
    }

    // -- Pasta com arquivos -----------------------------------------------

    @Test
    void pastaComUmArquivoRetornaTamanhoDoArquivo() {
        Pasta pasta = new Pasta("docs");
        pasta.adicionar(new Arquivo("nota.txt", 1024));
        assertEquals(1024, pasta.getTamanhoBytes());
    }

    @Test
    void pastaComDoisArquivosSomaTamanhos() {
        Pasta pasta = new Pasta("imgs");
        pasta.adicionar(new Arquivo("foto1.jpg", 3000));
        pasta.adicionar(new Arquivo("foto2.jpg", 2000));
        assertEquals(5000, pasta.getTamanhoBytes());
    }

    @Test
    void adicionarArquivoAumentaContagem() {
        Pasta pasta = new Pasta("src");
        pasta.adicionar(new Arquivo("Main.java", 500));
        assertEquals(1, pasta.totalFilhos());
    }

    @Test
    void removerArquivoDiminuiContagem() {
        Pasta pasta = new Pasta("src");
        Arquivo arq = new Arquivo("Main.java", 500);
        pasta.adicionar(arq);
        pasta.remover(arq);
        assertEquals(0, pasta.totalFilhos());
    }

    // -- Composicao recursiva ---------------------------------------------

    @Test
    void pastaComSubpastaSomaTamanhosRecursivamente() {
        Pasta raiz = new Pasta("raiz");
        Pasta sub  = new Pasta("sub");
        sub.adicionar(new Arquivo("a.txt", 1000));
        sub.adicionar(new Arquivo("b.txt", 2000));
        raiz.adicionar(new Arquivo("c.txt", 500));
        raiz.adicionar(sub);
        // 500 + 1000 + 2000 = 3500
        assertEquals(3500, raiz.getTamanhoBytes());
    }

    @Test
    void arvoreCompletaCalculaTamanhoCorreto() {
        Pasta raiz     = new Pasta("projeto");
        Pasta src      = new Pasta("src");
        Pasta recursos = new Pasta("recursos");

        src.adicionar(new Arquivo("Main.java",   800));
        src.adicionar(new Arquivo("App.java",    600));
        recursos.adicionar(new Arquivo("logo.png",  4000));
        recursos.adicionar(new Arquivo("style.css",  200));
        raiz.adicionar(new Arquivo("README.md",  300));
        raiz.adicionar(src);
        raiz.adicionar(recursos);

        // 300 + 800 + 600 + 4000 + 200 = 5900
        assertEquals(5900, raiz.getTamanhoBytes());
    }

    @Test
    void subpastaEhTratadaComoComponente() {
        Pasta raiz = new Pasta("raiz");
        Pasta sub  = new Pasta("sub");
        raiz.adicionar(sub);
        // Pasta e ComponenteSistema — polimorfismo do Composite
        ComponenteSistema comp = raiz.getFilhos().get(0);
        assertEquals("sub", comp.getNome());
    }

    @Test
    void pastaEArquivoSaoTratadosUniformemente() {
        Pasta pasta      = new Pasta("dir");
        Arquivo arquivo  = new Arquivo("file.txt", 100);
        pasta.adicionar(arquivo);

        // Ambos sao ComponenteSistema
        ComponenteSistema compPasta   = pasta;
        ComponenteSistema compArquivo = arquivo;

        assertNotNull(compPasta.getNome());
        assertNotNull(compArquivo.getNome());
        assertTrue(compPasta.getTamanhoBytes() >= 0);
        assertTrue(compArquivo.getTamanhoBytes() >= 0);
    }
}
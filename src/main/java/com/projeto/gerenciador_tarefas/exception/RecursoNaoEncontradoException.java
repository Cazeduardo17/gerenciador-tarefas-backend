package com.projeto.gerenciador_tarefas.exception;

public class RecursoNaoEncontradoException
        extends RuntimeException {

    public RecursoNaoEncontradoException(
            String mensagem) {

        super(mensagem);
    }
}


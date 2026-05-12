package collection;

import java.util.ArrayList;
import java.util.List;

import iterator.FilaAtendimentoIterator;
import iterator.IteratorSenha;
import model.SenhaAtendimento;

public class FilaAtendimento {

    private List<SenhaAtendimento> senhas;

    public FilaAtendimento() {
        this.senhas = new ArrayList<>();
    }

    public void adicionarSenha(SenhaAtendimento senha) {
        senhas.add(senha);
    }

    public IteratorSenha criarIterator() {
        return new FilaAtendimentoIterator(senhas);
    }
}
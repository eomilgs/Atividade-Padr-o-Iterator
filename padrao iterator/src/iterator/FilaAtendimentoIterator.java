package iterator;

import java.util.List;
import model.SenhaAtendimento;

public class FilaAtendimentoIterator implements IteratorSenha {

    private List<SenhaAtendimento> senhas;
    private int posicao = 0;

    public FilaAtendimentoIterator(List<SenhaAtendimento> senhas) {
        this.senhas = senhas;
    }

    @Override
    public boolean hasNext() {
        return posicao < senhas.size();
    }

    @Override
    public SenhaAtendimento next() {
        if (hasNext()) {
            return senhas.get(posicao++);
        }
        return null;
    }
}
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MeuDiarioDeFerias {

    private List<AtividadeDeFerias> atividades = new ArrayList<>();

    public void adicionar(AtividadeDeFerias atividade) {
        atividades.add(atividade);
    }

    public List<AtividadeDeFerias> listar() {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("Nenhuma atividade cadastrada.");
        }
        return atividades;
    }

    public List<AtividadeDeFerias> pesquisarPorTag(String tag) {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("Nenhuma atividade cadastrada.");
        }

        List<AtividadeDeFerias> resultado = new ArrayList<>();

        for (AtividadeDeFerias a : atividades) {
            if (a.getTag().equalsIgnoreCase(tag)) {
                resultado.add(a);
            }
        }

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma atividade encontrada para essa tag.");
        }

        return resultado;
    }

    public List<AtividadeDeFerias> listarOrdenadoPorNota() {
        if (atividades.isEmpty()) {
            throw new IllegalStateException("Nenhuma atividade cadastrada.");
        }

        List<AtividadeDeFerias> copia = new ArrayList<>(atividades);

        copia.sort(Comparator.comparingDouble(AtividadeDeFerias::getNota).reversed());

        return copia;
    }
}
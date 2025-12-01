import java.util.ArrayList;

public class Historico {
    private ArrayList<Usuario> historico = new ArrayList<>();

    public void adicionarAoHistorico(Usuario usuario){
        historico.add(usuario);
    }

    public ArrayList<Usuario> imprimirHistorico(){
        return getHistorico();
    }

    public ArrayList<Usuario> getHistorico() {
        return historico;
    }
}

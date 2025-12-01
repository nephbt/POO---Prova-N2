import java.util.ArrayList;

public class SecAcademica implements Estrutura {
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    @Override
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public Usuario atenderUsuario() {
        return null;
    }

    @Override
    public Usuario verProximo() {
        return null;
    }
}

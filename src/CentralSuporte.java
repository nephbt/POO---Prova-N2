import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class CentralSuporte implements Estrutura {
    private Queue<Usuario> usuarios = new LinkedList<>();

    @Override
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public Usuario atenderUsuario() {
        return usuarios.poll();
    }

    @Override
    public Usuario verProximo() {
        return usuarios.peek();
    }
}

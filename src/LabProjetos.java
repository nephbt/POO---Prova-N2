import java.util.Stack;

public class LabProjetos implements Estrutura {
    private Stack<Usuario> usuarios = new Stack<>();

    @Override
    public void registrarUsuario(Usuario usuario){
        usuarios.push(usuario);
    }

    @Override
    public Usuario atenderUsuario(){
        return usuarios.pop();
    }

    @Override
    public Usuario verProximo(){
        return usuarios.peek();
    }
}

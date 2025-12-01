public class Main {
    public static void main(String[] args) {
        Historico historico = new Historico();
        LabProjetos labProjetos = new LabProjetos();
        CentralSuporte centralSuporte = new CentralSuporte();
        SecAcademica secAcademica = new SecAcademica();

        System.out.println(" === LABORATORIO DE PROJETOS === ");
        Usuario user1 = new Usuario("Luciano", 27);
        Usuario user2 = new Usuario("Julia", 19);
        labProjetos.registrarUsuario(user1);
        labProjetos.registrarUsuario(user2);
        System.out.println(labProjetos.verProximo());
        historico.adicionarAoHistorico(labProjetos.atenderUsuario());

        System.out.println(" === CENTRAL SUPORTE === ");
        Usuario user3 = new Usuario("Bruno", 21);
        Usuario user4 = new Usuario("Fabio", 30);
        centralSuporte.registrarUsuario(user3);
        centralSuporte.registrarUsuario(user4);
        System.out.println(centralSuporte.verProximo());
        historico.adicionarAoHistorico(centralSuporte.atenderUsuario());
        System.out.println(centralSuporte.verProximo());

        System.out.println("=== SECRETARIA ACADEMICA ===");
        Usuario user5 = new Usuario("Ana", 32);
        Usuario user6 = new Usuario("Gabriel", 18);
        secAcademica.registrarUsuario(user5);
        secAcademica.registrarUsuario(user6);

        System.out.println("... HISTORICO ...");
        System.out.println(historico.imprimirHistorico());
    }
}
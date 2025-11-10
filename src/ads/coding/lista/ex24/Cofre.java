package ads.coding.lista.ex24;

public class Cofre {

    private String senha = "1234";
    private boolean aberto = false;

    public void abrir(String tentativa) {
        if(tentativa.equals(senha)) {
            aberto = true;
            System.out.println("Cofre aberto!");
        } else {
            System.out.println("Senha incorreta. Cofre permanece fechado.");
        }
    }

    public void alterarSenha(String novaSenha) {
        if(aberto) {
            senha = novaSenha;
            System.out.println("Senha alterada com sucesso!");
        } else {
            System.out.println("Não é possível alterar senha. Cofre fechado!");
        }
    }
}

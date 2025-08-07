public class EmailNotificador implements Notificador{

    @Override
    public void enviarMensagem(String nome){
        System.out.println("(Email)Bem Vindo! " + nome + "!");

    }
}
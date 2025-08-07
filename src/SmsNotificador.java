

public class SmsNotificador implements Notificador{

    @Override
    public void enviarMensagem(String nome){
        System.out.println("(SMS)Bem Vindo! " + nome + "!");

    }
}
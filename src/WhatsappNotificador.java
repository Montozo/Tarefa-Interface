public class WhatsappNotificador implements Notificador{

    @Override
    public void enviarMensagem(String nome){
        System.out.println("(whatsapp)Bem Vindo! " + nome + "!");

    }
}
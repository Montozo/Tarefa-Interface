public interface Notificador{
    default  void enviarMensagem(String nome){
        System.out.println("Bem Vindo! " + nome + "!");
    }
}
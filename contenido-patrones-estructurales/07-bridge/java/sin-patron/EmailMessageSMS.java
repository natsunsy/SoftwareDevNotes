// INCORRECTO: enviar un email por SMS no tiene sentido,
// pero la herencia fuerza esta combinación a existir
public class EmailMessageSMS {

    public void send(String content) {
        System.out.println("[SMS] Enviando email (??): " + content);
    }
}

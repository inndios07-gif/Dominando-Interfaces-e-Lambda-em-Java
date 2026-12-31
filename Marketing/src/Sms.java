public record Sms(String msgSms, int telefone) implements Mensagem{

    @Override
    public String getMensagem() {
        return "Oferta Especial da Loja Virtual para o número " + telefone + " " + msgSms;
    }
}

public record WhatsApp(String whats, int numerous) implements Mensagem {


    @Override
    public String getMensagem() {
        return "Oferta Especial da Loja Virtual para o número" + numerous + " " + whats;
    }
}
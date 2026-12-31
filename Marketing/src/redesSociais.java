public record redesSociais(String social, String msgrede) implements Mensagem {

   @Override
    public String getMensagem() {
        return "Oferta Especial da Loja Virtual para usuários da redesocial " + social + " " + msgrede;
    }
}

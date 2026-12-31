public record Email(String email, String msgemail) implements  Mensagem{

    @Override
    public String getMensagem() {
        return "Oferta Especial da Loja Virtual para " + email + " " + msgemail;
    }
}

import java.math.BigDecimal;
import java.math.RoundingMode;
public record Cultura(String nome, double valor) implements Produto {
    @Override
    public String getMcalcular() {
        BigDecimal imposto = BigDecimal.valueOf(valor)
                .multiply(BigDecimal.valueOf(0.04))
                .setScale(2, RoundingMode.DOWN); // trunca sem arredondar
        return "O produto " + nome + " tem Alíquota: R$ " + imposto;
    }

}

package juros;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Juros {

    public static double calcularJuros(double valor, LocalDate vencimento) {
        LocalDate hoje = LocalDate.now();

        if (hoje.isAfter(vencimento)) {
            long diasAtraso = ChronoUnit.DAYS.between(vencimento, hoje);
            double jurosDiarios = 0.01; // 1% ao dia
            return valor * jurosDiarios * diasAtraso;
        }
        return 0.0;
    }
}

import java.math.BigDecimal;

public interface CalculaValorPagamento {
    BigDecimal calcularValor(int horaInicial, int horaFinal, BigDecimal valorHora);
}

// Implementação concreta do Strategy
class PagamentoPorHoraNormal implements CalculaValorPagamento {
    @Override
    public BigDecimal calcularValor(int horaInicial, int horaFinal, BigDecimal valorHora) {
        // Considerar hora inicial 8 o início do expediente,
        // e hora final 18
        int horaInicialAux = Math.max(8, horaInicial);
        int horaFinalAux = Math.min(18, horaFinal);
        if (horaFinal <= horaInicial) {
            return BigDecimal.ZERO; // Não há horas válidas
        }
        return valorHora.multiply(new BigDecimal(horaFinalAux - horaInicialAux));
    }
}

class Pagamento {
    // A classe Pagamento utiliza a estratégia sem conhecer os detalhes
    private CalculaValorPagamento estrategia;

    public Pagamento(CalculaValorPagamento estrategia) {
        this.estrategia = estrategia;
    }

    @SuppressWarnings("unused")
    public void setEstrategia(CalculaValorPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public BigDecimal calcularPagamento(int horaInicial, int horaFinal,
            BigDecimal valorHora) {
        return estrategia.calcularValor(horaInicial, horaFinal, valorHora);
    }
}

class CalculaValorPagamentoApp {
    public static void main(String[] args) {
        Pagamento pagamento = new Pagamento(new PagamentoPorHoraNormal());
        BigDecimal valorHora = new BigDecimal("50.00");
        BigDecimal valor = pagamento.calcularPagamento(9, 17, valorHora);
        System.out.println("Valor do pagamento: R$ " + valor);
    }
}
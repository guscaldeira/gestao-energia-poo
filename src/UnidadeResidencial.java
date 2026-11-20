public class UnidadeResidencial extends UnidadeConsumidora {

    private boolean tarifaSocial;

    public UnidadeResidencial(String codigo, String titular, double consumoKwh, boolean tarifaSocial) {
        super(codigo, titular, consumoKwh);
        this.tarifaSocial = tarifaSocial;
    }

    public boolean isTarifaSocial() {
        return tarifaSocial;
    }

    public void setTarifaSocial(boolean tarifaSocial) {
        this.tarifaSocial = tarifaSocial;
    }

    @Override
    public double calcularValorFinal() {
        double valor = getConsumoKwh() * 0.80;
        if (tarifaSocial) {
            valor = valor * 0.70;
        }
        return valor;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tarifa Social: %s | Valor Final: R$ %.2f", tarifaSocial ? "Sim" : "Não", calcularValorFinal());
    }
    
}

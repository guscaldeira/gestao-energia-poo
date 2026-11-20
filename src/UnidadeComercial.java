public class UnidadeComercial extends UnidadeConsumidora {

    private double taxaDemanda;

    public UnidadeComercial(String codigo, String titular, double consumoKwh, double taxaDemanda) {
        super(codigo, titular, consumoKwh);
        this.taxaDemanda = taxaDemanda;
    }

    public double getTaxaDemanda() {
        return taxaDemanda;
    }

    public void setTaxaDemanda(double taxaDemanda) {
        this.taxaDemanda = taxaDemanda;
    }

    @Override
    public double calcularValorFinal() {
        return (getConsumoKwh() * 1.10) + taxaDemanda;
    }

    @Override
    public String toString() {
        return "[Comercial] " + super.toString()
                + String.format(" | Taxa de demanda: R$ %.2f | Valor da fatura: R$ %.2f",
                        taxaDemanda, calcularValorFinal());
    }
}

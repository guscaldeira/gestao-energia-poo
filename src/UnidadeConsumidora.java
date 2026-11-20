public abstract class UnidadeConsumidora {
    
    private String codigo;
    private String titular;
    private double consumoKwh;

    public UnidadeConsumidora(String codigo, String titular, double consumoKwh) {
        setCodigo(codigo);
        setTitular(titular);
        setConsumoKwh(consumoKwh);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getConsumoKwh() {
        return consumoKwh;
    }

    public void setConsumoKwh(double consumoKwh) {
        if (consumoKwh < 0) {
            System.out.println("Aviso: O consumo não pode ser negativo. Valor ignorado.");
            return;
        }
        this.consumoKwh = consumoKwh;
    }

    public abstract double calcularValorFinal();

    @Override
    public String toString() {
        return String.format("Código: %s | Titular: %s | Consumo: %.2f kWh", codigo, titular, consumoKwh);
    }

}

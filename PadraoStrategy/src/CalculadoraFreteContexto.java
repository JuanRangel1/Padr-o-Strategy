public class CalculadoraFreteContexto {

    private CalculoFreteStrategy estrategia;

    public CalculadoraFreteContexto(CalculoFreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(CalculoFreteStrategy novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    public double calcularFrete(double distanciaKm) {
        return this.estrategia.calcular(distanciaKm);
    }
}
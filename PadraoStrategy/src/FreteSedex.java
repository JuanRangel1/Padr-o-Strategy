public class FreteSedex implements CalculoFreteStrategy {
    @Override
    public double calcular(double distanciaKm) {
        // Custo Fixo + R$ 2,50 por Km (custo alto, alta prioridade)
        return 50.0 + (distanciaKm * 2.50);
    }
}
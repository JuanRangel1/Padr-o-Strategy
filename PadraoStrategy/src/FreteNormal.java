public class FreteNormal implements CalculoFreteStrategy {
    @Override
    public double calcular(double distanciaKm) {
        // Custo Fixo + R$ 0,50 por Km
        return 10.0 + (distanciaKm * 0.50);
    }
}
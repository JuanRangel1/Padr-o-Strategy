public class FreteExpresso implements CalculoFreteStrategy {
    @Override
    public double calcular(double distanciaKm) {
        // Custo Fixo + R$ 1,20 por Km (mais rápido, mais caro)
        return 25.0 + (distanciaKm * 1.20);
    }
}
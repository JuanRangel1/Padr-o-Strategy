public interface CalculoFreteStrategy {
    /**
     * Calcula o valor do frete com base na distância.
     * @param distanciaKm a distância em quilômetros.
     * @return o valor total do frete.
     */
    double calcular(double distanciaKm);
}
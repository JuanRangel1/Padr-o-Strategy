public class App {
    public static void main(String[] args) {
        double distancia = 100.0;

        CalculadoraFreteContexto contextoNormal = new CalculadoraFreteContexto(new FreteNormal());
        double freteNormal = contextoNormal.calcularFrete(distancia);
        System.out.printf("Frete Normal para %.1f km: R$ %.2f\n", distancia, freteNormal);

        System.out.println("-------------------------------------");

        CalculadoraFreteContexto contextoExpresso = new CalculadoraFreteContexto(new FreteExpresso());
        double freteExpresso = contextoExpresso.calcularFrete(distancia);
        System.out.printf("Frete Expresso para %.1f km: R$ %.2f\n", distancia, freteExpresso);

        System.out.println("-------------------------------------");

        CalculadoraFreteContexto contextoDinamico = new CalculadoraFreteContexto(new FreteNormal());
        System.out.printf("Cálculo Inicial (Normal): R$ %.2f\n", contextoDinamico.calcularFrete(50.0));

        contextoDinamico.setEstrategia(new FreteSedex());
        System.out.printf("Cálculo Após Mudança (Sedex): R$ %.2f\n", contextoDinamico.calcularFrete(50.0));
    }
}
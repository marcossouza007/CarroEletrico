public class Main {
    public static void main(String[] args) {
        CarroEletrico carro = new CarroEletrico("Modelo S");

        Recarregavel r = carro;
        Autonomo a = carro;

        r.recarregar(Recarregavel.TEMPO_MAXIMO);
        a.dirigirAutonomo();

        // Mostrar uso das constantes
        System.out.println("Tempo Máximo: " + Recarregavel.TEMPO_MAXIMO);
        System.out.println("Programa finalizado.");
    }
}

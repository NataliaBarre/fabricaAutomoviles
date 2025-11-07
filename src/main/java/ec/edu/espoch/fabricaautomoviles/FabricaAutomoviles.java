package ec.edu.espoch.fabricaautomoviles;

public class FabricaAutomoviles {

    public static void main(String[] args) {
        Automovil automovilUno = new Automovil("Ford", "2000", "2.3L", 3, 4, 235, 0, TipoCombustible.GASOLINA, TipoAutomovil.FAMILIAR, Color.BLANCO);

        System.out.println(automovilUno.toString());
        automovilUno.setVelocidadActual(80);
        automovilUno.acelerarVelocidad(30);
        automovilUno.desacelerarvelocidad(50);
        automovilUno.frenar();
        automovilUno.setVelocidadActual(120);
        automovilUno.calcularTiempo(240);

    }
}

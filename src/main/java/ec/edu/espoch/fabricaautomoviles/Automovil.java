package ec.edu.espoch.fabricaautomoviles;

public class Automovil {
    
private String marca;
private String modelo;
private String motor;
private int Npuestos;
private int Npuertas;
private float velocidadMax;
private float velocidadActual;
private TipoCombustible combustible;
private TipoAutomovil automovil;
private Color color ;

//constructores

    public Automovil(String marca, String modelo, String motor, int Npuestos, int Npuertas, float velocidadMax, float velocidadActual, TipoCombustible combustible, TipoAutomovil automovil, Color color) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.Npuestos = Npuestos;
        this.Npuertas = Npuertas;
        this.velocidadMax = velocidadMax;
        this.velocidadActual = velocidadActual;
        this.combustible = combustible;
        this.automovil = automovil;
        this.color = color;
    }
    
    
    //set and get 

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public int getNpuestos() {
        return Npuestos;
    }

    public void setNpuestos(int Npuestos) {
        this.Npuestos = Npuestos;
    }

    public int getNpuertas() {
        return Npuertas;
    }

    public void setNpuertas(int Npuertas) {
        this.Npuertas = Npuertas;
    }

    public float getVelocidadMax() {
        return velocidadMax;
    }

    public void setVelocidadMax(float velocidadMax) {
        this.velocidadMax = velocidadMax;
    }

    public float getVelocidadActual() {
        return velocidadActual;
    }

    public void setVelocidadActual(float velocidadActual) {
        this.velocidadActual = velocidadActual;
    }

    public TipoCombustible getCombustible() {
        return combustible;
    }

    public void setCombustible(TipoCombustible combustible) {
        this.combustible = combustible;
    }

    public TipoAutomovil getAutomovil() {
        return automovil;
    }

    public void setAutomovil(TipoAutomovil automovil) {
        this.automovil = automovil;
    }

//metodos 
    public void acelerarVelocidad (double incremento){
        if(velocidadActual+incremento>velocidadMax){
            System.out.println("No se puede acelerar mas de la velocidad maxima "+ velocidadMax+"Km/h");
        }else{
            velocidadActual=(float) (velocidadActual + incremento);
            System.out.println("Acelerando, la velocidad actual es: "+ velocidadActual);
        }
        
    }
    
    public void desacelerarvelocidad (double decremento){
       if (velocidadActual-decremento<0){
           System.out.println("No se puede desacelerar a valores negativos");
       } else{
           velocidadActual=(float) (velocidadActual-decremento);
           System.out.println("Desacelerando,, la velocidad actual es: "+ velocidadActual + "km/h");
       }
    }
    
    public void frenar (){
        velocidadActual=0;
        System.out.println("El automovil se ha detenido. Velocidad actual: "+ velocidadActual + "km/h");
    }
    
    public double calcularTiempo (double distancia){
        if (velocidadActual<=0){
            System.out.println("No se puede calcular el tiempo con velocidad igual o menor que 0");
            return -1;
        }
        double tiempo = distancia/velocidadActual;
        System.out.println("Tiempor estimado para recorrer: " + distancia + "km:"+ tiempo+ "horas");
        return tiempo;
    }

    @Override
    public String toString() {
        return "Automovil{" + "marca=" + marca + ", modelo=" + modelo + ", motor=" + motor + ", Npuestos=" + Npuestos + ", Npuertas=" + Npuertas + ", velocidadMax=" + velocidadMax + ", velocidadActual=" + velocidadActual + ", combustible=" + combustible + ", automovil=" + automovil + ", color=" + color + '}';
    }
    

}

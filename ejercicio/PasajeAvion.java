package ejercicio;

public class PasajeAvion {
    private int diaSalida;
    private int mesSalida;
    private int anioSalida;
    private int diaVuelta;
    private int mesVuelta;
    private int anioVuelta;
    private String origen;
    private String destino;
    private double valorBase;
    private double valorFinal;
    
    public PasajeAvion(int diaSalida, int mesSalida, int anioSalida,
                      int diaVuelta, int mesVuelta, int anioVuelta,
                      String origen, String destino) {
        this.diaSalida = diaSalida;
        this.mesSalida = mesSalida;
        this.anioSalida = anioSalida;
        this.diaVuelta = diaVuelta;
        this.mesVuelta = mesVuelta;
        this.anioVuelta = anioVuelta;
        this.origen = origen;
        this.destino = destino;
        this.valorBase = 1000.0;
        this.valorFinal = calcularPrecioFinal();
    }
    
    private double calcularPrecioFinal() {
        double precio = valorBase;

        if (diaSalida == 2 && mesSalida == 9 && anioSalida == 2025) {
            precio *= 1.20;
        }
        
        if (esNavidad() || esPascua() || esHalloween()) {
            precio *= 1.10;
        }
        
        return precio;
    }
    
    private boolean esNavidad() {
        return diaSalida == 25 && mesSalida == 12 ||  
               diaVuelta == 25 && mesVuelta == 12;    
    }
    
    private boolean esPascua() {
        return (diaSalida == 15 && mesSalida == 4) ||  
               (diaVuelta == 15 && mesVuelta == 4);    
    }
    
    private boolean esHalloween() {
        return (diaSalida == 31 && mesSalida == 10) ||  
               (diaVuelta == 31 && mesVuelta == 10);    
    }
    
    public double getValorFinal() { return valorFinal; }
    
    public String getInfo() {
        return "Pasaje de " + origen + " a " + destino +
               "\nFecha Salida: " + diaSalida + "/" + mesSalida + "/" + anioSalida +
               "\nFecha Vuelta: " + diaVuelta + "/" + mesVuelta + "/" + anioVuelta +
               "\nValor Base: $" + valorBase +
               "\nValor Final: $" + String.format("%.2f", valorFinal);
    }
}

// enums/TipoQuarto.java
package Sistema_hotel.enums;

public enum TipoQuarto {
    STANDARD(1.0), LUXO(2.0), PRESIDENCIAL(4.0);
    
    private double multiplicador;
    
    TipoQuarto(double multiplicador) {
        this.multiplicador = multiplicador;
    }
    
    public double getMultiplicador() { return multiplicador; }
}
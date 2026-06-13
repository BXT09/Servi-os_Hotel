// enums/ServicoExtra.java
package Sistema_hotel.enums;

public enum ServicoExtra {
    CAFE_MANHA(50.0), ESTACIONAMENTO(40.0), LAVANDERIA(30.0), SPA(100.0);
    
    private double precoDiaria;
    
    ServicoExtra(double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }
    
    public double getPrecoDiaria() { return precoDiaria; }
}
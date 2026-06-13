// entities/QuartoLuxo.java (Final)
package Sistema_hotel.entitie;

import Sistema_hotel.enums.TipoQuarto;

public final class QuartoLuxo extends Quarto {
    private boolean temJacuzzi;
    
    public QuartoLuxo(int numero, boolean temJacuzzi) {
        super(numero, TipoQuarto.LUXO, 400.0);
        this.temJacuzzi = temJacuzzi;
    }
    
    @Override
    public double calcularDiaria() {
        double diaria = super.calcularDiaria();
        if(temJacuzzi) diaria += 100;
        return diaria;
    }
    
    @Override
    public String[] getComodidades() {
        return new String[]{"Wi-Fi", "TV 4K", "Jacuzzi", "Varanda"};
    }
}
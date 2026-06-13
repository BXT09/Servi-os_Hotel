// entities/QuartoStandard.java (Final)
package Sistema_hotel.entitie;

import Sistema_hotel.enums.TipoQuarto;

public final class QuartoStandard extends Quarto {
    public QuartoStandard(int numero) {
        super(numero, TipoQuarto.STANDARD, 200.0);
    }
    
    @Override
    public String[] getComodidades() {
        return new String[]{"Wi-Fi", "TV", "Frigobar"};
    }
}
// entities/Quarto.java (Abstract)
package Sistema_hotel.entitie;

import Sistema_hotel.enums.TipoQuarto;

public abstract class Quarto {
    protected int numero;
    protected TipoQuarto tipo;
    protected double precoBase;
    protected boolean disponivel;
    
    public Quarto(int numero, TipoQuarto tipo, double precoBase) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoBase = precoBase;
        this.disponivel = true;
    }
    
    public abstract String[] getComodidades();
    
    public double calcularDiaria() {
        return precoBase * tipo.getMultiplicador();
    }
    
    public void reservar() throws Exception {
        if(!disponivel) throw new Exception("Quarto indisponível!");
        disponivel = false;
    }
    
    public void liberar() {
        disponivel = true;
    }
    
    // Getters
    public int getNumero() { return numero; }
    public boolean isDisponivel() { return disponivel; }
}
// entities/ReservaHotel.java (Final)
package Sistema_hotel.entitie;

import Sistema_hotel.enums.ServicoExtra;
import java.util.ArrayList;

public final class ReservaHotel {
    private String hospede;
    private Quarto quarto;
    private int dias;
    private ArrayList<ServicoExtra> servicos;
    private double valorTotal;
    
    public ReservaHotel(String hospede, Quarto quarto, int dias) throws Exception {
        this.hospede = hospede;
        this.quarto = quarto;
        this.dias = dias;
        this.servicos = new ArrayList<>();
        
        quarto.reservar();
        calcularTotal();
    }
    
    public void adicionarServico(ServicoExtra servico) {
        servicos.add(servico);
        calcularTotal();
    }
    
    private void calcularTotal() {
        double totalQuarto = quarto.calcularDiaria() * dias;
        double totalServicos = 0;
        for(ServicoExtra s : servicos) {
            totalServicos += s.getPrecoDiaria() * dias;
        }
        this.valorTotal = totalQuarto + totalServicos;
    }
    
    public void cancelar() {
        quarto.liberar();
        System.out.println("Reserva cancelada!");
    }
    
    public void exibirReserva() {
        System.out.println("\n--- RESERVA ---");
        System.out.println("Hóspede: " + hospede);
        System.out.println("Quarto #" + quarto.getNumero());
        System.out.println("Dias: " + dias);
        System.out.printf("Valor total: R$ %.2f%n", valorTotal);
    }
}
// application/HotelApp.java
package Sistema_hotel.application;

import Sistema_hotel.entitie.Quarto;
import Sistema_hotel.entitie.QuartoLuxo;
import Sistema_hotel.entitie.QuartoStandard;
import Sistema_hotel.entitie.ReservaHotel;
import Sistema_hotel.enums.ServicoExtra;
import java.util.HashMap;
import java.util.Scanner;

public final class HotelApp {
    private HashMap<Integer, Quarto> quartos;
    private HashMap<String, ReservaHotel> reservas;
    private Scanner scanner;
    
    public HotelApp() {
        quartos = new HashMap<>();
        reservas = new HashMap<>();
        scanner = new Scanner(System.in);
        inicializarQuartos();
    }
    
    private void inicializarQuartos() {
        quartos.put(101, new QuartoStandard(101));
        quartos.put(102, new QuartoStandard(102));
        quartos.put(201, new QuartoLuxo(201, true));
        quartos.put(202, new QuartoLuxo(202, false));
    }
    
    public static void main(String[] args) {
        HotelApp app = new HotelApp();
        app.executar();
    }
    
    public void executar() {
        int opcao;
        do {
            System.out.println("\n--- HOTEL ---");
            System.out.println("1 - Ver quartos disponíveis");
            System.out.println("2 - Fazer reserva");
            System.out.println("3 - Adicionar serviço extra");
            System.out.println("4 - Cancelar reserva");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scanner.nextLine());
            
            switch(opcao) {
                case 1: verQuartos(); break;
                case 2: fazerReserva(); break;
                case 3: adicionarServico(); break;
                case 4: cancelarReserva(); break;
            }
        } while(opcao != 0);
    }
    
    private void verQuartos() {
        System.out.println("\n--- QUARTOS DISPONÍVEIS ---");
        for(Quarto q : quartos.values()) {
            if(q.isDisponivel()) {
                System.out.println("Quarto #" + q.getNumero() + " - Diária: R$ " + q.calcularDiaria());
            }
        }
    }
    
    private void fazerReserva() {
        try {
            verQuartos();
            System.out.print("Número do quarto: ");
            int num = Integer.parseInt(scanner.nextLine());
            Quarto quarto = quartos.get(num);
            if(quarto == null) throw new Exception("Quarto inexistente!");
            if(!quarto.isDisponivel()) throw new Exception("Quarto indisponível!");
            
            System.out.print("Nome do hóspede: ");
            String hospede = scanner.nextLine();
            System.out.print("Número de dias: ");
            int dias = Integer.parseInt(scanner.nextLine());
            
            ReservaHotel reserva = new ReservaHotel(hospede, quarto, dias);
            String codigo = "RES" + System.currentTimeMillis();
            reservas.put(codigo, reserva);
            
            System.out.println("✓ Reserva realizada! Código: " + codigo);
            reserva.exibirReserva();
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void adicionarServico() {
        try {
            System.out.print("Código da reserva: ");
            String codigo = scanner.nextLine();
            ReservaHotel reserva = reservas.get(codigo);
            if(reserva == null) throw new Exception("Reserva não encontrada!");
            
            System.out.println("Serviços disponíveis:");
            ServicoExtra[] servicos = ServicoExtra.values();
            for(int i = 0; i < servicos.length; i++) {
                System.out.println((i+1) + " - " + servicos[i].toString() + " - R$" + servicos[i].getPrecoDiaria());
            }
            System.out.print("Escolha: ");
            int escolha = Integer.parseInt(scanner.nextLine()) - 1;
            
            reserva.adicionarServico(servicos[escolha]);
            System.out.println("✓ Serviço adicionado!");
        } catch(Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void cancelarReserva() {
        System.out.print("Código da reserva: ");
        String codigo = scanner.nextLine();
        ReservaHotel reserva = reservas.get(codigo);
        if(reserva != null) {
            reserva.cancelar();
            reservas.remove(codigo);
        } else {
            System.out.println("Reserva não encontrada!");
        }
    }
}
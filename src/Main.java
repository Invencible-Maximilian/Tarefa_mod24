import dao.Cliente;
import dao.ClienteDao;
import dao.mock.ContratoDaoMock;
import service.ClienteService;
import service.ContratoService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando ClienteService ===");

        // Teste com ClienteDao real
        ClienteDao clienteDao = new ClienteDao();
        ClienteService clienteService = new ClienteService(clienteDao);

        Cliente cliente1 = new Cliente("João Silva", 12345678900L, 30);
        String resultado = clienteService.salvarCliente(cliente1);
        System.out.println("Resultado: " + resultado);

        System.out.println("\n=== Testando ContratoService ===");

        // Teste com ContratoDaoMock
        ContratoService contratoService = new ContratoService(new ContratoDaoMock());
        String resultadoContrato = contratoService.salvar();
        System.out.println("Resultado contrato: " + resultadoContrato);
    }
}
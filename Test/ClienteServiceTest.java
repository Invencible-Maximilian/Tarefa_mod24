import dao.Cliente;
import dao.ClienteDao;
import dao.ClienteDaoMock;
import dao.IClienteDao;
import org.junit.Assert;
import org.junit.Test;
import service.ClienteService;

public class ClienteServiceTest {

    @Test
    public void salvarTest() {
        IClienteDao mockDao = new ClienteDaoMock();
        ClienteService service = new ClienteService(mockDao);

        Cliente cliente = new Cliente("João", 12345678900L, 25);
        String retorno = service.salvarCliente(cliente);

        Assert.assertEquals("Cliente salvo com sucesso", retorno);
    }

    @Test
    public void esperadoErroNoSalvarTest() {
        IClienteDao dao = new ClienteDao();
        ClienteService service = new ClienteService(dao);

        Cliente cliente = new Cliente("Maria", 98765432100L, 30);
        String retorno = service.salvarCliente(cliente);

        Assert.assertEquals("Cliente salvo com sucesso", retorno);
    }
}
import dao.Cliente;
import dao.mock.ContratoDaoMock;
import org.junit.Assert;
import org.junit.Test;
import service.ContratoService;

public class ContratoServiceTest {

    @Test
    public void salvarTest() {
        ContratoService service = new ContratoService(new ContratoDaoMock());
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);
    }

    @Test
    public void buscarClienteTest() {
        ContratoService service = new ContratoService(new ContratoDaoMock());
        Cliente cliente = service.buscarCliente(123456789);
        Assert.assertNull(cliente); // O mock retorna null por padrão
    }
}
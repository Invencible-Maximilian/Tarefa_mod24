package dao.mock;

import dao.Cliente;
import dao.IContratoDao;

public class ContratoDaoMock implements IContratoDao {

    @Override
    public void salvar() {
        // Implementação mock
    }

    @Override
    public Cliente buscarCliente(int cpf) {
        // Retorna cliente mock ou null
        return null;
    }

    @Override
    public Cliente excluirCliente(int cpf) {
        return null;
    }

    @Override
    public void editarCliente(Cliente cliente) {
        // Implementação mock
    }
}
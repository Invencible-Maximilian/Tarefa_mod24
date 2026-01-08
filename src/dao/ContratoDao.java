package dao;

/**
 * @author rodrigo.pires
 */
public class ContratoDao implements IContratoDao {

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

    @Override
    public Cliente buscarCliente(int cpf) {
        return null;
    }

    @Override
    public Cliente excluirCliente(int cpf) {
        return null;
    }

    @Override
    public void editarCliente(Cliente cliente) {

    }
}

package dao;

public class ClienteDaoMock implements IClienteDao {

    @Override
    public void salvar(Cliente cliente) {
        // Simulação de salvamento
    }

    @Override
    public Cliente buscar(Long cpf) {
        // Simulação de busca - retorna cliente mock
        return new Cliente("Cliente Mock", cpf, 30);
    }

    @Override
    public Cliente excluir(Long cpf) {
        // Simulação de exclusão
        return new Cliente("Cliente Excluído", cpf, 30);
    }

    @Override
    public void editar(Cliente cliente) {
        // Simulação de edição
    }
}
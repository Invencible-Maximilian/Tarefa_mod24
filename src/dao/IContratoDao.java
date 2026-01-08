package dao;


/**
 * @author rodrigo.pires
 */
public interface IContratoDao {
    void salvar();
    Cliente buscarCliente(int cpf);
    Cliente excluirCliente(int cpf);
    void editarCliente(Cliente cliente);

}

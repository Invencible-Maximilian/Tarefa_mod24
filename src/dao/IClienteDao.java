package dao;

/**
 * @author rodrigo.pires
 */
public interface IClienteDao {

    public void salvar(Cliente cliente);
    Cliente buscar(Long cpf);
    Cliente excluir(Long cpf);
    void editar(Cliente cliente);

}

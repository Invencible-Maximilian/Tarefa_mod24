package service;

import dao.Cliente;

/**
 * @author rodrigo.pires
 */
public interface IContratoService {
    String salvar();

    Cliente buscarCliente(int cpf);
    Cliente excluirCliente(int cpf);
    void editarCliente(Cliente cliente);

    //TODO
    //Fazer métodos de buscar, excluir e atualizar
}

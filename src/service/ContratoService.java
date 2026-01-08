package service;

import dao.Cliente;
import dao.IContratoDao;

public class ContratoService implements IContratoService {

    private IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }

    @Override
    public Cliente buscarCliente(int cpf) {
        return contratoDao.buscarCliente(cpf);
    }

    @Override
    public Cliente excluirCliente(int cpf) {
        return contratoDao.excluirCliente(cpf);
    }

    @Override
    public void editarCliente(Cliente cliente) {
        contratoDao.editarCliente(cliente);
    }
}
package service;

import dao.Cliente;
import dao.IClienteDao;

public class ClienteService {

    private IClienteDao clienteDao;

    public ClienteService(IClienteDao clienteDao) {
        this.clienteDao = clienteDao;
    }

    public String salvarCliente(Cliente cliente) {
        clienteDao.salvar(cliente);
        return "Cliente salvo com sucesso";
    }
}
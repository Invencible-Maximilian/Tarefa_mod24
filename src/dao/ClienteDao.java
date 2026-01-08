package dao;

import java.util.HashMap;
import java.util.Map;

public class ClienteDao implements IClienteDao {

    private Map<Long, Cliente> banco = new HashMap<Long, Cliente>();

    @Override
    public void salvar(Cliente cliente) {
        banco.put(cliente.getCpf(), cliente);
    }

    @Override
    public Cliente buscar(Long cpf) {
        return banco.get(cpf);
    }

    @Override
    public Cliente excluir(Long cpf) {
        return banco.remove(cpf);
    }

    @Override
    public void editar(Cliente cliente) {
        if (banco.containsKey(cliente.getCpf())) {
            banco.put(cliente.getCpf(), cliente);
        }
    }
}
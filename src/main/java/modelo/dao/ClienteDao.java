package modelo.dao;

import java.util.List;
import modelo.entities.Cliente;

public interface ClienteDao {

    public void insertar(Cliente cliente);

    public Cliente buscar(String cif);

    public List<Cliente> findAll();

    public void eliminar(String cif);

    public void actualizar(Cliente cliente);
}
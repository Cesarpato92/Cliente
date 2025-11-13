package com.example.Cliente.Servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Cliente.Repositorio.RepositorioCliente;

@Service
public class ServicioCliente {

    @Autowired
    private RepositorioCliente repositorioCliente;

    //Metodos de CRUD 

    public List<com.example.Cliente.Modelo.Cliente> listarClientes() {
        return repositorioCliente.findAll();
    }

    public com.example.Cliente.Modelo.Cliente obtenerClientePorCedula(Long cedula) {
        return repositorioCliente.findById(cedula).orElse(null);
    }

    //Metodo que guarda o actualiza un cliente
    public com.example.Cliente.Modelo.Cliente guardarCliente(com.example.Cliente.Modelo.Cliente cliente) {
        return repositorioCliente.save(cliente);
    }

    public void eliminarCliente(Long cedula) {
        repositorioCliente.deleteById(cedula);
    }

    public boolean existePorCedula(Long cedula) {
        return repositorioCliente.existsById(cedula);
    }
}

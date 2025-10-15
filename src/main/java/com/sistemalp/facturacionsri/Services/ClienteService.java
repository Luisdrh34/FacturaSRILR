package com.sistemalp.facturacionsri.Services;

import com.sistemalp.facturacionsri.Domain.Cliente;
import com.sistemalp.facturacionsri.Repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepositorio;


    public Cliente guardar(Cliente cliente) {
        return clienteRepositorio.save(cliente);
    }


    public List<Cliente> listarAll() {
        return clienteRepositorio.findAll();
    }


    public Cliente buscarId(Long id) {
        return clienteRepositorio.findById(id).orElse(null);
    }


    public void eliminar(Long id) {
        clienteRepositorio.deleteById(id);
    }


}

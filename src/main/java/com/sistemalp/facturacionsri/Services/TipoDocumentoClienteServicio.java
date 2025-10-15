package com.sistemalp.facturacionsri.Services;


import java.util.List;

import com.sistemalp.facturacionsri.Domain.TipoDocumentoCliente;
import com.sistemalp.facturacionsri.Repositories.TipoDocumentoClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class TipoDocumentoClienteServicio {

    @Autowired
    private TipoDocumentoClienteRepository tipodeDocumentoServicio;

    public TipoDocumentoCliente guardarTipoDocumentoCliente(TipoDocumentoCliente documento) {
        return tipodeDocumentoServicio.save(documento);
    }

    public List<TipoDocumentoCliente> ListarTipoDocuemnto() {
        return tipodeDocumentoServicio.findAll();
    }

    public TipoDocumentoCliente buscarTipoDocumentoCliente(String id) {
        return tipodeDocumentoServicio.findById(id).orElse(null);
    }

    public void eliminarTipoDocumentoCliente(String id) {
        tipodeDocumentoServicio.deleteById(id);
    }

}
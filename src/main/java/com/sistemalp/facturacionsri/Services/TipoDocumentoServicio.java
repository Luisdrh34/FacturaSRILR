package com.sistemalp.facturacionsri.Services;



import java.util.List;

import com.sistemalp.facturacionsri.Domain.TipoDocumento;
import com.sistemalp.facturacionsri.Repositories.TipoDocumentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; //



@Service // CLAVE: No usar @SpringBootApplication aquí
public class TipoDocumentoServicio {

    @Autowired
    private TipoDocumentoRepository tipoDocumentoRepository; // Nombre de variable corregido

    public TipoDocumento guardarTipoDocumento(TipoDocumento documento) {
        return tipoDocumentoRepository.save(documento);
    }

    public List<TipoDocumento> ListarTipoDocuemnto() {
        return tipoDocumentoRepository.findAll();
    }

    public TipoDocumento buscarTipoDocumento(Long id) {
        return tipoDocumentoRepository.findById(id).orElse(null);
    }

    public void eliminarTipoDocumento(Long id) {
        tipoDocumentoRepository.deleteById(id);
    }
}
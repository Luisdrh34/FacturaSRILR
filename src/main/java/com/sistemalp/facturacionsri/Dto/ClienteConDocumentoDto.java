package com.sistemalp.facturacionsri.Dto;

import com.sistemalp.facturacionsri.Domain.Cliente;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteConDocumentoDto {
    private Cliente cliente;
    private String numeroDocumentoCliente;;
    
}

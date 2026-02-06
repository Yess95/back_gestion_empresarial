package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.FechaPago;

public interface FechaPagoService {
   Integer insertar_fechaPago(FechaPago var1);

   List<FechaPago> listaFechaPago(FechaPago var1);

   String retornaFechaEstimada(Integer var1, String var2) throws Exception;

   Integer eliminarFechaPagoAll(FechaPago var1);
}

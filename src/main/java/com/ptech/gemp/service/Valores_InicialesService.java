package com.ptech.gemp.service;

import com.ptech.gemp.domain.Valores_Iniciales;

public interface Valores_InicialesService {
   Integer insertarValoresInciales(Valores_Iniciales var1);

   Valores_Iniciales listaValoresIniciales(Valores_Iniciales var1);

   Integer actualizarValoresIniciales(Valores_Iniciales var1);

   Valores_Iniciales RetornarValoreInicialxano(Valores_Iniciales var1);

   Valores_Iniciales listaValoresPorAño(Valores_Iniciales var1);

   Valores_Iniciales retornaValoresInicialesPorAnoEmpresa(Valores_Iniciales var1);
}

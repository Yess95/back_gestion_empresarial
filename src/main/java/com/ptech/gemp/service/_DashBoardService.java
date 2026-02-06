package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.DashBoard;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain._Company;

public interface _DashBoardService {
   DashBoard retornaVentaClientexDocumento(_Clientes var1);

   DashBoard evolucionDeGastosOperativos(DashBoard var1);

   List<_Centro_Costo> retornaVentaDelAnio(_Company var1);

   DashBoard listarPorcentajeVentasNetas(DashBoard var1);

   DashBoard listarSaldosFinales(List<List> var1, DashBoard var2);

   List<DashBoard> listarPorcentajeUtilidades(DashBoard var1);
}

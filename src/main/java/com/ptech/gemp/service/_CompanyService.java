package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Tipo_Empresa;

public interface _CompanyService {
   List<_Company> listEmpresa();

   List<_Company> listEmpresaxIdUsuario(_Company var1);

   List<_Tipo_Empresa> listTipoEmpresa();

   Integer insertEmpresa(_Company var1);

   Integer eliminarEmpresa(_Company var1);

   Integer actualizarEmpresa(_Company var1);

   Integer actualizarFirma(_Company var1);

   _Company retornaEmpresaPorIdempresa(_Company var1);

   _Company listarTipoCentroCosto(_Company var1);

   _Company retornaCompanyPorIdempresaRepo(_Company var1);

   Integer desahabilitarEmpresa(_Company var1);

   Integer habilitarEmpresa(_Company var1);

   _Company retornaEmpresaPorIdempresaSinImg(_Company var1);

   List<_Company> listarEmpresas(_Company var1);
}

package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Empresa;

public interface EmpresaService {
   List<Empresa> retornaEmpresa(Empresa var1);

   List<Empresa> retornaEmpresaSelect();

   List<Empresa> retornaEmpresaPorCuenta(Empresa var1);

   List<Empresa> retornaEmpresaPorEmpleado(Integer var1);

   List<Empresa> retornaEmpresaTodas(Empresa var1);

   List<Empresa> retornaEmpresaLikePorNombre(Empresa var1);

   Empresa retornaObjEmpresaPorRuc(Empresa var1);

   Empresa retornaObjEmpresaPorId(Empresa var1);

   Empresa retornaEmpresaCuenta(Empresa var1);

   Empresa retornaObjEmpresa(Empresa var1);

   Integer updateEmpresa(Empresa var1);

   Integer insertaEmpresa(Empresa var1);

   Integer eliminaEmpresa(Empresa var1);
}

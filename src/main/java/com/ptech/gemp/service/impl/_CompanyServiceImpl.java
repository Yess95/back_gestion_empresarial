package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Tipo_Empresa;
import com.ptech.gemp.mappers.CompanyMapper;
import com.ptech.gemp.service._CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("companyService")
public class _CompanyServiceImpl implements _CompanyService {
   @Resource(
      name = "companyMapper"
   )
   CompanyMapper companyMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_Company> listEmpresa() {
      new ArrayList();

      try {
         List<_Company> lsEmpresa = this.companyMapper.listEmpresa();

         for (_Company c : lsEmpresa) {
            if (c.getTipo_empresa() != null) {
               if (c.getTipo_empresa().equals("P")) {
                  c.setEmpresaProd(true);
               } else {
                  c.setEmpresaProd(false);
               }
            }
         }

         return lsEmpresa;
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Tipo_Empresa> listTipoEmpresa() {
      new ArrayList();

      try {
         return this.companyMapper.listTipoEmpresa();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listTipoEmpresa. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public Integer insertEmpresa(_Company company) {
      Integer auxiliar = 0;

      try {
         return this.companyMapper.insertEmpresa(company);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarEmpresa(_Company cod_empresa) {
      Integer delete = 0;

      try {
         return this.companyMapper.eliminarEmpresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer desahabilitarEmpresa(_Company cod_empresa) {
      Integer update = 0;

      try {
         return this.companyMapper.desahabilitarEmpresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " desahabilitarEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer habilitarEmpresa(_Company cod_empresa) {
      Integer update = 0;

      try {
         return this.companyMapper.habilitarEmpresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " habilitarEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarEmpresa(_Company cod_empresa) {
      Integer update = 0;

      try {
         return this.companyMapper.actualizarEmpresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarFirma(_Company cod_empresa) {
      Integer update = 0;

      try {
         return this.companyMapper.actualizarFirma(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarFirma. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Company retornaEmpresaPorIdempresa(_Company cod_empresa) {
      new _Company();

      try {
         return this.companyMapper.retornaEmpresaPorIdempresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaEmpresaPorIdempresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Company retornaEmpresaPorIdempresaSinImg(_Company cod_empresa) {
      new _Company();

      try {
         return this.companyMapper.retornaEmpresaPorIdempresaSinImg(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaEmpresaPorIdempresaSinImg. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Company retornaCompanyPorIdempresaRepo(_Company cod_empresa) {
      new _Company();

      try {
         return this.companyMapper.retornaUrlImagenPorIdempresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaCompanyPorIdempresaRepo. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Company listarTipoCentroCosto(_Company cod_empresa) {
      new _Company();

      try {
         return this.companyMapper.retornarTipo_Centro_CostosxEmpresa(cod_empresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarTipoCentroCosto. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Company> listEmpresaxIdUsuario(_Company company) {
      new ArrayList();

      try {
         return this.companyMapper.listEmpresaxIdUsuario(company);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listEmpresaxIdUsuario. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Company> listarEmpresas(_Company company) {
      new ArrayList();

      try {
         return this.companyMapper.listEmpresa();
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarEmpresas. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}

package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.mappers.ParametrosMapper;
import com.ptech.gemp.service.ParametrosService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("parametrosService")
public class ParametrosServiceImpl implements ParametrosService {
   @Resource(
      name = "parametrosMapper"
   )
   ParametrosMapper parametrosMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_Parametros> listarUltimoRegistroGlobal(_Parametros id_parametros) {
      new ArrayList();
      return this.parametrosMapper.listarUltimoRegistroGlobal(id_parametros);
   }

   @Override
   public List<_Parametros> listarUltimoRegistroEmpresa(_Parametros id_parametros) {
      new ArrayList();

      try {
         return this.parametrosMapper.listarUltimoRegistroEmpresa(id_parametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarUltimoRegistroEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaRegistroGlobal(_Parametros id_parametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.insertaRegistroGlobal(id_parametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaRegistroGlobal. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaRegistroEmpresa(_Parametros id_parametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.insertaRegistroEmpresa(id_parametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaRegistroEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarParamEmpGlb(_Parametros id_parametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.updateParamEmpGlb(id_parametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarParamEmpGlb. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Parametros> retornaParametrose(_Parametros id_parametros) {
      List<_Parametros> lsParametros = new ArrayList<>();
      return lsParametros;
   }

   @Override
   public List<_Parametros> retornalsPorEmpresa(_Parametros cod_empresa) {
      return this.parametrosMapper.retornalsPorEmpresa(cod_empresa);
   }

   @Override
   public List<_Parametros> retornalsGlobales(_Parametros cod_empresa) {
      return this.parametrosMapper.retornalsGlobales(cod_empresa);
   }

   @Override
   public List<_Parametros> retornaParametrosTodase(_Parametros id_parametros) {
      List<_Parametros> lsParametros = new ArrayList<>();
      return lsParametros;
   }

   @Override
   public List<_Parametros> retornaObjParametrosPorGrupoEmpresa(_Parametros id_parametros) {
      new ArrayList();
      return this.parametrosMapper.retornaObjParametrosPorGrupoEmpresa(id_parametros);
   }

   @Override
   public List<_Parametros> retornaObjParametrosPorGrupoe(_Parametros id_parametros) {
      new ArrayList();
      return this.parametrosMapper.retornaObjParametrosPorGrupo(id_parametros);
   }

   @Override
   public List<_Parametros> retornaParametrosLikePorNombree(_Parametros id_parametros) {
      new ArrayList();
      return this.parametrosMapper.retornaParametrosLikePorNombre(id_parametros);
   }

   @Override
   public List<_Parametros> retornaParametrosPorEstadoCorreos(_Parametros id_parametros) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.parametrosMapper.retornaCantidadListCorrep(id_parametros);
      List<_Parametros> lsParametros = this.parametrosMapper.retornaParametrosPorEstadoCorreos(id_parametros);
      if (lsParametros != null && lsParametros.size() > 0) {
         ((_Parametros)lsParametros.get(0)).setCantidad(pg.getCantidad());
      }

      return lsParametros;
   }

   @Override
   public List<_Parametros> retornaParametrosPorEstadoe(_Parametros id_parametros) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.parametrosMapper.retornaCantidadList(id_parametros);
      List<_Parametros> lsParametros = this.parametrosMapper.retornaParametrosPorEstado(id_parametros);
      if (lsParametros != null && lsParametros.size() > 0) {
         ((_Parametros)lsParametros.get(0)).setCantidad(pg.getCantidad());
      }

      return lsParametros;
   }

   @Override
   public _Parametros retornaObjParametrose(_Parametros id_parametros) {
      return this.parametrosMapper.retornaObjParametros(id_parametros);
   }

   @Override
   public _Parametros retornaObjParametroPorEmpresaCodigo(_Parametros id_parametros) {
      return this.parametrosMapper.retornaObjParametroPorEmpresaCodigo(id_parametros);
   }

   @Override
   public _Parametros retornaObjParametrosPorCosigoe(_Parametros id_parametros) {
      return this.parametrosMapper.retornaObjParametrosPorCosigo(id_parametros);
   }

   @Override
   public Integer updateParametrose(_Parametros id_parametros) {
      return this.parametrosMapper.updateParametros(id_parametros);
   }

   @Override
   public Integer insertaParametrose(_Parametros id_parametros) {
      return this.parametrosMapper.insertaParametros(id_parametros);
   }

   @Override
   public Integer eliminaParametrose(_Parametros id_parametros) {
      return this.parametrosMapper.eliminaParametros(id_parametros);
   }

   @Override
   public List<_Parametros> retornaTpoRetencion(_Parametros idparametros) {
      new ArrayList();
      return this.parametrosMapper.retornaParametrosPorGrupo(idparametros);
   }

   @Override
   public List<_Parametros> retornaParametros() {
      new ArrayList();

      try {
         return this.parametrosMapper.retornaParametros();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " retornaParametros. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public List<_Parametros> retornaParametrosTodas() {
      new ArrayList();
      return this.parametrosMapper.retornaParametrosTodas();
   }

   @Override
   public List<_Parametros> retornaParametrosPorGrupo(_Parametros idparametros) {
      new ArrayList();
      new Pagination();
      return this.parametrosMapper.retornaParametrosPorGrupo(idparametros);
   }

   @Override
   public List<_Parametros> retornaParametrosPorEstado(_Parametros idparametros) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.parametrosMapper.retornaCantidadList(idparametros);
      List<_Parametros> lsParametros = this.parametrosMapper.retornaParametrosPorEstado(idparametros);
      if (lsParametros != null && lsParametros.size() > 0) {
         ((_Parametros)lsParametros.get(0)).setCantidad(pg.getCantidad());
      }

      return lsParametros;
   }

   @Override
   public _Parametros retornaObjParametros(_Parametros idparametros) {
      return this.parametrosMapper.retornaObjParametrosPorCodigo(idparametros);
   }

   @Override
   public _Parametros retornaObjParametrosPorCodigo(_Parametros idparametros) {
      return this.parametrosMapper.retornaObjParametrosPorCodigo(idparametros);
   }

   @Override
   public Integer updateParametros(_Parametros idparametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.updateParametros(idparametros);
      } catch (Exception var4) {
         throw var4;
      }
   }

   @Override
   public Integer insertaParametros(_Parametros idparametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.insertaParametros(idparametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaParametros. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminaParametros(_Parametros idparametros) {
      Integer d = 0;

      try {
         return this.parametrosMapper.eliminaParametros(idparametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminaParametros. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Parametros> retornalsCuentasxEmpr(_Parametros parametro) {
      return this.parametrosMapper.retornalsCuentasxEmpr(parametro);
   }

   @Override
   public _Parametros retornaValIGV(_Parametros parametros) {
      return this.parametrosMapper.retornaValIGV(parametros);
   }

   @Override
   public _Parametros retornaValISC(_Parametros parametros) {
      return this.parametrosMapper.retornaValISC(parametros);
   }

   @Override
   public String retornaValor(_Parametros parametros) {
      String rpta = null;

      try {
         return this.parametrosMapper.retornaValor(parametros);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaValor. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Parametros> retornaTipCuenParametroOtros(_Parametros tipCuenParam) {
      new ArrayList();

      try {
         return this.parametrosMapper.retornaTipCuenParametroOtros(tipCuenParam);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipCuenParametroOtros. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}

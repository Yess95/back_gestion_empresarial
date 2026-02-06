package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Parametros;

public interface ParametrosService {
   List<_Parametros> retornaParametrose(_Parametros var1);

   List<_Parametros> retornalsPorEmpresa(_Parametros var1);

   _Parametros retornaValIGV(_Parametros var1);

   _Parametros retornaValISC(_Parametros var1);

   List<_Parametros> retornalsCuentasxEmpr(_Parametros var1);

   List<_Parametros> retornalsGlobales(_Parametros var1);

   List<_Parametros> retornaParametrosTodase(_Parametros var1);

   List<_Parametros> retornaObjParametrosPorGrupoe(_Parametros var1);

   List<_Parametros> retornaObjParametrosPorGrupoEmpresa(_Parametros var1);

   List<_Parametros> retornaParametrosPorEstadoe(_Parametros var1);

   List<_Parametros> retornaParametrosPorEstadoCorreos(_Parametros var1);

   List<_Parametros> retornaParametrosLikePorNombree(_Parametros var1);

   _Parametros retornaObjParametrosPorCosigoe(_Parametros var1);

   _Parametros retornaObjParametrose(_Parametros var1);

   _Parametros retornaObjParametroPorEmpresaCodigo(_Parametros var1);

   Integer updateParametrose(_Parametros var1);

   Integer insertaParametrose(_Parametros var1);

   Integer eliminaParametrose(_Parametros var1);

   List<_Parametros> listarUltimoRegistroGlobal(_Parametros var1);

   List<_Parametros> listarUltimoRegistroEmpresa(_Parametros var1);

   Integer insertaRegistroGlobal(_Parametros var1);

   Integer insertaRegistroEmpresa(_Parametros var1);

   Integer actualizarParamEmpGlb(_Parametros var1);

   List<_Parametros> retornaTpoRetencion(_Parametros var1);

   List<_Parametros> retornaParametros();

   List<_Parametros> retornaParametrosTodas();

   List<_Parametros> retornaParametrosPorGrupo(_Parametros var1);

   List<_Parametros> retornaParametrosPorEstado(_Parametros var1);

   _Parametros retornaObjParametrosPorCodigo(_Parametros var1);

   _Parametros retornaObjParametros(_Parametros var1);

   Integer updateParametros(_Parametros var1);

   Integer insertaParametros(_Parametros var1);

   Integer eliminaParametros(_Parametros var1);

   String retornaValor(_Parametros var1);

   List<_Parametros> retornaTipCuenParametroOtros(_Parametros var1);
}

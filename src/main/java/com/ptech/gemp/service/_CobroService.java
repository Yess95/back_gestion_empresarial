package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Cobro;
import com.ptech.gemp.domain._TipoCobro;

public interface _CobroService {
   List<_TipoCobro> retornaTipoCobro(_TipoCobro var1);

   List<_Cobro> retornaCobro(_Cobro var1);

   Integer insertaTipoCobro(_TipoCobro var1);

   Integer actualizarTipoCobro(_TipoCobro var1);

   Integer eliminarTipoCobro(_TipoCobro var1);

   Integer insertarTipoCobro(_TipoCobro var1);
}

package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._TipoDocumento;

public interface _TipoDocumentoService {
   List<_TipoDocumento> listarTipoDocumento(_TipoDocumento var1);

   Integer insertTipoDocumento(_TipoDocumento var1);

   Integer actualizarTipoDocumento(_TipoDocumento var1);

   Integer eliminarTipoDocumento(_TipoDocumento var1);
}

package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._DocumentoCpe;

public interface _DocumentoService {
   List<_DocumentoCpe> listarDocumento(_DocumentoCpe var1);

   Integer insertarDocumento(_DocumentoCpe var1);

   Integer actualizarDocumento(_DocumentoCpe var1);

   Integer eliminarDocumento(_DocumentoCpe var1);

   _DocumentoCpe retornaDocumentoId(_DocumentoCpe var1);

   _DocumentoCpe retornaDocumentoCPEXML(_DocumentoCpe var1);

   String retornaultimonrocomprobante(_DocumentoCpe var1);

   _DocumentoCpe retornaDocumentoPorId(_DocumentoCpe var1);
}

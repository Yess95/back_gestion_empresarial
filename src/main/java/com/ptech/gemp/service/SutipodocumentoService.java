package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Sutipodocumento;

public interface SutipodocumentoService {
   List<Sutipodocumento> retornaSutipodocumentoPorEstado(Sutipodocumento var1);

   List<Sutipodocumento> comboSutipodocumentoidentidad();

   Integer insertarSutipodocumento(Sutipodocumento var1);

   Integer actualizarSutipodocumento(Sutipodocumento var1);

   Integer eliminarSutipodocumento(Sutipodocumento var1);

   Integer verificarSutipodocumento(Sutipodocumento var1);
}

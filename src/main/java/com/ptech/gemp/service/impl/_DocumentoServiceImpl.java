package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._DocumentoCpe;
import com.ptech.gemp.mappers.DocumentoMapper;
import com.ptech.gemp.service._DocumentoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("documentoService")
public class _DocumentoServiceImpl implements _DocumentoService {
   @Resource(
      name = "documentoMapper"
   )
   DocumentoMapper documentoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarDocumento(_DocumentoCpe documento) {
      return 0;
   }

   @Override
   public _DocumentoCpe retornaDocumentoId(_DocumentoCpe documento) {
      return new _DocumentoCpe();
   }

   @Override
   public Integer actualizarDocumento(_DocumentoCpe id_documento) {
      return 0;
   }

   @Override
   public Integer eliminarDocumento(_DocumentoCpe id_documento) {
      return 0;
   }

   @Override
   public _DocumentoCpe retornaDocumentoCPEXML(_DocumentoCpe documento) {
      return new _DocumentoCpe();
   }

   @Override
   public String retornaultimonrocomprobante(_DocumentoCpe id_documento) {
      String nro_comprobante = "";

      try {
         if (nro_comprobante != null && nro_comprobante != "") {
            nro_comprobante = Long.toString(Long.parseLong(nro_comprobante) + 1L);
            nro_comprobante = String.format("%7s", nro_comprobante).replace(' ', '0');
         } else {
            nro_comprobante = "0000001";
            System.out.println("Primer numero de comprobante => " + nro_comprobante);
         }

         System.out.println("Ultimo numero de comprobante => " + nro_comprobante);
         return nro_comprobante;
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaultimonrocomprobante. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _DocumentoCpe retornaDocumentoPorId(_DocumentoCpe id_documento) {
      return new _DocumentoCpe();
   }

   @Override
   public List<_DocumentoCpe> listarDocumento(_DocumentoCpe docu) {
      new ArrayList();

      try {
         return this.documentoMapper.listarDocumento(docu);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}

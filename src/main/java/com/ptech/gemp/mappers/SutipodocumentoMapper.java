package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain.Sutipodocumento;
import org.springframework.stereotype.Repository;

@Repository("sutipodocumentoMapper")
public interface SutipodocumentoMapper {
   @Select({" select * from sutipodocumento where estado=#{estado} "})
   List<Sutipodocumento> retornaSutipodocumentoPorEstado(Sutipodocumento var1);

   @Delete({" delete from  sutipodocumento where idsutipodocumento=#{idsutipodocumento}; "})
   Integer eliminaProducto(Sutipodocumento var1);

   @Select({"select codigosunat,descripcion,longmax from sutipodocumentoidentidad"})
   List<Sutipodocumento> comboSutipodocumentoidentidad();

   @Insert({"insert into sutipodocumento (codigosunat, descripcion, estado) values (#{codigosunat}, #{descripcion},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_sutipodocumento') as idsutipodocumento"},
      keyProperty = "idsutipodocumento",
      before = false,
      resultType = int.class
   )
   Integer insertarSuTipoDocumento(Sutipodocumento var1);

   @Update({"update sutipodocumento set codigosunat=#{codigosunat}, descripcion=#{descripcion}, estado=#{estado} where idsutipodocumento=#{idsutipodocumento};"})
   Integer actualizarSuTipoDocumento(Sutipodocumento var1);

   @Delete({"delete from sutipodocumento where idsutipodocumento=#{idsutipodocumento};"})
   Integer eliminarSuTipoDocumento(Sutipodocumento var1);

   @Select({"SELECT COUNT (codigosunat) FROM sutipodocumento where codigosunat=#{codigosunat} ;"})
   Integer verificarCodSunat(Sutipodocumento var1);
}

package com.ptech.gemp.mappers;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain.Valores_Iniciales;

@Mapper
public interface Valores_inicialesMapper {
   @Insert({"insert into valores_iniciales ( id_empresa, ano, valor_inicial) values(#{id_empresa}, #{ano}, #{valor_inicial});"})
   @SelectKey(
      statement = {"select currval('sec_valores_iniciales') as id_valores_iniciales"},
      keyProperty = "id_valores_iniciales",
      before = false,
      resultType = int.class
   )
   Integer insertarValoresInciales(Valores_Iniciales var1);

   @Select({"SELECT * FROM valores_iniciales WHERE id_empresa = #{id_empresa}  order by ano desc limit 1 "})
   Valores_Iniciales listaValoresIniciales(Valores_Iniciales var1);

   @Update({"update valores_iniciales set id_empresa=#{id_empresa}, ano=#{ano},  valor_inicial=#{valor_inicial} where id_valores_iniciales=#{id_valores_iniciales}"})
   Integer actualizarValoresIniciales(Valores_Iniciales var1);

   @Select({"SELECT * FROM valores_iniciales WHERE ano= #{ano} and id_empresa = #{id_empresa}"})
   Valores_Iniciales listaValoresPorAño(Valores_Iniciales var1);

   @Select({"SELECT * FROM valores_iniciales WHERE id_empresa=#{id_empresa} and ano= #{ano}"})
   Valores_Iniciales RetornarValoreInicialxano(Valores_Iniciales var1);
}

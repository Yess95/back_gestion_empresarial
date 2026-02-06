package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Perfilespaginas;
import com.ptech.gemp.mappers.PerfilespaginasMapper;
import com.ptech.gemp.service.PerfilespaginasService;
import org.springframework.stereotype.Service;

@Service("perfilespaginasService")
public class PerfilespaginasServiceImpl implements PerfilespaginasService {
   @Resource(
      name = "perfilespaginasMapper"
   )
   PerfilespaginasMapper perfilespaginasMapper;

   @Override
   public List<Perfilespaginas> retornaPerfilespaginas() {
      new ArrayList();
      return this.perfilespaginasMapper.retornaPerfilespaginas();
   }

   @Override
   public List<Perfilespaginas> retornaPerfilespaginasTodas() {
      new ArrayList();
      return this.perfilespaginasMapper.retornaPerfilespaginasTodas();
   }

   @Override
   public List<Perfilespaginas> retornaPerfilespaginasLikePorNombre(Perfilespaginas idperfilespaginas) {
      new ArrayList();
      return this.perfilespaginasMapper.retornaPerfilespaginasLikePorNombre(idperfilespaginas);
   }

   @Override
   public List<Perfilespaginas> retornaPerfilespaginasPorEstado(Perfilespaginas idperfilespaginas) {
      new ArrayList();
      return this.perfilespaginasMapper.retornaPerfilespaginasPorEstado(idperfilespaginas);
   }

   @Override
   public List<Perfilespaginas> retornaPerfilespaginasPorPerfil(Perfilespaginas idperfilespaginas) {
      new ArrayList();
      return this.perfilespaginasMapper.retornaPerfilespaginasPorPerfil(idperfilespaginas);
   }

   @Override
   public Perfilespaginas retornaObjPerfilespaginas(Perfilespaginas idperfilespaginas) {
      return this.perfilespaginasMapper.retornaObjPerfilespaginas(idperfilespaginas);
   }

   @Override
   public Integer updatePerfilespaginas(Perfilespaginas idperfilespaginas) {
      return this.perfilespaginasMapper.updatePerfilespaginas(idperfilespaginas);
   }

   @Override
   public Integer insertaPerfilespaginas(Perfilespaginas idperfilespaginas) {
      return this.perfilespaginasMapper.insertaPerfilespaginas(idperfilespaginas);
   }

   @Override
   public Integer insertaPerfilespaginaslist(List<Perfilespaginas> idperfilespaginas) {
      return this.perfilespaginasMapper.insertaPerfilespaginaslist(idperfilespaginas);
   }

   @Override
   public Integer eliminaPerfilespaginas(Perfilespaginas idperfilespaginas) {
      return this.perfilespaginasMapper.eliminaPerfilespaginas(idperfilespaginas);
   }

   @Override
   public Perfilespaginas retornaObjPerfilespaginasPorIdPerIdPagina(Perfilespaginas idperfilespaginas) {
      return this.perfilespaginasMapper.retornaObjPerfilespaginasPorIdPerIdPagina(idperfilespaginas);
   }
}

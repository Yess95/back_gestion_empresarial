package com.ptech.gemp.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import com.ptech.gemp.domain.Periodo;
import com.ptech.gemp.service.ReporteService;
import org.springframework.stereotype.Service;

@Service("reporteService")
public class ReportelServiceImpl implements ReporteService {
   @Override
   public List<Periodo> LunesPorMes(String periodo) throws Exception {
      String[] MES = new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
      List<Periodo> periodoglobal = new ArrayList<>();

      for (int i = 1; i < 13; i++) {
         Periodo mes = new Periodo();
         String fini = periodo + "-0" + i + "-01";
         String ffin = periodo + "-0" + (i + 1) + "-01";
         SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
         new ArrayList();
         Calendar cini = Calendar.getInstance();

         try {
            cini.setTime(formatter.parse(fini));
            Calendar cfin = Calendar.getInstance();
            cfin.setTime(formatter.parse(ffin));
            List<String> auxiliar = new ArrayList<>();
            mes.setLsLista(auxiliar);

            for (; cfin.after(cini); cini.add(5, 1)) {
               if (cini.get(7) == 2) {
                  mes.getLsLista().add(formatter.format(cini.getTime()));
               }
            }

            mes.setMes(MES[i - 1]);
            mes.setPeriodo_anno(periodo);
         } catch (Exception var13) {
            var13.printStackTrace();
            throw var13;
         }

         periodoglobal.add(mes);
      }

      return periodoglobal;
   }
}

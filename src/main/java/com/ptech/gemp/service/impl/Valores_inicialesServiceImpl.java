package com.ptech.gemp.service.impl;

import java.util.Map;
import com.ptech.gemp.domain.Valores_Iniciales;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.mappers.Valores_inicialesMapper;
import com.ptech.gemp.service.Valores_InicialesService;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.service._CuentaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("valores_adicionalesService")
public class Valores_inicialesServiceImpl implements Valores_InicialesService {
   @Autowired
   Valores_inicialesMapper valoresInicialesMapper;
   @Autowired
   _Centro_CostoService centroCostosService;
   @Autowired
   _CuentaService cuentaService;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarValoresInciales(Valores_Iniciales valores) {
      Integer insert = 0;

      try {
         return this.valoresInicialesMapper.insertarValoresInciales(valores);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarValoresInciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Valores_Iniciales listaValoresIniciales(Valores_Iniciales valores) {
      new Valores_Iniciales();

      try {
         return this.valoresInicialesMapper.listaValoresIniciales(valores);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaValoresIniciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarValoresIniciales(Valores_Iniciales valores) {
      Integer update = 0;

      try {
         return this.valoresInicialesMapper.actualizarValoresIniciales(valores);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarValoresIniciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Valores_Iniciales listaValoresPorAño(Valores_Iniciales valores) {
      new Valores_Iniciales();

      try {
         return this.valoresInicialesMapper.listaValoresPorAño(valores);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaValoresPorAño. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Valores_Iniciales RetornarValoreInicialxano(Valores_Iniciales valores) {
      new Valores_Iniciales();

      try {
         Valores_Iniciales lista = this.valoresInicialesMapper.RetornarValoreInicialxano(valores);
         if (lista == null) {
            Valores_Iniciales valores_ini = new Valores_Iniciales();
            valores_ini.setValor_inicial(0.0);
            valores_ini.setAno(valores_ini.getAno());
            valores_ini.setId_empresa(valores_ini.getId_empresa());
            lista = valores_ini;
         }

         return lista;
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " RetornarValoreInicialxano. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Valores_Iniciales retornaValoresInicialesPorAnoEmpresa(Valores_Iniciales valores) {
      new Valores_Iniciales();
      Double[] suma_ingresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] suma_egresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] inicio_caja = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] flujo_caja_neto = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] saldo_final = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         Valores_Iniciales val_ini = this.valoresInicialesMapper.RetornarValoreInicialxano(valores);
         if (val_ini == null) {
            Integer ano_int = Integer.parseInt(valores.getAno());
            ano_int = ano_int - 1;
            String ano = ano_int.toString();
            _Centro_Costo ccostos = new _Centro_Costo();
            ccostos.setId_empresa(valores.getId_empresa());
            ccostos.setPeriodo_anno(ano);
            _Cuenta cta = new _Cuenta();
            cta.setId_empresa(valores.getId_empresa());
            cta.setPeriodo_anno(ano);
            Double[] total_ingresos_operativos = this.centroCostosService.retornaTotalIngresosOperativosFlujoCaja(ccostos);
            Double[] total_egresos_operativos = this.centroCostosService.retornaTotalEgresosOperativosFlujoCaja(ccostos);
            Map<String, Double[]> total_flujo_de_inversion = this.cuentaService.retornaTotalFlujodeInversionFlujoCaja(cta);
            Double[] total_ingresos_financieros = this.cuentaService.retornaTotalIngresosFinancierosFlujoCaja(cta);
            Double[] total_egresos_finanacieros = this.cuentaService.retornaTotalEgresosFinancierosFlujoCaja(cta);
            Double[] ingesos_inversion = total_flujo_de_inversion.get("I");
            Double[] egresos_inversion = total_flujo_de_inversion.get("E");

            for (int i = 0; i < 12; i++) {
               suma_ingresos[i] = total_ingresos_operativos[i] + ingesos_inversion[i] + total_ingresos_financieros[i];
               suma_egresos[i] = total_egresos_operativos[i] + egresos_inversion[i] + total_egresos_finanacieros[i];
            }

            for (int i = 0; i < 12; i++) {
               flujo_caja_neto[i] = suma_ingresos[i] - suma_egresos[i];
               if (i != 0) {
                  saldo_final[i] = inicio_caja[i - 1] + flujo_caja_neto[i];
                  inicio_caja[i] = saldo_final[i];
               } else {
                  saldo_final[i] = inicio_caja[i] + flujo_caja_neto[i];
               }
            }

            Valores_Iniciales valores_ini = new Valores_Iniciales();
            valores_ini.setValor_inicial(saldo_final[11]);
            valores_ini.setAno(valores_ini.getAno());
            valores_ini.setId_empresa(valores_ini.getId_empresa());
            val_ini = valores_ini;
         }

         return val_ini;
      } catch (Exception var20) {
         LOG.error(this.getClass().getSimpleName() + " retornaValoresInicialesPorAnoEmpresa. ERROR : " + var20.getMessage());
         throw var20;
      }
   }
}

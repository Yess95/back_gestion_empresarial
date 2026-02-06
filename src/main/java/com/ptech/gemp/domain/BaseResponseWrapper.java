package com.ptech.gemp.domain;

import java.util.Map;

public class BaseResponseWrapper {
   private boolean ok;
   private String message;
   private Map<String, Object> data;

   public boolean isOk() {
      return this.ok;
   }

   public void setOk(boolean ok) {
      this.ok = ok;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public Map<String, Object> getData() {
      return this.data;
   }

   public void setData(Map<String, Object> data) {
      this.data = data;
   }
}

package com.ptech.gemp.mail;

public class ParametrosMail {
   private String mailHost;
   private Integer mailPort;
   private String mailProtocol;
   private String mailUsername;
   private String mailPassword;

   public String getMailHost() {
      return this.mailHost;
   }

   public void setMailHost(String mailHost) {
      this.mailHost = mailHost;
   }

   public Integer getMailPort() {
      return this.mailPort;
   }

   public void setMailPort(Integer mailPort) {
      this.mailPort = mailPort;
   }

   public String getMailProtocol() {
      return this.mailProtocol;
   }

   public void setMailProtocol(String mailProtocol) {
      this.mailProtocol = mailProtocol;
   }

   public String getMailUsername() {
      return this.mailUsername;
   }

   public void setMailUsername(String mailUsername) {
      this.mailUsername = mailUsername;
   }

   public String getMailPassword() {
      return this.mailPassword;
   }

   public void setMailPassword(String mailPassword) {
      this.mailPassword = mailPassword;
   }
}

package com.ptech.gemp.domain;

public class MailRequestWrapper {
   private Integer documentId;
   private String companyId;
   private String file;
   private String documentCode;
   private String documentType;

   public String getDocumentCode() {
      return this.documentCode;
   }

   public void setDocumentCode(String documentCode) {
      this.documentCode = documentCode;
   }

   public Integer getDocumentId() {
      return this.documentId;
   }

   public void setDocumentId(Integer documentId) {
      this.documentId = documentId;
   }

   public String getCompanyId() {
      return this.companyId;
   }

   public void setCompanyId(String companyId) {
      this.companyId = companyId;
   }

   public String getFile() {
      return this.file;
   }

   public void setFile(String file) {
      this.file = file;
   }

   public String getDocumentType() {
      return this.documentType;
   }

   public void setDocumentType(String documentType) {
      this.documentType = documentType;
   }
}

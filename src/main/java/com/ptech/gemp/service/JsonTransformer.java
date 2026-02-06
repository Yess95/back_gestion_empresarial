package com.ptech.gemp.service;

public interface JsonTransformer {
   String toJson(Object var1);

   Object fromJson(String var1, Class var2);
}

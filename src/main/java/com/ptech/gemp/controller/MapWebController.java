package com.ptech.gemp.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MapWebController {
   @RequestMapping({"/home.do"})
   public String getMapIni(Model model, HttpServletRequest request) throws Exception {
      return "home/index";
   }

   @RequestMapping({"/public.do"})
   public String getPublic(Model model, HttpServletRequest request) throws Exception {
      return "public/index";
   }

   @RequestMapping({"*"})
   public String hello(HttpServletRequest request) {
      return "public/index";
   }
}

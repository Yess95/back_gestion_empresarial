package com.ptech.gemp.exception;

import com.google.gson.Gson;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@RestController
public class ResponseExceptionHandler extends ResponseEntityExceptionHandler {
   private static final Logger LOG = LoggerFactory.getLogger(ResponseExceptionHandler.class);

   @ExceptionHandler({ExceptionResponse.class})
   @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
   public final ExceptionResponse handleException(ExceptionResponse ex, WebRequest request) {
      ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMensaje(), ex.getDetalles(), ex.getJsonSender());
      exceptionResponse.setStackTrace(new StackTraceElement[0]);
      exceptionResponse.setTypeException(ex.getStackTrace()[0].getClassName());
      exceptionResponse.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
      exceptionResponse.setError(HttpStatus.INTERNAL_SERVER_ERROR.name());
      String json = null;

      try {
         Gson gson = new Gson();
         json = gson.toJson(ex.getJsonSender());
         System.out.println(json);
      } catch (Exception var6) {
         LOG.error(ex.getMensaje(), new RuntimeException(ex.getDetalles()));
         return exceptionResponse;
      }

      LOG.error(ex.getMensaje() + " -- jsonSender:" + json, new RuntimeException(ex.getDetalles()));
      return exceptionResponse;
   }

   protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
      ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage());
      exceptionResponse.setStackTrace(new StackTraceElement[0]);
      exceptionResponse.setTypeException(ex.getStackTrace()[0].getClassName());
      exceptionResponse.setCode(status.value());
      exceptionResponse.setError(status.name());
      LOG.error("handleMethodArgumentNotValid. ERROR : " + ex.getMessage(), new RuntimeException(exceptionResponse.getDetalles()));
      return new ResponseEntity(exceptionResponse, headers, status);
   }

   protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
      ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage());
      exceptionResponse.setStackTrace(new StackTraceElement[0]);
      exceptionResponse.setTypeException(ex.getStackTrace()[0].getClassName());
      exceptionResponse.setCode(status.value());
      exceptionResponse.setError(status.name());
      LOG.error("handleHttpMessageNotReadable. ERROR : " + ex.getMessage(), new RuntimeException(exceptionResponse.getDetalles()));
      return new ResponseEntity(exceptionResponse, headers, status);
   }

   protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
      HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatus status, WebRequest request
   ) {
      ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage());
      exceptionResponse.setStackTrace(new StackTraceElement[0]);
      exceptionResponse.setTypeException(ex.getStackTrace()[0].getClassName());
      exceptionResponse.setCode(status.value());
      exceptionResponse.setError(status.name());
      LOG.error("handleHttpRequestMethodNotSupported. ERROR : " + ex.getMessage(), new RuntimeException(exceptionResponse.getDetalles()));
      return new ResponseEntity(exceptionResponse, headers, status);
   }

   protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
      HttpMediaTypeNotSupportedException ex, HttpHeaders headers, HttpStatus status, WebRequest request
   ) {
      ExceptionResponse exceptionResponse = new ExceptionResponse(new Date(), ex.getMessage());
      exceptionResponse.setStackTrace(new StackTraceElement[0]);
      exceptionResponse.setTypeException(ex.getStackTrace()[0].getClassName());
      exceptionResponse.setCode(status.value());
      exceptionResponse.setError(status.name());
      LOG.error("handleHttpMediaTypeNotSupported. ERROR : " + ex.getMessage(), new RuntimeException(exceptionResponse.getDetalles()));
      return new ResponseEntity(exceptionResponse, headers, status);
   }
}

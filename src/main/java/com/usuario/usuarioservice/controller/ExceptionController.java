package com.usuario.usuarioservice.controller;

import com.usuario.usuarioservice.entity.ErrorMessage;
import com.usuario.usuarioservice.exception.UsuarioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.Timestamp;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(UsuarioException.class)
    public ResponseEntity<ErrorMessage> manejarRecursoEncontrado() {
        ErrorMessage errorMessage = new ErrorMessage();
        errorMessage.setTimestamp(new Timestamp(System.currentTimeMillis()));
        errorMessage.setDetail("Usuario ya existe");
        errorMessage.setCodigo(HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.ofNullable(errorMessage);
    }
}

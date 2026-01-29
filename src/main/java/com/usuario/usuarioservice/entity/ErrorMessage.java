package com.usuario.usuarioservice.entity;
import lombok.*;
import java.sql.Timestamp;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorMessage {
    private Timestamp timestamp;
    private int codigo;
    private String detail;
}

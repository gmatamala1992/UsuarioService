package com.usuario.usuarioservice.entity;

import com.usuario.usuarioservice.dto.PhonesDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    @Id
    @GeneratedValue
    private UUID id;
    private Date created;
    private Date lastLogin;
    @Column(length = 1024)
    private String token;
    private boolean isActive;
    private String name;
    private String email;
    private String password;
    private String phones;


}
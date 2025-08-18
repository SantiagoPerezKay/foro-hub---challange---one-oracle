package com.one_oracle.foro.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


public record LoginRequest(String usuario, String password) {
    @Override
    public String usuario() {
        return usuario;
    }

    @Override
    public String password() {
        return password;
    }
}

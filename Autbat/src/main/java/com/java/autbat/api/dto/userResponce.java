package com.java.autbat.api.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@NoArgsConstructor

public class userResponce {

    @SuppressWarnings("deprecation")
    @NotNull
    private Long idUser;
    @SuppressWarnings("deprecation")
    @NotNull
    private String email;
    @SuppressWarnings("deprecation")
    @NotNull
    private String password;


}
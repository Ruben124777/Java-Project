package com.proj.model;

import com.proj.enums.State;
import com.proj.request.UserRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class user {

    private int id;

    private String name;

    private String surname;

    private int year;

    private String email;

    private String password;

    private String VerificationCode;

    private State state;

    private String resetToken;


}

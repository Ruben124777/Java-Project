package com.proj.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {


    private String name;
    private String surname;
    private int year;
    private String email;
    private String password;

}

package com.sgt.test.Model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {
    private int userId;
    private String username;
    private String password;
    private String email;
    private String mobileno;
    private String token;
}

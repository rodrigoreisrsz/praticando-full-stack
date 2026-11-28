package com.reis.demo.dto.response;


import com.reis.demo.entities.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String email;
    private String jwt;



    public UserResponse(){
    }

    public UserResponse(User user, String jwt) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.jwt = jwt;
    }

}

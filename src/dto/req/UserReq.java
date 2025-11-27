package dto.req;

import model.enums.Role;

public class UserReq {

    private String username;
    private String email;
    private String password;
    private Role role;

    public UserReq(String username , String email , String password , Role role){

        this.username = username;
        this.email = email;
        this.role = role;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole(){
        return role;
    }

    
}
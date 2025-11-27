package dto.res;

import model.enums.Role;

public class UserRes {

    private String username;
    private String email;
    private String message;
    private Role role;
   

    public UserRes(String username , String email , Role role ,  String msg ){

        this(username, email, role);
        this.message = msg;
    }

    public UserRes(String username , String email , Role role ){
        this.username = username;
        this.email = email;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getMsg(){
        return message;
    }

    public Role getRole(){
        return role;
    }
    
}

package model;

import model.enums.Role;

public class Technician extends User {

    public Technician(int id , String username , String email , String password ){
        
        super(id, username, email, password, Role.TECHNICIAN);
    }
    
}

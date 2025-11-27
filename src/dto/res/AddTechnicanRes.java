package dto.res;

import model.enums.Role;

public class AddTechnicanRes extends UserRes{

    private int resolveCount;
   

    public AddTechnicanRes(String username , String email , Role role , int count , String msg ){

        super(username, email, role , msg);
        this.resolveCount = count;
    }


    public int getResolveCount(){
        return resolveCount;
    }
    
    
}

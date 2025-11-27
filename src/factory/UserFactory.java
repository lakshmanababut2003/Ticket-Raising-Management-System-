package factory;

import dto.res.UserRes;
import service.exception.NotFoundException;
import view.AdminView;
import view.TechnicianView;
import view.interfaces.ShowDashboard;

public class UserFactory {

    private  static UserFactory instance;

    private UserFactory(){}

    public static UserFactory getUserFactory(){

         if(instance == null){
            instance = new UserFactory();
        }

        return instance;
    }

    public ShowDashboard getUserDashbaord(UserRes user){

        
        switch(user.getRole().name()){
            case "ADMIN":{
                return new AdminView(user);
            }
            case "TECHNICIAN":{
                return new TechnicianView(user);
            }
            default:{
                throw new NotFoundException("Invalid Role (404)");
            }
        }
    }
    
}

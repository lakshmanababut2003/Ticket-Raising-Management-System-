package view;

import java.util.Scanner;

import dto.req.LoginReq;
import dto.res.UserRes;
import factory.UserFactory;
import menu.Menu;
import model.enums.Role;
import service.AuthService;
import service.exception.InvalidUserException;
import service.exception.NotFoundException;
import util.HashUtil;
import util.InputUtil;
import util.Validotor;

public class LoginView {

    private final AuthService authService ;
    private final CustomerView customerView;

    public LoginView(){
        this.authService = new AuthService();
        this.customerView = new CustomerView();
    }

    public void loginPage(){

         Scanner sc = InputUtil.getScanner();
        int choice;

        do{
         Menu.EntryMenu();
         choice = Validotor.getValidChoice(sc);

         switch(choice){
            case -1:{
                break;
            }
            case 1:{
                customerView.userDashboard();
                break;
            }
            case 2:{
                doLogin(sc);
                break;
            }
            case 3:{
                sc.close();
                System.out.println("Exiting...");
                break;
            }
            default:{
                System.out.println("Wrong Choice...");
                break;
            }
         }

        }
        while(choice != 3);
    }

   
   
    private void doLogin(Scanner sc){
         String email = Validotor.getValidInput(sc, "email");

        if(email == null){
            return;
        }

        String password = Validotor.getValidInput(sc, "password");
        
        if(password == null){
            return;
        }

        UserRes res ;

        try{
            res = authService.checkValidUser(new LoginReq(email, HashUtil.makeHashedPassword(password)));
            System.out.println(res.getMsg() + " Welcome Back : " + res.getUsername());
        }
        catch(InvalidUserException e){
            System.out.println(e.getMessage());
            return;
        }

        redirect(res);
    }

    private void redirect(UserRes res){

        try{
            UserFactory.getUserFactory().getUserDashbaord(res).userDashboard();
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }
    }
    
}

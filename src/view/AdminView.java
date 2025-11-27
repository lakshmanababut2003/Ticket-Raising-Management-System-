package view;

import java.util.Scanner;

import dto.req.UserReq;
import dto.res.UserRes;
import menu.Menu;
import model.enums.Role;
import model.enums.Status;
import service.AdminServiceImpl;
import service.exception.AlreadyExistsException;
import service.exception.NotFoundException;
import service.interfaces.AdminService;
import util.HashUtil;
import util.InputUtil;
import util.TableUtil;
import util.Validotor;
import view.interfaces.ShowDashboard;

public class AdminView implements ShowDashboard {

    private final AdminService adminService;
    private final UserRes user;

    public AdminView(UserRes user){
        this.user = user;
        this.adminService = new AdminServiceImpl();
    }

    @Override
    public void userDashboard(){

        System.out.println("Welcome Admin Dashboard....");

        Scanner sc = InputUtil.getScanner();
        int choice;

        do{
            Menu.adminMenu();
            choice = Validotor.getValidChoice(sc);

            switch(choice){
                case -1:{
                    break;
                }
                case 1:{
                    addUser(sc);
                    break;
                }
                case 2:{
                    viewAllUsers();
                    break;
                }
                case 3:{
                    viewAllTickets();
                    break;
                }
                case 4:{
                    viewByStatus(sc);
                    break;
                }
                case 5:{
                    viewByTechnician(sc);
                    break;
                }
                case 6:{
                    System.out.println("Logout...");
                    break;
                }
                default:{
                    System.out.println("Wrong Choice");
                    break;
                }
            }

        }
        while(choice != 6);

    }

    private void addUser(Scanner sc){

        String userName = Validotor.getValidInput(sc, "Username");

        if(userName == null){
            return;
        }

        String email = Validotor.getValidInput(sc, "Email");

        if(email == null){
            return;
        }

        String password = Validotor.getValidInput(sc, "Password");

        if(password == null){
            return;
        }

        Role role = null;

        System.out.println("1.Admin");
        System.out.println("2.Technician");
        System.out.println("3.Exit");

        int choice = Validotor.getValidChoice(sc);

        switch(choice){
            case 1:{
                role = Role.ADMIN;
                break;
            }
            case 2:{
                role = Role.TECHNICIAN;
                break;
            }
            case 3:{
                break;
            }
            default:{
                System.out.println("Wrong Choice...");
                break;
            }
        }

        if(role == null){
            System.out.println("Invalid Role..");
            return;
        }

        UserRes res ;

        try{
          res = adminService.addUser(new UserReq(userName, email, HashUtil.makeHashedPassword(password), role));
          System.out.println(res.getMsg());
        }
        catch(AlreadyExistsException e){
            System.out.println(e.getMessage());
            return;
        }

        TableUtil.userRecord(res);

    }

    private void viewAllUsers(){
        try{
          TableUtil.usertable(adminService.viewAllUsers());
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    private void viewAllTickets(){

        try{
            TableUtil.ticketTable(adminService.viewAllTickets());
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    private void viewByStatus(Scanner sc){

        System.out.println("1.OPEN");
        System.out.println("2.INPROGRESS");
        System.out.println("3.CLOSED");
        System.out.println("4.exit");

        int choice = Validotor.getValidChoice(sc);
        Status status = null;

        switch(choice){
            case 1:{
                status = Status.OPEN;
                break;
            }
            case 2:{
                status = Status.INPROGRSS;
                break;
            }
            case 3:{
                status = Status.CLOSED;
                break;
            }
            case 4:{
                break;
            }
            default:{
                System.out.println("Invalid Choice...");
                break;
            }
        }

        if(status == null){
            return;
        }

          try{
            TableUtil.ticketTable(adminService.viewByStatus(status));
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }


    }

    private void viewByTechnician(Scanner sc){

        String userName = Validotor.getValidInput(sc, "Technician Name");

        if(userName == null){
            return;
        }

           try{
            TableUtil.ticketTable(adminService.viewByTechnicains(userName));
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }

    }


    
}

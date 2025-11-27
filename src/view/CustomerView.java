package view;

import java.util.Scanner;

import dto.req.TicketReq;
import dto.res.TicketRes;
import menu.Menu;
import model.enums.Prority;
import model.enums.Status;
import service.TicketService;
import service.exception.NotFoundException;
import service.interfaces.CustomerService;
import util.InputUtil;
import util.TableUtil;
import util.Validotor;
import view.interfaces.ShowDashboard;

public class CustomerView implements ShowDashboard {

    private final CustomerService customerService;

    public CustomerView(){
        this.customerService = new TicketService();
    }

    @Override
    public void userDashboard(){

        Scanner sc = InputUtil.getScanner();
        int choice;

        do{
            Menu.customerMenu();
            choice = Validotor.getValidChoice(sc);

            switch(choice){
                case -1:{
                    break;
                }
                case 1:{
                    raiseTicket(sc);
                    break;
                }
                case 2:{
                    viewTicketStatus(sc);
                    break;
                }
                case 3:{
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

    private void raiseTicket(Scanner sc){

        String cusName = Validotor.getValidInput(sc, "Customer Name");

        if(cusName == null){
            return;
        }

        String issuse = Validotor.getValidInput(sc, "Issuse (Within a line)");

        if(issuse == null){
            return;
        }

        Prority prority = null;

        System.out.println("1.Low");
        System.out.println("2.Medium");
        System.out.println("3.High");
        System.out.println("4.Exit");

        int choice = Validotor.getValidChoice(sc);

        switch(choice){
            case 1:{
                prority = Prority.LOW;
                break;
            }
            case 2:{
                prority = Prority.MEDIUM;
                break;
            }
            case 3:{
                prority = Prority.HIGH;
                break;
            }
            case 4:{
                System.out.println("Exit..");
                break;
            }
            default:{
                System.out.println("Wrong Choice...");
                break;
            }
        }

        if(prority == null){
            return;
        }

        TicketRes res = customerService.ticketRaising(new TicketReq(cusName, issuse, prority, Status.OPEN));

        TableUtil.customerTicketRecord(res);
    }

    private void viewTicketStatus(Scanner sc){

        String ticketId = Validotor.getValidInput(sc, "Ticket Id ");

        TicketRes res ;

        try{
          res = customerService.ticketStatus(ticketId);
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
            return;
        }

        TableUtil.customerTicketRecord(res);

        
    }
    
}

package view;

import java.util.Scanner;

import dto.res.TicketRes;
import dto.res.UserRes;
import menu.Menu;
import service.TicketService;
import service.exception.AlreadyExistsException;
import service.exception.InvalidUserException;
import service.exception.NotFoundException;
import service.interfaces.TechnicianService;
import util.InputUtil;
import util.TableUtil;
import util.Validotor;
import view.interfaces.ShowDashboard;

public class TechnicianView implements ShowDashboard {

    private final TechnicianService technicianService;
    private final UserRes user;

    public TechnicianView(UserRes user){
        this.technicianService = new TicketService();
        this.user = user;
    }

    @Override
    public void userDashboard(){

        Scanner sc = InputUtil.getScanner();
        int choice;

        do{
            Menu.techncianMenu();
            choice = Validotor.getValidChoice(sc);

            switch(choice){
                case 1:{
                    viewOpenTicket();
                    break;
                }
                case 2:{
                    pickTicket(sc);
                    break;
                }
                case 3:{
                    updateStatus(sc);
                    break;
                }
                case 4:{    
                    System.out.println("Logout...");
                    break;
                }
                default:{
                    System.out.println("Wrong Choice...");
                    break;
                }
            }

        }
        while(choice != 4);
    }

    private void viewOpenTicket(){

        try{
        TableUtil.ticketTable(technicianService.viewOpenTickets());
        }
        catch(NotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    private void pickTicket(Scanner sc){

        viewOpenTicket();
        String ticketId = Validotor.getValidInput(sc, "Ticket Id ");

        if(ticketId == null){
            return;
        }

        TicketRes res ;

        try{
            res = technicianService.pickTicket(ticketId , user.getUsername());
        }
        catch(AlreadyExistsException | NotFoundException e){
            System.out.println(e.getMessage());
            return;
        }

        TableUtil.customerTicketRecord(res);


    }

    private void updateStatus(Scanner sc){

        String ticketId = Validotor.getValidInput(sc, "Ticket Id");

        if(ticketId == null){
            return;
        }

        String resolveMsg = Validotor.getValidInput(sc, "Resolve Message");

        if(resolveMsg == null){
            return;
        }

        TicketRes res;

        try{
            res = technicianService.updateTicket(ticketId, resolveMsg , user.getUsername());
        }
        catch(NotFoundException | AlreadyExistsException | InvalidUserException e){
            System.out.println(e.getMessage());
            return;
        }

        TableUtil.ticketrecord(res);

    }
    
}

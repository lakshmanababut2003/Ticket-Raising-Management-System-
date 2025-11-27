package util;

import java.util.List;

import dto.res.TicketRes;
import dto.res.UserRes;

public class TableUtil {

    public static void userRecord(UserRes res){

        if(res == null){
            return;
        }

        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-20s | %-30s | %-10s\n", "Username" , "Email" , "Role"));
        sb.append("--------------------------------------------------------------------\n");
        sb.append(String.format("%-20s | %-30s | %-10s\n", res.getUsername() , res.getEmail() , res.getRole()));

        System.out.println(sb);
    }

    public static void usertable(List<UserRes> users){

        if(users.isEmpty()){
            return;
        }

        
        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-20s | %-30s | %-10s\n", "Username" , "Email" , "Role"));
        sb.append("-------------------------------------------------------------------\n");
        for(UserRes user : users){
        sb.append(String.format("%-20s | %-30s | %-10s\n", user.getUsername() , user.getEmail() , user.getRole()));
        }

        System.out.println(sb);


    }

     public static void customerTicketRecord(TicketRes res){

        if(res == null){
            return;
        }

        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-10s | %-30s | %-10s | %-10s | %-50s\n", "Ticket ID" , "Issuse" , "Priority" , "Status" , "Resolve Msg"));
        sb.append("-----------------------------------------------------------------------------------------\n");
        sb.append(String.format("%-10s | %-30s | %-10s | %-10s | %-50s\n", res.getId() , res.getIssuse() , res.getPrority() , res.getStatus() , res.getResolveMsg()));

        System.out.println(sb);
    }

  public static void ticketTable(List<TicketRes> tickets){

    if(tickets.isEmpty()){
        return;
    }

    StringBuilder sb = new StringBuilder();

    String headerFormat =
        "%-5s | %-10s | %-15s | %-10s | %-10s | %-25s | %-10s | %-10s | %-10s\n";

    String rowFormat =
        "%-5s | %-10s | %-15s | %-10s | %-10s | %-25s | %-10s | %-10s | %-10s\n";

    sb.append(String.format(headerFormat,
        "Ticket ID", "Customer Name", "Issue", "Priority", "Status",
        "Technician", "Resolved Msg", "Raised Date", "Close Date"));

    sb.append("--------------------------------------------------------------------------------------------------------------------------------------------------\n");

    for (TicketRes ticket : tickets) {
        sb.append(String.format(rowFormat,
            ticket.getId(),
            ticket.getCusName(),
            ticket.getIssuse(),
            ticket.getPrority(),
            ticket.getStatus(),
            ticket.getTechnician(),
            ticket.getResolveMsg(),
            ticket.getCreatedAt(),
            ticket.getCloseAt()
        ));
    }

    System.out.println(sb);
}


public static void ticketrecord(TicketRes ticket){

    if(ticket == null){
        return;
    }

    StringBuilder sb = new StringBuilder();

    String headerFormat =
        "%-5s | %-10s | %-15s | %-10s | %-10s | %-25s | %-10s | %-10s | %-10s\n";

    String rowFormat =
        "%-5s | %-10s | %-15s | %-10s | %-10s | %-25s | %-10s | %-10s | %-10s\n";

    sb.append(String.format(headerFormat,
        "Ticket ID", "Customer Name", "Issue", "Priority", "Status",
        "Technician", "Resolved Msg", "Raised Date", "Close Date"));

    sb.append("--------------------------------------------------------------------------------------------------------------------------------------------------\n");

    sb.append(String.format(rowFormat,
        ticket.getId(),
        ticket.getCusName(),
        ticket.getIssuse(),
        ticket.getPrority(),
        ticket.getStatus(),
        ticket.getTechnician(),
        ticket.getResolveMsg(),
        ticket.getCreatedAt(),
        ticket.getCloseAt()
    ));

    System.out.println(sb);
}



    

    
    
}

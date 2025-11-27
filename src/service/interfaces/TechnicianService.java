package service.interfaces;

import java.util.List;

import dto.res.TicketRes;

public interface TechnicianService {

    List<TicketRes> viewOpenTickets();
    TicketRes pickTicket(String id , String userName);
    TicketRes updateTicket(String id , String resolveMsg , String userName);
    
}

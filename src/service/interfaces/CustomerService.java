package service.interfaces;


import dto.req.TicketReq;
import dto.res.TicketRes;

public interface CustomerService {

    TicketRes ticketRaising(TicketReq req);
    TicketRes ticketStatus(String id);
    
}

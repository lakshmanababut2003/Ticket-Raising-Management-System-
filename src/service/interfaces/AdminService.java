package service.interfaces;


import java.util.List;

import dto.req.UserReq;
import dto.res.TicketRes;
import dto.res.UserRes;
import model.enums.Status;

public interface AdminService {

    UserRes addUser(UserReq req);
    List<UserRes> viewAllUsers();
    List<TicketRes> viewAllTickets();
    List<TicketRes> viewByStatus(Status status);
    List<TicketRes> viewByTechnicains(String username);
    
}

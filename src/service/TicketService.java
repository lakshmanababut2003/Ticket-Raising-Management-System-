package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dto.req.TicketReq;
import dto.res.TicketRes;
import model.Ticket;
import model.User;
import model.enums.Status;
import repo.RepoInterface;
import repo.TicketRepo;
import repo.UserRepo;
import service.exception.AlreadyExistsException;
import service.exception.InvalidUserException;
import service.exception.NotFoundException;
import service.interfaces.CustomerService;
import service.interfaces.TechnicianService;

public class TicketService implements CustomerService , TechnicianService {

    private final RepoInterface<Ticket> ticketRepo;
    private final RepoInterface<User> userRepo;

    public TicketService(){
        this.ticketRepo = TicketRepo.getTicketRepo();
        this.userRepo = UserRepo.getUserRepo();
    }

    private static int idCounter =1 ;

    @Override
    public TicketRes ticketRaising(TicketReq req){

        Ticket ticket = new Ticket(
            "TRS-" + idCounter++, 
            req.getCusName(), 
            req.getIssuse(),
            req.getPrority(),
            req.getStatus(), 
            LocalDate.now()
        );

        ticketRepo.add(ticket);

         return new TicketRes(ticket.getId(),
         ticket.getCusName(),
          ticket.getIssuse(),
           ticket.getPrority(),
            ticket.getStatus(), 
            ticket.getCreatedAt()
        );
    }

    @Override
    public TicketRes ticketStatus(String id){

        Ticket ticket = ticketRepo.getById(id);

        if(ticket == null){
            throw new NotFoundException("Not Found the Ticket (Invalid Ticket Id )");
        }

        TicketRes res = new TicketRes(ticket.getId(),
         ticket.getCusName(),
          ticket.getIssuse(),
           ticket.getPrority(),
            ticket.getStatus(), 
            ticket.getCreatedAt()
        );

        res.setResolveMsg(ticket.getResolveMsg());
         return res;
    }

    @Override
    public List<TicketRes> viewOpenTickets(){

        if(ticketRepo.getAll().isEmpty()){
            throw new NotFoundException("No more Elements Found...");
        }

        List<TicketRes> openTickets = new ArrayList<>();

        for(Ticket ticket : ticketRepo.getAll()){

            if(ticket.getStatus().equals(Status.OPEN)){
                openTickets.add(
                    new TicketRes(
                        ticket.getId(), 
                        ticket.getCusName(), 
                        ticket.getIssuse(), 
                        ticket.getPrority(), 
                        ticket.getStatus(), 
                    ticket.getCreatedAt())
                );
            }
        }

        return openTickets;
    }

    @Override
    public TicketRes pickTicket(String id , String userName){

        Ticket ticket = ticketRepo.getById(id);

        if(ticket == null){
            throw new NotFoundException("Ticket Not Found (Invalid Tciket Id)");
        }

        if(!ticket.getStatus().equals(Status.OPEN)){
            throw new AlreadyExistsException("The ticket Already Picked...");
        }

        ticket.setTechnicanId(getTechnicianByUserName(userName));
        ticket.setStatus(Status.INPROGRSS);

        ticketRepo.update(ticket);

        return makeResponse(ticket);
    }

    @Override
    public TicketRes updateTicket(String id , String resolveMsg , String userName){

         Ticket ticket = ticketRepo.getById(id);

        if(ticket == null){
            throw new NotFoundException("Ticket Not Found (Invalid Tciket Id)");
        }

        if(getTechnicianByUserName(userName) != ticket.getTechnicianId()){
            throw new InvalidUserException("This ticket not yours...");
        }

         if(ticket.getStatus().equals(Status.INPROGRSS)){

            ticket.setStatus(Status.CLOSED);
            ticket.setResolveMsg(resolveMsg);
            ticket.setCloseAt(LocalDate.now());
            ticketRepo.update(ticket);

        }
        else{
            throw new AlreadyExistsException("The ticket Already Picked...");
        }

        return makeResponse(ticket);
    }

    private TicketRes makeResponse(Ticket ticket){

        return new TicketRes(ticket.getId(),
         ticket.getCusName(),
          ticket.getIssuse(),
           ticket.getPrority(),
            ticket.getStatus(), 
            ticket.getCreatedAt(),
            userRepo.getById(ticket.getTechnicianId()).getUsername(),
            ticket.getResolveMsg()
        );

    }

    private int getTechnicianByUserName(String userName){

        for(User user : userRepo.getAll()){

            if(user.getUsername().equalsIgnoreCase(userName)){
                return user.getId();
            }
        }

        throw new NotFoundException("Technican Not Found...");
    }

  
    
}

package service;

import java.util.ArrayList;
import java.util.List;

import dto.req.UserReq;
import dto.res.TicketRes;
import dto.res.UserRes;
import model.Technician;
import model.Ticket;
import model.User;
import model.enums.Status;
import repo.RepoInterface;
import repo.TicketRepo;
import repo.UserRepo;
import service.exception.NotFoundException;
import service.interfaces.AdminService;

public class AdminServiceImpl implements AdminService {

    private final AuthService authService;
    private final RepoInterface<User> userRepo;
    private final RepoInterface<Ticket>  ticketRepo;

    public AdminServiceImpl() {
        this.authService = new AuthService();
        this.userRepo = UserRepo.getUserRepo();
        this.ticketRepo = TicketRepo.getTicketRepo();
    }

    @Override
    public UserRes addUser(UserReq req) {

        User user = new Technician(0, req.getUsername(), req.getEmail(), req.getPassword());
        return authService.addUser(user);
    }

    @Override
    public List<UserRes> viewAllUsers() {

        List<UserRes> users = new ArrayList<>();

        if (userRepo.getAll().isEmpty()) {
            throw new NotFoundException("No more Elements Found...");
        }

        for (User user : userRepo.getAll()) {
            users.add(new UserRes(user.getUsername(), user.getEmail(), user.getRole()));
        }

        return users;
    }

    @Override
    public List<TicketRes> viewAllTickets() {

        List<TicketRes> tickets = new ArrayList<>();

        if (ticketRepo.getAll().isEmpty()) {
            throw new NotFoundException("No more Elements Found...");
        }

        for (Ticket ticket : ticketRepo.getAll()) {

            User user = userRepo.getById(ticket.getTechnicianId());

            TicketRes res =  new TicketRes(
                            ticket.getId(),
                            ticket.getCusName(),
                            ticket.getIssuse(),
                            ticket.getPrority(),
                            ticket.getStatus(),
                            ticket.getCreatedAt(),
                            user == null ? "Not Assigned" : user.getUsername(),
                            ticket.getResolveMsg()
                        );

                        res.setCloseAt(ticket.getCloseAt());

            tickets.add(res);
        }

        return tickets;
    }

    @Override
    public List<TicketRes> viewByStatus(Status status) {


        List<TicketRes> tickets = new ArrayList<>();

        for(TicketRes res : viewAllTickets()){
            if(res.getStatus().equals(status)){
                tickets.add(res);
            }
        }

        return tickets;
    }

    @Override
    public List<TicketRes> viewByTechnicains(String userName) {
         List<TicketRes> tickets = new ArrayList<>();

        for(TicketRes res : viewAllTickets()){
            if(res.getTechnician().equals(userName)){
                tickets.add(res);
            }
        }

        return tickets;
    }

}

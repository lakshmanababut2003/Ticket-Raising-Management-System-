package repo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Ticket;

public class TicketRepo implements RepoInterface<Ticket> {

    private static TicketRepo instance;

    private TicketRepo(){}

    public static TicketRepo getTicketRepo(){

        if(instance == null){
            instance = new TicketRepo();
    }
        
        return instance;
    }

    private final Map<String , Ticket> tickets = new HashMap<>();

    @Override
    public Ticket add(Ticket t){
        return tickets.put(t.getId(), t);
    }

    @Override
    public Ticket update(Ticket t){
        return add(t);
    }

    @Override
    public Ticket getById(String id){
        return tickets.get(id);
    }

    @Override
    public List<Ticket> getAll(){

        return new ArrayList<>(tickets.values());
    }


    
}

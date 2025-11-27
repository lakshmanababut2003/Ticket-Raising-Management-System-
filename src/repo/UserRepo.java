package repo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.User;
import model.enums.Role;

public class UserRepo implements RepoInterface<User> {

    private static UserRepo instance;
    private Map<Integer , User> users = new HashMap<>();

    private UserRepo(){
        User user = new User(1, "adminUser", "admin@gmail.com", "N*Q@Z)V<A*@&#@", Role.ADMIN);
        users.put(user.getId(), user);
    }

    public static UserRepo getUserRepo(){

        if(instance == null){
            instance = new UserRepo();
        }

        return instance;
    }

    @Override
    public User add(User user){

       return users.put(user.getId(), user);
    }

    @Override
    public User update(User user){

        return add(user);
    }

    @Override
    public User getById(int id){

        return users.get(id);
    }

    @Override
    public List<User> getAll(){

        return new ArrayList<>(users.values());
    }
    
}

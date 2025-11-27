package service;

import dto.req.LoginReq;
import dto.res.UserRes;
import model.User;
import repo.RepoInterface;
import repo.UserRepo;
import service.exception.AlreadyExistsException;
import service.exception.InvalidUserException;

public class AuthService {

    private final RepoInterface<User> userRepo;
    private static int idCounter = 2;


    public AuthService(){
        this.userRepo = UserRepo.getUserRepo();
    }

    public UserRes checkValidUser(LoginReq req){

        for(User user : userRepo.getAll()){
            
            if(user.getEmail().equals(req.getEmail()) && user.getPassword().equals(req.getPassword())){

                return makeResponse(user);
            }
        }

        throw new InvalidUserException("InValid User Crendentials...");

    }

    public UserRes addUser(User user){

        if(isAlreadyExists(user)){
            throw new AlreadyExistsException("The Username or Email Already Exists...");
        }
        user.setId(idCounter++);

        userRepo.add(user);

        return makeResponse(user);

    }

    private boolean isAlreadyExists(User req){

        for(User user : userRepo.getAll()){
            if(user.getEmail().equalsIgnoreCase(req.getEmail()) || user.getUsername().equalsIgnoreCase(req.getUsername())){
                return true;
            }
        }

        return false;
    }

    private UserRes makeResponse(User user){
        return new UserRes(user.getUsername(), user.getEmail(), user.getRole() , "User Added Successfully...");

    }
    
}

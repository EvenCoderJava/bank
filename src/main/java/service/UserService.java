package service;

import aspects.IDGenerator;
import model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class UserService {

    private Map<Integer,User> users = new HashMap<>();
    private Set<String> unique_logins = new HashSet<>();
    private final IDGenerator idGenerator = new IDGenerator();



    @Value("${account.moneyAmount:500}")
    private int defaultMoneyAmount;





    public int createUser(String login){
        int id = idGenerator.getCounter();
        User user = new User(id,login);
        users.put(id,user);
        unique_logins.add(user.getLogin());
        idGenerator.increment();
        return id;
    }


    public boolean validLogin(String login){
        if(unique_logins.contains(login)){
            return false;
        }
        return true;
    }


    public void show_all_users(){
        for (User user: users.values()){
            System.out.println(user.toString());
        }
    }













    public Set<String> getUnique_logins() {
        return unique_logins;
    }

    public void setUnique_logins(Set<String> unique_logins) {
        this.unique_logins = unique_logins;
    }

    public Map<Integer, User> getUsers() {
        return users;
    }

    public void setUsers(Map<Integer, User> users) {
        this.users = users;
    }


}

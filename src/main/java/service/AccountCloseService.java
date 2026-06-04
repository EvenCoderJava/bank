package service;

import model.Account;
import model.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class AccountCloseService {

    private final UserService userService;
    private final AccountService accountService;

    public AccountCloseService(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public void close_account(int accountID){
        Account account = accountService.close(accountID);
        User owner = userService.getUsers().get(account.getUser_id());
        if(owner!=null){
            owner.getAccountList().removeIf(acc -> acc.getId() == accountID);

        }
    }
}

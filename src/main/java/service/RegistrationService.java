package service;

import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final UserService userService;
    private final AccountService accountService;

    public RegistrationService(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    public void createUser(String login){
        int user_id = userService.createUser(login);
        accountService.createAccount(user_id);
    }


}

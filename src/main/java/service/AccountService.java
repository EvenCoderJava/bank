package service;

import aspects.IDGenerator;
import model.Account;
import model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountService {

   private final IDGenerator idGenerator = new IDGenerator();



   @Value("${account.moneyAmount:500}")
   private int defaultMoneyAmount;

   @Value("${account.transfer-commission}")
   private  float account_transfer_commission;

   Map<Integer,Account> accountsMap = new HashMap<>();
   private final UserService userService;

    public AccountService(UserService userService) {
        this.userService = userService;
    }

    public Map<Integer, Account> getAccountsMap() {
        return accountsMap;
    }

    public void createAccount(int user_id){
        int id = idGenerator.getCounter();
        Account account = new Account(id,user_id,defaultMoneyAmount);
        try {
            Map<Integer, User> users = userService.getUsers();
            if(!users.containsKey(user_id)){
                System.out.println("пользователя с ID " +user_id+" не существует!");
                return;
            }
            User user = users.get(user_id);
            List<Account> accounts = user.getAccountList();
            accounts.add(account);
            user.setAccountList(accounts);
            accountsMap.put(id,account);
            idGenerator.increment();

        }catch (Exception e){
            System.out.println("пользователя с ID " +user_id+" не существует!");
        }



    }

    public void accountDeposit(int id,int amount){
        try {
            Account account = accountsMap.get(id);
            account.setMoneyAmount(account.getMoneyAmount() + amount);
        }catch (Exception e){
            System.out.println("Счета с таким ID нет! Проверьте , правильно ли вы указали ID");
        }
    }

    public int accountWithdraw(int id,int amount){
        try {
            Account account = accountsMap.get(id);
            if(account.getMoneyAmount()<amount){
                System.out.println("Недостаточно средств!");
                return -1;
            }
            account.setMoneyAmount(account.getMoneyAmount()-amount);
        }catch (NullPointerException e){
            System.out.println("Счета с таким id не существует! Заново введите команду и повторите попытку.");
        }
        return 1;


    }

    public void accountTransfer(int senderID,int recipientID,int amountToTransfer){
        try {
            Account sender = accountsMap.get(senderID);
            Account recipient = accountsMap.get(recipientID);

            if(sender.getUser_id()==recipient.getUser_id()){
                System.out.println("Account отправителя до : "+sender.getMoneyAmount());
                System.out.println("Account получателя до : "+recipient.getMoneyAmount());
                int isDone = accountWithdraw(senderID,amountToTransfer);
                if(isDone==-1){
                    return;
                }
                accountDeposit(recipientID,amountToTransfer);
                System.out.println("Account отправителя после : "+sender.getMoneyAmount());
                System.out.println("Account получателя после : "+recipient.getMoneyAmount());
            }else {
                System.out.println("Account отправителя до : "+sender.getMoneyAmount());
                System.out.println("Account получателя до : "+recipient.getMoneyAmount());
                int isDone = accountWithdraw(senderID,amountToTransfer);
                if(isDone==-1){
                    return;
                }
                accountDeposit(recipientID, (int) (amountToTransfer*(1-account_transfer_commission)));
                System.out.println("Account отправителя после : "+sender.getMoneyAmount());
                System.out.println("Account получателя после : "+recipient.getMoneyAmount());
            }



        }catch (NullPointerException e){
            System.out.println("Неверно введены ID отправителя или получателя!");
            System.out.println("Повторите попытку.");
        }

    }

    public Account close(int accountID){

            Account account = accountsMap.get(accountID);

        if (account == null) {
            System.out.println("Счета с таким ID не существует!");
            return null;
        }
            List<Integer> list = new ArrayList<>();
            for (Account acc:accountsMap.values()){
                if(account.getUser_id()==acc.getUser_id()){
                    if(acc.getId()==accountID){
                        continue;
                    }
                    list.add(acc.getId());

                }
            }

            if(list.isEmpty()){
                System.out.println("У вас всего один счет, поэтому вы не можете закрыть его!");
                return null;
            }
            Account account2 = accountsMap.get(list.get(0));
            accountDeposit(account2.getId(),account.getMoneyAmount());
            accountsMap.remove(accountID);
            System.out.println("Ваш счет был успешно закрыт. Все оставшиеся средства были переведены на счет с ID = " + account2.getId());
            return account;



    }





}

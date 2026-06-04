package console;

import model.Account;

import org.springframework.stereotype.Component;
import service.AccountCloseService;
import service.AccountService;
import service.RegistrationService;
import service.UserService;

import java.util.Map;
import java.util.Scanner;


@Component
public class ConsoleListener {
    private final UserService userService;
    private final AccountService accountService;
    private final AccountCloseService accountCloseService;

    private final Scanner scanner = new Scanner(System.in);

    private final RegistrationService registrationService;

    public ConsoleListener(UserService userService, AccountService accountService, AccountCloseService accountCloseService, RegistrationService registrationService) {
        this.userService = userService;
        this.accountService = accountService;
        this.accountCloseService = accountCloseService;

        this.registrationService = registrationService;
    }

    public void start(){
        System.out.println("Добро пожаловать! Приветствуем вас в нашем банковском сервисе.");
        System.out.println("Список команд:\nUSER_CREATE - создать нового пользователя" +
                "\nEXIT - завершить работу приложения\nSHOW_ALL_USERS - вывести информацию о всех пользователях" +
                "\nACCOUNT_CREATE - создать новый счет для пользователя"+"\nACCOUNT_DEPOSIT - пополнение счета" +
                "\nACCOUNT_WITHDRAW - списание средств со счета"+"\nACCOUNT_TRANSFER - перевод средств между двумя счетами");

        boolean isRunning = true;

        while (isRunning){
            String command = scanner.nextLine();
            switch (command.toUpperCase()){
                case "EXIT":
                    isRunning = false;
                    break;
                case "USER_CREATE":
                    System.out.println("Придумайте свое пользовательское имя:");
                    String login = scanner.nextLine();
                    boolean isValid = userService.validLogin(login);
                    while (!isValid){
                        System.out.println("Этот login уже используется другим пользователем!");
                        login = scanner.nextLine();
                        isValid = userService.validLogin(login);
                    }
                    registrationService.createUser(login);

                    System.out.println("Пользователь был создан");
                    break;
                case "SHOW_ALL_USERS":
                    userService.show_all_users();
                    break;
                case "ACCOUNT_CREATE":
                    System.out.println("Введите ID пользователя, для которого хотите создать счет");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    accountService.createAccount(id);
                    break;
                case "ACCOUNT_DEPOSIT":
                    System.out.println("Введите ID счета для пополнения: ");
                    int account_id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите сумму для пополнения: ");
                    int moneyAmount = scanner.nextInt();
                    scanner.nextLine();
                    accountService.accountDeposit(account_id,moneyAmount);
                    break;
                case "ACCOUNT_WITHDRAW":
                    System.out.println("Введите ID счета , с которого хотите списать деньги: ");
                    account_id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите сумму для снятия со счета: ");
                    moneyAmount = scanner.nextInt();
                    scanner.nextLine();
                    accountService.accountWithdraw(account_id,moneyAmount);
                    break;
                case "ACCOUNT_TRANSFER":
                    System.out.println("Перевод между вашими счетами без комиссии. За перевод на счет другого пользователя берется комиссия 2%");
                    System.out.println("ID счета, с которого хотите сделать перевод: ");
                    int sender_id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("ID счета, на который хотите перечислить средства: ");
                    int recipient_id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Сумма, которую хотите перевести:");
                    int sum = scanner.nextInt();
                    scanner.nextLine();
                    accountService.accountTransfer(sender_id,recipient_id,sum);
                    break;
                case "DEFAULT":
                    registrationService.createUser("Захар");
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    accountService.createAccount(1);

                    break;
                case "ACCOUNT_CLOSE":
                    System.out.println("Введите ID счета, который хотите закрыть : ");
                    int acc_id = scanner.nextInt();
                    scanner.nextLine();
                    accountCloseService.close_account(acc_id);
                    break;
                default:
                    System.out.println("Неизвестная команда!");
                    break;









            }



        }
    }
}

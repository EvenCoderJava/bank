package aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @AfterReturning("execution(* service.AccountService.createAccount(..))")
    public void log(JoinPoint joinPoint){
        String method = joinPoint.getSignature().getName();
        System.out.println(" [LOG] Аккаунт успешно создан после выполнения метода " +method);
    }



}

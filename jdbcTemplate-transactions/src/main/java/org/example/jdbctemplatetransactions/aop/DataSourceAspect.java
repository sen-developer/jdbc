package org.example.jdbctemplatetransactions.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.lang.reflect.Proxy;
import java.sql.Connection;

@Component
@Aspect
public class DataSourceAspect {

    @Around("target(javax.sql.DataSource)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Data source Trace: " + pjp.getSignature());

        Object returnObject = pjp.proceed();
        if(returnObject instanceof Connection){
            return  createConnectionProxy((Connection) returnObject);
        }

        return returnObject;
    }

    private Connection createConnectionProxy(Connection connection){
        return (Connection) Proxy.newProxyInstance(
                DataSourceAspect.class.getClassLoader(),
                new Class[]{Connection.class},
                new ConnectionInvocationHandler(connection)
        );
    }
}

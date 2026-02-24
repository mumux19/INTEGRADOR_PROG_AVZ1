package com.Integrador.Order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import output.OrderOutPut;
import output.UserOutPut;
import usecase.ChangeOrderStatusUseCase;
import usecase.CrearOrderUseCase;

@Configuration
public class OrderConfig {

  @Bean
  public ChangeOrderStatusUseCase changeOrderStatusUseCase(OrderOutPut orderOutPut){
      return new ChangeOrderStatusUseCase(orderOutPut);
  }

  @Bean
    public CrearOrderUseCase CrearOrderUseCase(OrderOutPut orderOutPut, UserOutPut userOutPut){

        return new CrearOrderUseCase(orderOutPut,userOutPut);
    }

}

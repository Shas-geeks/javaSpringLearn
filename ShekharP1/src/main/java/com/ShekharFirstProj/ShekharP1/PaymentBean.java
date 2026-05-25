package com.ShekharFirstProj.ShekharP1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
@Component
public class PaymentBean {
    // Newer way to make obj and handle it
    // -> Use annotaion -> @component => Create Sprint object for us

   public void GetPaymentDetail()
    {
        System.out.println("Payment Succesfull After Learning Bean Concept ");
    }

    // @postconstruct Annotaion => Seeting up file , Intialization Befor bean Cretaion
    @PostConstruct
    public void BeanBeforeExc()
    {
        System.out.println("Before Bean Creationj => Used for intialization ");
    }
    // Before Bean destroy it use to clear logs , Close the Db Connections Etc
    @PreDestroy
    public void BeanBeforeDestroyed()
    {
        System.out.println("Before Bean Destroyed =>Closing conn and clears Logs ");
    }
}

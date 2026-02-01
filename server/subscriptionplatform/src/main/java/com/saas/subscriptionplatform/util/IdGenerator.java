package com.saas.subscriptionplatform.util;

import java.util.UUID;

public class IdGenerator {
    private IdGenerator(){}

    public static String generateApiKey(){
        return "tenant_"+ UUID.randomUUID().toString().replace("-","");
    }
}

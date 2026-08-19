package btvn.it213_ss6_ex3.config;

import btvn.it213_ss6_ex3.service.BankTransferToolService;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BankTransferToolConfig {

    @Bean(name = "bankTransferTool")
    public MethodToolCallbackProvider bankTransferToolProvider(BankTransferToolService service) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(service)
                .build();
    }
}

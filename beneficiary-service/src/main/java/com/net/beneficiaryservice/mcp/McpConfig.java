package com.net.beneficiaryservice.mcp;



import com.net.beneficiaryservice.query.BeneficiaryTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
    @Bean
    ToolCallbackProvider beneficiaryToolProvider(BeneficiaryTools tools) {
        return MethodToolCallbackProvider.builder().toolObjects(tools).build();
    }
}
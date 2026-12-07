package com.net.transferservice.mcp;



import com.net.transferservice.query.TransferTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
    @Bean
    ToolCallbackProvider transferToolProvider(TransferTools tools) {
        return MethodToolCallbackProvider.builder().toolObjects(tools).build();
    }
}

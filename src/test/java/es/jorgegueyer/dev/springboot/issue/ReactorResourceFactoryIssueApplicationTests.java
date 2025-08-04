package es.jorgegueyer.dev.springboot.issue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ReactorResourceFactory;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.resources.ConnectionProvider;
import reactor.netty.resources.LoopResources;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = {ReactorResourceFactoryIssueApplication.class, ReactorResourceFactoryIssueApplicationTests.ReactorResourceFactoryConfig.class})
class ReactorResourceFactoryIssueApplicationTests {

    @Autowired
    WebClient.Builder webClientBuilder;

    @Test
    void contextLoads() {
        assertNotNull(webClientBuilder);
    }

    @Configuration(proxyBeanMethods = false)
    static class ReactorResourceFactoryConfig {

        @Bean
        ReactorResourceFactory reactorResourceFactory() {
            return new ReactorResourceFactory() {
                @Override
                public LoopResources getLoopResources() {
                    System.out.println("Getting the LoopResources");
                    return super.getLoopResources();
                }
                @Override
                public ConnectionProvider getConnectionProvider() {
                    System.out.println("Getting the ConnectionProvider");
                    return super.getConnectionProvider();
                }
            };
        }

    }

}

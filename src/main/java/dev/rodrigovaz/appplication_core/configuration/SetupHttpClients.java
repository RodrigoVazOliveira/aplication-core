package dev.rodrigovaz.appplication_core.configuration;

import dev.rodrigovaz.appplication_core.ViaCep;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class SetupHttpClients {

    @Bean
    ViaCep createViaCep(@Value("${url.viacep}") String url) {
        RestClient restClient = RestClient.create(url);
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder()
                .exchangeAdapter(RestClientAdapter.create(restClient))
                .build();

        return proxyFactory.createClient(ViaCep.class);
    }
}

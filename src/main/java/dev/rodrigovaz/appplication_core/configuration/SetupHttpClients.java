package dev.rodrigovaz.appplication_core.configuration;

import dev.rodrigovaz.appplication_core.ViaCep;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;


/**
 * Class responsável por configurar os restclients
 * @author Rodrigo Vaz
 * @version  1.0
 */
@Configuration
public class SetupHttpClients {

    /**
     * Configurar o bean do redclient do cep
     * @param url url completa
     * @return ViaCep retorna objeto criado para usar na aplicação
     */
    @Bean
    ViaCep createViaCep(
            @Value("${url.viacep}") String url
    ) {
        RestClient restClient = RestClient.create(url);
        HttpServiceProxyFactory proxyFactory = HttpServiceProxyFactory.builder()
                .exchangeAdapter(RestClientAdapter.create(restClient))
                .build();

        return proxyFactory.createClient(ViaCep.class);
    }
}
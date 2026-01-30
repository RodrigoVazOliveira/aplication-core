package dev.rodrigovaz.appplication_core;

import dev.rodrigovaz.appplication_core.domain.ViaCepResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;

/**
 * Configuracao do client para via cep
 */
public interface ViaCep {

    /**
     * Chamada para obter os dados do cep de uma endereco
     * @param numberCep numero do cep a ser buscado
     * @return ViaCepResponse objeto com os dados do cep
     */
    @GetExchange("ws/{numberCep}/json/")
    ViaCepResponse obterDadosPorCep(
            @PathVariable final String numberCep
    );
}
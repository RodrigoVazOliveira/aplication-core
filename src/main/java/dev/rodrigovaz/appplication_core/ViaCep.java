package dev.rodrigovaz.appplication_core;

import dev.rodrigovaz.appplication_core.domain.ViaCepResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;

public interface ViaCep {

    @GetExchange("ws/{numberCep}/json/")
    ViaCepResponse obterDadosPorCep(
            @PathVariable final String numberCep
    );
}

package dev.rodrigovaz.appplication_core.controller;

import dev.rodrigovaz.appplication_core.ViaCep;
import dev.rodrigovaz.appplication_core.domain.ViaCepResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.mediatype.hal.HalModelBuilder;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Controller para chamada do cep
 * @author Rodrigo Vaz
 * @version 1.0
 */
@RestController
@RequestMapping("/cep")
public class CepRestController {
    private static final Logger log = LoggerFactory.getLogger(CepRestController.class);
    private final ViaCep viaCep;

    public CepRestController(ViaCep viaCep) {
        this.viaCep = viaCep;
    }

    @GetMapping("/{cep}")
    @ResponseStatus(HttpStatus.OK)
    RepresentationModel getDataCep(@PathVariable("cep") String numberCep) {
        ViaCepResponse viaCepResponse = viaCep.obterDadosPorCep(numberCep);
        MDC.put("viaCepResponse", viaCepResponse.toString());
        log.info("Get CEP data with successfully");

        Link link = WebMvcLinkBuilder
                .linkTo(WebMvcLinkBuilder.methodOn(CepRestController.class)
                        .getDataCep(numberCep))
                .withSelfRel();

        RepresentationModel model = HalModelBuilder
                .halModelOf(viaCepResponse)
                .link(link)
                .build();


        return model;
    }
}

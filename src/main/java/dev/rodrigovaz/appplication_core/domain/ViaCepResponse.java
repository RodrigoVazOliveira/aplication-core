package dev.rodrigovaz.appplication_core.domain;

/**
 * Dados de resposta da API ViaCep
 * @param cep numero do cep
 * @param logradouro nome da rua
 * @param complemento complemnento
 * @param unidade
 * @param bairro bairro do endereço
 * @param localidade
 * @param uf estado
 * @param estado estado
 * @param regiao
 * @param ibge
 * @param gia
 * @param ddd
 * @param siafi
 */
public record ViaCepResponse(
        String cep,
        String logradouro,
        String complemento,
        String unidade,
        String bairro,
        String localidade,
        String uf,
        String estado,
        String regiao,
        String ibge,
        String gia,
        String ddd,
        String siafi
) {
}

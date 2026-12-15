package me.caio.radarmacro.integration.bcb;

import me.caio.radarmacro.domain.model.Indicador;
import me.caio.radarmacro.domain.model.Observacao;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@Component
public class BcbSgsClient {

    private static final DateTimeFormatter BCB_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final BcbProperties properties;
    private final RestClient restClient;

    public BcbSgsClient(BcbProperties properties) {
        this.properties = properties;
        this.restClient = RestClient.builder()
                .baseUrl(properties.baseUrl())
                .build();
    }

    public List<Observacao> buscar(Indicador indicador, LocalDate inicio, LocalDate fim) {
        String caminho = "/bcdata.sgs." + indicador.getCodigoSgs() + "/dados"
                + "?formato=json"
                + "&dataInicial=" + inicio.format(BCB_DATE)
                + "&dataFinal=" + fim.format(BCB_DATE);

        try {
            PontoSgs[] pontos = restClient.get()
                    .uri(caminho)
                    .retrieve()
                    .body(PontoSgs[].class);

            if (pontos == null) {
                return List.of();
            }
            return Arrays.stream(pontos)
                    .filter(p -> p.valor() != null && !p.valor().isBlank())
                    .map(p -> converter(indicador, p))
                    .toList();
        } catch (RestClientException e) {
            throw new BcbIndisponivelException(
                    "Falha ao consultar a série SGS " + indicador.getCodigoSgs() + " no BCB", e);
        }
    }

    private Observacao converter(Indicador indicador, PontoSgs ponto) {
        Observacao obs = new Observacao();
        obs.setIndicador(indicador);
        obs.setData(LocalDate.parse(ponto.data(), BCB_DATE));
        obs.setValor(new BigDecimal(ponto.valor()));
        return obs;
    }

    /** Formato retornado pela API SGS: {"data":"dd/MM/yyyy","valor":"14.90"} */
    public record PontoSgs(String data, String valor) {}
}
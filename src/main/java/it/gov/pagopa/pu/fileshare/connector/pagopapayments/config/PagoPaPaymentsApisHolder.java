package it.gov.pagopa.pu.fileshare.connector.pagopapayments.config;

import it.gov.pagopa.pu.fileshare.config.rest.HttpClientErrorJsonBodyHandler;
import it.gov.pagopa.pu.fileshare.connector.pagopapayments.mapper.PagoPaPaymentsErrorDTOMapper;
import it.gov.pagopa.pu.pagopapayments.client.generated.PrintPaymentNoticeApi;
import it.gov.pagopa.pu.pagopapayments.dto.generated.PagoPaPaymentsErrorDTO;
import it.gov.pagopa.pu.pagopapayments.generated.ApiClient;
import jakarta.annotation.PreDestroy;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.json.JsonMapper;

@Lazy
@Service
public class PagoPaPaymentsApisHolder {
    private final PrintPaymentNoticeApi printPaymentNoticeApi;
    private final ThreadLocal<String> bearerTokenHolder = new ThreadLocal<>();

    public PagoPaPaymentsApisHolder(
            PagoPaPaymentsApiClientConfig clientConfig,
            RestClient.Builder restClientBuilder,
            JsonMapper jsonMapper
    ) {
        RestClient restClient = clientConfig.buildRestClient(restClientBuilder,
          new HttpClientErrorJsonBodyHandler<>(jsonMapper, "PAGOPA-PAYMENTS", PagoPaPaymentsErrorDTO.class, PagoPaPaymentsErrorDTOMapper::map));
        ApiClient apiClient = new ApiClient(restClient);
        apiClient.setBasePath(clientConfig.getBaseUrl());
        apiClient.setBearerToken(bearerTokenHolder::get);

        this.printPaymentNoticeApi = new PrintPaymentNoticeApi(apiClient);
    }

    @PreDestroy
    public void unload(){
        bearerTokenHolder.remove();
    }

    /** It will return a {@link PrintPaymentNoticeApi} instrumented with the provided accessToken. Use null if auth is not required */
    public PrintPaymentNoticeApi getPrintPaymentNoticeApi(String accessToken) {
        return getApi(accessToken, printPaymentNoticeApi);
    }

    private <T> T getApi(String accessToken, T api) {
        bearerTokenHolder.set(accessToken);
        return api;
    }
}

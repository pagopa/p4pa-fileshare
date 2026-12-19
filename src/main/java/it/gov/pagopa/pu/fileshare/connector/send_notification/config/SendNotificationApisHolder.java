package it.gov.pagopa.pu.fileshare.connector.send_notification.config;

import it.gov.pagopa.pu.fileshare.config.rest.HttpClientErrorJsonBodyHandler;
import it.gov.pagopa.pu.fileshare.connector.send_notification.mapper.SendNotificationErrorDTOMapper;
import it.gov.pagopa.pu.sendnotification.generated.ApiClient;
import it.gov.pagopa.pu.sendnotification.client.generated.NotificationApi;
import it.gov.pagopa.pu.sendnotification.dto.generated.SendNotificationErrorDTO;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.json.JsonMapper;

@Service
public class SendNotificationApisHolder {

    private final NotificationApi notificationApi;

    private final ThreadLocal<String> bearerTokenHolder = new ThreadLocal<>();

    public SendNotificationApisHolder(
        SendNotificationApiClientConfig clientConfig,
        RestClient.Builder restClientBuilder,
        JsonMapper jsonMapper
    ) {
        RestClient restClient = clientConfig.buildRestClient(restClientBuilder,
          new HttpClientErrorJsonBodyHandler<>(jsonMapper, "SEND-NOTIFICATION", SendNotificationErrorDTO.class, SendNotificationErrorDTOMapper::map));
        ApiClient apiClient = new ApiClient(restClient);
        apiClient.setBasePath(clientConfig.getBaseUrl());
        apiClient.setBearerToken(bearerTokenHolder::get);

        this.notificationApi = new NotificationApi(apiClient);
    }

    @PreDestroy
    public void unload(){
        bearerTokenHolder.remove();
    }

    /** It will return a {@link NotificationApi} instrumented with the provided accessToken. Use null if auth is not required */
    public NotificationApi getNotificationApi(String accessToken){
        return getApi(accessToken, notificationApi);
    }

    private <T> T getApi(String accessToken, T api) {
        bearerTokenHolder.set(accessToken);
        return api;
    }
}

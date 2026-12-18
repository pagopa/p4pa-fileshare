package it.gov.pagopa.pu.fileshare.connector.pagopapayments.config;

import it.gov.pagopa.pu.fileshare.config.json.JsonConfig;
import it.gov.pagopa.pu.fileshare.connector.BaseApiHolderTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PagoPaPaymentsApisHolderTest extends BaseApiHolderTest {
  @Mock
  private RestTemplateBuilder restTemplateBuilderMock;

  private PagoPaPaymentsApisHolder apisHolder;
  private PagoPaPaymentsApiClientConfig apiClientConfig;

  @BeforeEach
  void setUp() {
    apiClientConfig = PagoPaPaymentsApiClientConfig.builder()
      .baseUrl("http://example.com")
      .maxAttempts(3)
      .printBodyWhenError(true)
      .build();
    apisHolder = new PagoPaPaymentsApisHolder(apiClientConfig, restClientBuilder, new JsonConfig().objectMapperJackson3());

    verifyApplicationNameConfiguration(apisHolder.getPrintPaymentNoticeApi(null));
  }

  @AfterEach
  void tearDown() {
    Mockito.verifyNoMoreInteractions(
      restTemplateBuilderMock,
      restTemplateMock
    );
  }

  @Test
  void testRetryConfiguration() {
    assertRetry(apiClientConfig,
      accessToken ->
        apisHolder.getPrintPaymentNoticeApi(accessToken)
          .getSignedUrl(1L, "folderId"),
      new ParameterizedTypeReference<>() {
      });
  }

  @Test
  void testClientErrorHandling() {
    assertClientErrorTranscodedWithoutRetry(accessToken ->
        apisHolder.getPrintPaymentNoticeApi(accessToken)
          .getSignedUrl(1L, "folderId"),
      new ParameterizedTypeReference<>() {
      }
    );
  }

  @Test
  void whenGetSignedUrlApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
    assertAuthenticationShouldBeSetInThreadSafeMode(
      accessToken ->
        apisHolder.getPrintPaymentNoticeApi(accessToken)
          .getSignedUrl(1L, "folderId"),
      apisHolder::unload);
  }
}

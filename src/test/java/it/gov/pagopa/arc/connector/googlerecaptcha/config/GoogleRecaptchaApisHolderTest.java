package it.gov.pagopa.arc.connector.googlerecaptcha.config;

import it.gov.pagopa.arc.config.rest.HttpClientErrorJsonBodyHandler;
import it.gov.pagopa.arc.connector.external.googlerecaptcha.config.GoogleRecaptchaApiClientConfig;
import it.gov.pagopa.arc.connector.external.googlerecaptcha.config.GoogleRecaptchaApisHolder;
import it.gov.pagopa.google.recaptcha.generated.ApiClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GoogleRecaptchaApisHolderTest {
    @Mock
    private RestClient.Builder restClientBuilderMock;

    private GoogleRecaptchaApisHolder googleRecaptchaApisHolder;
    private GoogleRecaptchaApiClientConfig clientConfigSpy;

    @BeforeEach
    void setUp() {
        clientConfigSpy = Mockito.spy(GoogleRecaptchaApiClientConfig.builder()
                .baseUrl("http://example.com")
                .build());

        when(restClientBuilderMock.defaultStatusHandler(Mockito.eq(HttpClientErrorJsonBodyHandler.HANDLED_STATUS), Mockito.any())).thenReturn(restClientBuilderMock);
        when(restClientBuilderMock.requestInterceptors(Mockito.any())).thenReturn(restClientBuilderMock);

        googleRecaptchaApisHolder = new GoogleRecaptchaApisHolder(clientConfigSpy, restClientBuilderMock);
    }

    @AfterEach
    void verifyNoMoreInteractions() {
        Mockito.verifyNoMoreInteractions(restClientBuilderMock);
    }

    @Test
    void whenGetPaymentsApiThenVerifyClientConfiguration() {
        ApiClient apiClient = googleRecaptchaApisHolder.getGoogleRecaptchaApi().getApiClient();

        Assertions.assertSame(clientConfigSpy.getBaseUrl(), apiClient.getBasePath());
        verify(restClientBuilderMock).build();

        verify(clientConfigSpy).buildRestClient(Mockito.eq(restClientBuilderMock), Mockito.any());
    }

}
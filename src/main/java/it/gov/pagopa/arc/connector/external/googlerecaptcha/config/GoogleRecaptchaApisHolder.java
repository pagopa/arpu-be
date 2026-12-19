package it.gov.pagopa.arc.connector.external.googlerecaptcha.config;

import it.gov.pagopa.arc.config.rest.HttpClientErrorJsonBodyHandler;
import it.gov.pagopa.google.recaptcha.client.generated.GoogleRecaptchaApi;
import it.gov.pagopa.google.recaptcha.generated.ApiClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GoogleRecaptchaApisHolder {

    private final GoogleRecaptchaApi googleRecaptchaApi;

    public GoogleRecaptchaApisHolder(GoogleRecaptchaApiClientConfig clientConfig, RestClient.Builder restClientBuilder) {
        RestClient restClient = clientConfig.buildRestClient(restClientBuilder, HttpClientErrorJsonBodyHandler.statusOnly("GOOGLE-RECAPTCHA"));
        ApiClient apiClient = new ApiClient(restClient);
        apiClient.setBasePath(clientConfig.getBaseUrl());

        this.googleRecaptchaApi = new GoogleRecaptchaApi(apiClient);
    }

    /** It will return a {@link GoogleRecaptchaApi} */
    public GoogleRecaptchaApi getGoogleRecaptchaApi(){
        return getApi(googleRecaptchaApi);
    }

    private <T> T getApi(T api) {
        return api;
    }
}

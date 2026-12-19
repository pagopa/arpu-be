package it.gov.pagopa.arc.connector.citizen.config;

import it.gov.pagopa.arc.config.json.JsonConfig;
import it.gov.pagopa.arc.connector.BaseApiHolderTest;
import it.gov.pagopa.pu.citizen.dto.generated.InstallmentStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class CitizenApisHolderTest extends BaseApiHolderTest {

    private CitizenApisHolder apisHolder;
    private CitizenApiClientConfig apiClientConfig;

    @BeforeEach
    void setUp() {
        apiClientConfig = CitizenApiClientConfig.builder()
                .baseUrl("http://example.com")
                .maxAttempts(3)
                .printBodyWhenError(true)
                .build();
        apisHolder = new CitizenApisHolder(apiClientConfig, restClientBuilder, new JsonConfig().objectMapperJackson3());

        verifyApplicationNameConfiguration(apisHolder.getOrganizationApi(null));
    }

    @Test
    void testRetryConfiguration() {
        assertRetry(apiClientConfig,
                accessToken -> apisHolder.getOrganizationApi(accessToken)
                        .getOrganizationsWithSpontaneous(1L)
        );
    }

    @Test
    void testClientErrorHandling() {
        assertClientErrorTranscodedWithoutRetry(
                accessToken -> apisHolder.getOrganizationApi(accessToken)
                        .getOrganizationsWithSpontaneous(1L)
        );
    }

    @Test
    void whenGetOrganizationApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getOrganizationApi(accessToken)
                        .getOrganizationsWithSpontaneous(1L),
                apisHolder::unload);
    }

    @Test
    void whenGetDebtPositionTypeOrgApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getDebtPositionTypeOrgApi(accessToken)
                        .getDebtPositionTypeOrgsWithSpontaneous(1L, 1L),
                apisHolder::unload);
    }

    @Test
    void whenGetDebtPositionApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getDebtPositionApi(accessToken)
                        .getUnpaidPaymentNoticeZip(1L, "fiscalCode", 1L),
                apisHolder::unload);
    }

    @Test
    void whenGetReceiptApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getReceiptApi(accessToken)
                        .getPagedDebtorReceipts(1L, "fiscalCode", "orgName",
                                "noticeNumberOrIuv", OffsetDateTime.now(),
                                OffsetDateTime.now(), 0, 1, new ArrayList<>()),
                apisHolder::unload);
    }

    @Test
    void whenGetBrokerApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getBrokerApi(accessToken)
                        .getBrokerInfo(1L, "externalId"),
                apisHolder::unload);
    }

    @Test
    void whenGetInstallmentApiThenAuthenticationShouldBeSetInThreadSafeMode() throws InterruptedException {
        assertAuthenticationShouldBeSetInThreadSafeMode(
                accessToken -> apisHolder.getInstallmentApi(accessToken)
                        .getInstallmentsByIuvOrNav(1L, "iuvOrNav", "debtorFiscalCode", "orgFiscalCode", List.of(InstallmentStatus.PAID)),
                apisHolder::unload);
    }
}
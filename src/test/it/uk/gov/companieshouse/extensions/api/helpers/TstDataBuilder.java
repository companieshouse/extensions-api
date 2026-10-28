package uk.gov.companieshouse.extensions.api.helpers;

public class TstDataBuilder {

    public static final String DEFAULT_ACCOUNTING_PERIOD_START_ON = "2025-05-11";
    public static final String DEFAULT_ACCOUNTING_PERIOD_END_ON = "2026-05-08";

    public static String getExtensionCreateRequest() {
        return getExtensionCreateRequest(DEFAULT_ACCOUNTING_PERIOD_START_ON, DEFAULT_ACCOUNTING_PERIOD_END_ON);
    }

    public static String getExtensionCreateRequest(String periodStart, String periodEnd) {
        return String.format("""
        {
          "accounting_period_start_on": "%s",
          "accounting_period_end_on": "%s"
        }
        """, periodStart, periodEnd);
    }
}

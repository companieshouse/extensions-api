package uk.gov.companieshouse.extensions.api.helpers;

public class TstDataBuilder {

    public static String getExtensionCreateRequest() {
        return getExtensionCreateRequest("2025-05-11", "2026-05-08");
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

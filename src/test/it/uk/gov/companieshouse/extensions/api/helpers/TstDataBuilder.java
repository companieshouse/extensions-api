package uk.gov.companieshouse.extensions.api.helpers;

import org.bson.Document;

public class TstDataBuilder {

    public static final String DEFAULT_REASON = "illness";
    public static final String DEFAULT_CREATED_ON = "2026-05-05";
    public static final String DEFAULT_ACCOUNTING_PERIOD_START_ON = "2025-05-11";
    public static final String DEFAULT_ACCOUNTING_PERIOD_END_ON = "2026-05-08";

    private static void appendFieldHelper(StringBuilder json, String key, String value) {
        if (value != null) {
            json.append(String.format(" \"%s\": \"%s\",\n", key, value));
        }
    }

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

    public static String getExtensionCreateReason() {
        return getExtensionAnyReason(DEFAULT_REASON, null, null, null, null, null, null);
    }

    public static String getExtensionCreateReason(String reason) {
        return getExtensionAnyReason(reason, null, null, null, null, null, null);
    }

    public static String getExtensionAnyReason(
        String reason,
        String startOn,
        String endOn,
        String affectedPerson,
        String continuedIllness,
        String reasonInformation,
        String reasonStatus
    ) {
        StringBuilder jsonSB = new StringBuilder("{\n");

        appendFieldHelper(jsonSB, "reason", reason);
        appendFieldHelper(jsonSB, "start_on", startOn);
        appendFieldHelper(jsonSB, "end_on", endOn);
        appendFieldHelper(jsonSB, "affected_person", affectedPerson);
        appendFieldHelper(jsonSB, "continued_illness", continuedIllness);
        appendFieldHelper(jsonSB, "reason_information", reasonInformation);
        appendFieldHelper(jsonSB, "reason_status", reasonStatus);

        // Remove trailing comma if present
        int lastComma = jsonSB.lastIndexOf(",");
        if (lastComma != -1) {
            jsonSB.deleteCharAt(lastComma);
        }

        jsonSB.append("\n}");
        return jsonSB.toString();
    }

    public static Document getMongoEmptyRequest(String mongoId, String companyNumber) {
        return getMongoEmptyRequest(mongoId, companyNumber, DEFAULT_ACCOUNTING_PERIOD_START_ON, DEFAULT_ACCOUNTING_PERIOD_END_ON);
    }

    public static Document getMongoEmptyRequest(String mongoId, String companyNumber, String periodStart, String periodEnd) {
        return Document.parse(String.format("""
        {
            "_id": {"$oid": "%s"},
            reasons: [],
            "companyNumber": "%s",
            isAutoAccepted: false,
            createdOn: {"$date": "%sT00:00:00Z"},
            createdBy: {},
            "accountingPeriodStartOn": {"$date": "%sT00:00:00Z"},
            "accountingPeriodEndOn": {"$date": "%sT00:00:00Z"},
            "links": {
                "linksMap": {
                    "self": "/company/%s/extensions/requests/%s"
                }
            },
            "status": "OPEN"
        }
        """, mongoId, companyNumber, DEFAULT_CREATED_ON, periodStart, periodEnd, companyNumber, mongoId));
    }
}

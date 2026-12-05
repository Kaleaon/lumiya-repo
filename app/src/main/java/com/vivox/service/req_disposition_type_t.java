package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class req_disposition_type_t {
    public static final req_disposition_type_t req_disposition_no_reply_required = new req_disposition_type_t("req_disposition_no_reply_required");
    public static final req_disposition_type_t req_disposition_reply_required = new req_disposition_type_t("req_disposition_reply_required");
    private static int swigNext = 0;
    private static req_disposition_type_t[] swigValues = {req_disposition_reply_required, req_disposition_no_reply_required};
    private final String swigName;
    private final int swigValue;

    private req_disposition_type_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private req_disposition_type_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private req_disposition_type_t(String str, req_disposition_type_t com_vivox_service_req_disposition_type_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_req_disposition_type_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static req_disposition_type_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + req_disposition_type_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}

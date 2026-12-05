package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_password_hash_algorithm_t {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_password_hash_algorithm_t password_hash_algorithm_cleartext = new vx_password_hash_algorithm_t("password_hash_algorithm_cleartext");
    public static final vx_password_hash_algorithm_t password_hash_algorithm_sha1_username_hash = new vx_password_hash_algorithm_t("password_hash_algorithm_sha1_username_hash");
    private static vx_password_hash_algorithm_t[] swigValues = {password_hash_algorithm_cleartext, password_hash_algorithm_sha1_username_hash};

    private vx_password_hash_algorithm_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_password_hash_algorithm_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_password_hash_algorithm_t(String str, vx_password_hash_algorithm_t com_vivox_service_vx_password_hash_algorithm_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_password_hash_algorithm_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_password_hash_algorithm_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_password_hash_algorithm_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}

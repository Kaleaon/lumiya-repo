package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_rule_type {
    public static final vx_rule_type rule_allow = new vx_rule_type("rule_allow");
    public static final vx_rule_type rule_block = new vx_rule_type("rule_block");
    public static final vx_rule_type rule_hide = new vx_rule_type("rule_hide");
    public static final vx_rule_type rule_none = new vx_rule_type("rule_none", VxClientProxyJNI.rule_none_get());
    private static int swigNext = 0;
    private static vx_rule_type[] swigValues = {rule_none, rule_allow, rule_block, rule_hide};
    private final String swigName;
    private final int swigValue;

    private vx_rule_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_rule_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_rule_type(String str, vx_rule_type com_vivox_service_vx_rule_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_rule_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_rule_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_rule_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}

package com.mihoyo.sdk.featureflag.debug;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoConditionMatchResult {

    @D60.m
    private final java.lang.String actual;

    @D60.l
    private final java.lang.String expected;

    @D60.l
    private final java.lang.String field;
    private final boolean matched;

    @D60.l
    private final java.lang.String op;

    public HoYoConditionMatchResult(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m java.lang.String str4, boolean z) {
        kotlin.jvm.internal.K.p(str, "field");
        kotlin.jvm.internal.K.p(str2, "op");
        kotlin.jvm.internal.K.p(str3, "expected");
        this.field = str;
        this.op = str2;
        this.expected = str3;
        this.actual = str4;
        this.matched = z;
    }

    public static /* synthetic */ com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult copy$default(com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult hoYoConditionMatchResult, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = hoYoConditionMatchResult.field;
        }
        if ((i & 2) != 0) {
            str2 = hoYoConditionMatchResult.op;
        }
        java.lang.String str5 = str2;
        if ((i & 4) != 0) {
            str3 = hoYoConditionMatchResult.expected;
        }
        java.lang.String str6 = str3;
        if ((i & 8) != 0) {
            str4 = hoYoConditionMatchResult.actual;
        }
        java.lang.String str7 = str4;
        if ((i & 16) != 0) {
            z = hoYoConditionMatchResult.matched;
        }
        return hoYoConditionMatchResult.copy(str, str5, str6, str7, z);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.field;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.op;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.expected;
    }

    @D60.m
    public final java.lang.String component4() {
        return this.actual;
    }

    public final boolean component5() {
        return this.matched;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m java.lang.String str4, boolean z) {
        kotlin.jvm.internal.K.p(str, "field");
        kotlin.jvm.internal.K.p(str2, "op");
        kotlin.jvm.internal.K.p(str3, "expected");
        return new com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult(str, str2, str3, str4, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult hoYoConditionMatchResult = (com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult) obj;
        return kotlin.jvm.internal.K.g(this.field, hoYoConditionMatchResult.field) && kotlin.jvm.internal.K.g(this.op, hoYoConditionMatchResult.op) && kotlin.jvm.internal.K.g(this.expected, hoYoConditionMatchResult.expected) && kotlin.jvm.internal.K.g(this.actual, hoYoConditionMatchResult.actual) && this.matched == hoYoConditionMatchResult.matched;
    }

    @D60.m
    public final java.lang.String getActual() {
        return this.actual;
    }

    @D60.l
    public final java.lang.String getExpected() {
        return this.expected;
    }

    @D60.l
    public final java.lang.String getField() {
        return this.field;
    }

    public final boolean getMatched() {
        return this.matched;
    }

    @D60.l
    public final java.lang.String getOp() {
        return this.op;
    }

    public int hashCode() {
        int iHashCode = ((((this.field.hashCode() * 31) + this.op.hashCode()) * 31) + this.expected.hashCode()) * 31;
        java.lang.String str = this.actual;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + java.lang.Boolean.hashCode(this.matched);
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoConditionMatchResult(field=" + this.field + ", op=" + this.op + ", expected=" + this.expected + ", actual=" + this.actual + ", matched=" + this.matched + ')';
    }
}

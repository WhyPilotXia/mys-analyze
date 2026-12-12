package com.mihoyo.sdk.featureflag;

@kotlin.jvm.internal.r0({"SMAP\nHoYoFlagValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFlagValue.kt\ncom/mihoyo/sdk/featureflag/HoYoFlagValue\n+ 2 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,49:1\n222#2:50\n*S KotlinDebug\n*F\n+ 1 HoYoFlagValue.kt\ncom/mihoyo/sdk/featureflag/HoYoFlagValue\n*L\n31#1:50\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagValue {

    @D60.l
    private final java.lang.String rawValue;

    @D60.l
    private final com.mihoyo.sdk.featureflag.HoYoFlagSource source;

    @D60.l
    private final com.mihoyo.sdk.featureflag.model.HoYoValueType valueType;

    public HoYoFlagValue(@D60.l java.lang.String str, @D60.l com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, @D60.l com.mihoyo.sdk.featureflag.HoYoFlagSource hoYoFlagSource) {
        kotlin.jvm.internal.K.p(str, "rawValue");
        kotlin.jvm.internal.K.p(hoYoValueType, "valueType");
        kotlin.jvm.internal.K.p(hoYoFlagSource, "source");
        this.rawValue = str;
        this.valueType = hoYoValueType;
        this.source = hoYoFlagSource;
    }

    public final boolean asBoolean() {
        java.lang.String lowerCase = this.rawValue.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "toLowerCase(...)");
        return kotlin.jvm.internal.K.g(lowerCase, "true");
    }

    public final double asDouble() {
        java.lang.Double dZ0 = JA.I.Z0(this.rawValue);
        if (dZ0 != null) {
            return dZ0.doubleValue();
        }
        return 0.0d;
    }

    public final int asInt() {
        java.lang.Integer numP1 = JA.J.p1(this.rawValue);
        if (numP1 != null) {
            return numP1.intValue();
        }
        return 0;
    }

    @D60.m
    public final x10.I asJson() {
        try {
            x10.c.a aVar = x10.c.d;
            java.lang.String str = this.rawValue;
            aVar.a();
            return (x10.I) aVar.c(x10.I.Companion.serializer(), str);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @D60.l
    public final java.lang.String asString() {
        return this.rawValue;
    }

    @D60.l
    public final java.lang.String getRawValue() {
        return this.rawValue;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoFlagSource getSource() {
        return this.source;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoValueType getValueType() {
        return this.valueType;
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagValue(raw=" + this.rawValue + ", type=" + this.valueType + ", source=" + this.source + ')';
    }
}

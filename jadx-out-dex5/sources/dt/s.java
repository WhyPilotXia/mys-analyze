package Dt;

@kotlin.jvm.internal.r0({"SMAP\nHoYoOverrideStoreFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoOverrideStoreFactory.android.kt\ncom/mihoyo/sdk/featureflag/debug/SharedPreferencesOverrideStore\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,41:1\n506#2,7:42\n*S KotlinDebug\n*F\n+ 1 HoYoOverrideStoreFactory.android.kt\ncom/mihoyo/sdk/featureflag/debug/SharedPreferencesOverrideStore\n*L\n25#1:42,7\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class s implements Dt.o {

    @D60.l
    public final kotlin.Lazy a;

    public s(@D60.l final android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Dt.r
            public final java.lang.Object invoke() {
                return Dt.s.d(context);
            }
        });
    }

    public static final android.content.SharedPreferences d(android.content.Context context) {
        return context.getSharedPreferences(Dt.p.a, 0);
    }

    @Override // Dt.o
    public void a(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        c().edit().putString(str, str2).apply();
    }

    public final android.content.SharedPreferences c() {
        java.lang.Object value = this.a.getValue();
        kotlin.jvm.internal.K.o(value, "getValue(...)");
        return (android.content.SharedPreferences) value;
    }

    @Override // Dt.o
    public void clearAll() {
        c().edit().clear().apply();
    }

    @Override // Dt.o
    @D60.m
    public java.lang.String get(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        return c().getString(str, null);
    }

    @Override // Dt.o
    @D60.l
    public java.util.Map<java.lang.String, java.lang.String> getAll() {
        java.util.Map<java.lang.String, ?> all = c().getAll();
        kotlin.jvm.internal.K.o(all, "getAll(...)");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<java.lang.String, ?> entry : all.entrySet()) {
            if (entry.getValue() instanceof java.lang.String) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // Dt.o
    public void remove(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "key");
        c().edit().remove(str).apply();
    }
}

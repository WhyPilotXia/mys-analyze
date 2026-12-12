package Ct;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.m
    public static volatile android.content.Context a = null;

    @D60.m
    public static volatile android.content.Context b = null;

    @D60.l
    public static final java.lang.String c = "hoyo_featureflag_rules";

    @D60.l
    public static final java.lang.String d = "rules_json";

    @D60.l
    public static final Ct.a c() {
        android.content.Context context = b;
        return context != null ? new Ct.e(context) : Ct.c.a;
    }

    @D60.m
    public static final android.content.Context d() {
        return a;
    }
}

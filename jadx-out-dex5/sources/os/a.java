package Os;

@kotlin.jvm.internal.r0({"SMAP\nMetricsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsUtils.kt\ncom/mihoyo/metrics/utils/MetricsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Os.a a = new Os.a();

    @D60.l
    public final java.lang.String a(long j) {
        if (j <= 0) {
            return "0-100kb";
        }
        int i = ((int) ((j / 1024.0d) / 100)) * 100;
        int i2 = i + 100;
        if (i == 0) {
            return "0-" + i2 + "kb";
        }
        return i + Y30.f.h + i2 + "kb";
    }

    @D60.l
    public final java.lang.String b(long j) {
        if (j <= 0) {
            return "0-1mb";
        }
        int i = (int) ((j / 1048576.0d) / 1);
        int i2 = i + 1;
        if (i == 0) {
            return "0-" + i2 + "mb";
        }
        return i + Y30.f.h + i2 + "mb";
    }

    @D60.l
    public final java.lang.String c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        java.lang.String str2 = null;
        try {
            java.lang.String strP5 = JA.P.P5(JA.P.T5(str, '?', (java.lang.String) null, 2, (java.lang.Object) null), '.', (java.lang.String) null, 2, (java.lang.Object) null);
            if (strP5.length() > 0) {
                if (strP5.length() <= 5) {
                    str2 = strP5;
                }
            }
            return str2 == null ? "" : str2;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    @D60.m
    public final java.lang.Double d(long j, long j2) {
        if (j2 < j) {
            return null;
        }
        long j3 = j2 - j;
        if (j3 > 30000) {
            return null;
        }
        return java.lang.Double.valueOf(j3);
    }

    public final double e(long j, long j2) {
        java.lang.Double d = d(j, j2);
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }
}

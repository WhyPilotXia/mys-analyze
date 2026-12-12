package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z {
    public static final long a = 1000;
    public static final long b = 60000;
    public static final long c = 3600000;
    public static final long d = 86400000;
    public static final long e = 604800000;
    public static final long f = 2592000000L;
    public static final long g = 31536000000L;

    public static java.lang.String a(java.util.Date date) {
        long jF = v60.g0.i().f() - date.getTime();
        if (jF < 0) {
            return P50.a.d().y5;
        }
        if (jF < c(60000L)) {
            return java.text.MessageFormat.format(P50.a.d().Ia, java.lang.Long.valueOf(b(jF, 1000L)));
        }
        if (jF < c(c)) {
            return java.text.MessageFormat.format(P50.a.d().k7, java.lang.Long.valueOf(b(jF, 60000L)));
        }
        if (jF < c(86400000L)) {
            return java.text.MessageFormat.format(P50.a.d().W4, java.lang.Long.valueOf(b(jF, c)));
        }
        if (jF < 1209600000) {
            return java.text.MessageFormat.format(P50.a.d().b3, java.lang.Long.valueOf(b(jF, 86400000L)));
        }
        if (jF < 6048000000L) {
            return java.text.MessageFormat.format(P50.a.d().Id, java.lang.Long.valueOf(b(jF, e)));
        }
        if (jF < 31536000000L) {
            return java.text.MessageFormat.format(P50.a.d().C7, java.lang.Long.valueOf(b(jF, f)));
        }
        if (jF >= 157680000000L) {
            return java.text.MessageFormat.format(P50.a.d().Vd, java.lang.Long.valueOf(b(jF, 31536000000L)));
        }
        long jB = b(jF, f) / 12;
        java.lang.String str = jB > 1 ? P50.a.d().Td : P50.a.d().Sd;
        long jB2 = b(jF - (31536000000L * jB), f);
        return java.text.MessageFormat.format(jB2 == 0 ? P50.a.d().Ud : P50.a.d().Wd, java.lang.Long.valueOf(jB), str, java.lang.Long.valueOf(jB2), jB2 > 1 ? P50.a.d().B7 : jB2 == 1 ? P50.a.d().A7 : "");
    }

    public static long b(long j, long j2) {
        return (j + (j2 / 2)) / j2;
    }

    public static long c(long j) {
        return j + (j / 2);
    }
}

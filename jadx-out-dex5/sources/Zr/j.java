package Zr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {

    @D60.l
    public static final Zr.j a = new Zr.j();
    public static final int b = 0;

    @D60.l
    public final java.lang.String a(long j) {
        long jM0 = qz.d.M0(j / 1000.0d);
        if (jM0 <= 0) {
            return "00:00";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        long j2 = 3600;
        long j3 = jM0 / j2;
        if (j3 > 0) {
            sb.append(j3);
            sb.append(":");
            jM0 %= j2;
        }
        long j4 = 60;
        long j5 = jM0 / j4;
        if (j5 > 0) {
            if (j5 < 10) {
                sb.append(0);
            }
            sb.append(j5);
            sb.append(":");
            jM0 %= j4;
        } else {
            sb.append("00:");
        }
        if (jM0 < 10) {
            sb.append(0);
        }
        sb.append(jM0);
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }

    @D60.l
    public final java.lang.String b(long j) {
        if (j <= 0 || j >= 86400000) {
            return "00:00";
        }
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 % j3;
        long j5 = (j2 / j3) % j3;
        long j6 = j2 / 3600;
        java.util.Formatter formatter = new java.util.Formatter(new java.lang.StringBuilder(), java.util.Locale.getDefault());
        if (j6 > 0) {
            java.lang.String string = formatter.format("%d:%02d:%02d", java.lang.Long.valueOf(j6), java.lang.Long.valueOf(j5), java.lang.Long.valueOf(j4)).toString();
            kotlin.jvm.internal.K.m(string);
            return string;
        }
        java.lang.String string2 = formatter.format("%02d:%02d", java.lang.Long.valueOf(j5), java.lang.Long.valueOf(j4)).toString();
        kotlin.jvm.internal.K.m(string2);
        return string2;
    }
}

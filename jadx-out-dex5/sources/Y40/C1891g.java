package y40;

@Q30.d
/* renamed from: y40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1891g {
    public static final java.lang.String d = "EEE, dd MMM yyyy HH:mm:ss zzz";
    public static final java.util.TimeZone e = java.util.TimeZone.getTimeZone("GMT");

    @Q30.a("this")
    public final java.text.DateFormat a;

    @Q30.a("this")
    public long b = 0;

    @Q30.a("this")
    public java.lang.String c = null;

    public C1891g() {
        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", java.util.Locale.US);
        this.a = simpleDateFormat;
        simpleDateFormat.setTimeZone(e);
    }

    public synchronized java.lang.String a() {
        try {
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            if (jCurrentTimeMillis - this.b > 1000) {
                this.c = this.a.format(new java.util.Date(jCurrentTimeMillis));
                this.b = jCurrentTimeMillis;
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return this.c;
    }
}

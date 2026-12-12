package i50;

@Lw.m
/* renamed from: i50.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1033l implements java.lang.AutoCloseable {
    public final java.lang.String a;
    public final int b;
    public long c;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    /* renamed from: i50.l$a */
    public @interface a {
        public static final int r1 = 0;
        public static final int s1 = 1;
        public static final int t1 = 2;
    }

    public C1033l(java.lang.String metricName, int timerType) {
        this.a = metricName;
        this.b = timerType;
    }

    public static i50.C1033l a(java.lang.String metricName) {
        i50.C1033l c1033l = new i50.C1033l(metricName, 1);
        c1033l.c = f50.U0.e();
        return c1033l;
    }

    public static i50.C1033l b(java.lang.String metricName) {
        i50.C1033l c1033l = new i50.C1033l(metricName, 2);
        c1033l.c = f50.U0.a();
        return c1033l;
    }

    public static i50.C1033l c(java.lang.String metricName) {
        i50.C1033l c1033l = new i50.C1033l(metricName, 0);
        c1033l.c = f50.U0.e();
        return c1033l;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        java.lang.String str = this.a;
        long j = this.c;
        if (j == 0) {
            return;
        }
        this.c = 0L;
        int i = this.b;
        if (i == 0) {
            i50.C1028g.z(str, f50.U0.e() - j);
        } else if (i == 1) {
            i50.C1028g.b(str, f50.U0.e() - j);
        } else {
            if (i != 2) {
                return;
            }
            i50.C1028g.z(str, f50.U0.a() - j);
        }
    }
}

package i50;

@Lw.m
/* renamed from: i50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1028g {
    public static int a(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    @java.lang.Deprecated
    public static void b(java.lang.String name, long durationMs) {
        n(name, durationMs, 10L, 180000L, 50);
    }

    public static java.util.List<i50.C1023b> c(java.lang.String name) {
        return i50.n.a().b(name);
    }

    @java.lang.Deprecated
    public static int d(java.lang.String name) {
        return i50.n.a().g(name);
    }

    @java.lang.Deprecated
    public static int e(java.lang.String name, int sample) {
        return i50.n.a().j(name, sample);
    }

    public static void f(java.lang.String name, boolean sample) {
        i50.n.a().h(name, sample);
    }

    public static void g(java.lang.String name, int sample) {
        i50.n.a().i(name, sample, 1, E20.c.A1, 50);
    }

    public static void h(java.lang.String name, int sample) {
        i50.n.a().i(name, sample, 1, 1000, 50);
    }

    public static void i(java.lang.String name, int sample) {
        i50.n.a().i(name, sample, 1, 100, 50);
    }

    public static void j(java.lang.String name, int sample) {
        i50.n.a().i(name, sample, 1, 1000000, 50);
    }

    public static void k(java.lang.String name, int sample, int min, int max, int numBuckets) {
        i50.n.a().i(name, sample, min, max, numBuckets);
    }

    public static void l(java.lang.String name, long durationMicros, long min, long max, int numBuckets) {
        i50.n.a().i(name, a(durationMicros), a(min), a(max), numBuckets);
    }

    public static void m(java.lang.String name, long durationMs, long min, long max, int numBuckets) {
        n(name, durationMs, min, max, numBuckets);
    }

    public static void n(java.lang.String name, long duration, long min, long max, int numBuckets) {
        i50.n.a().i(name, a(duration), a(min), a(max), numBuckets);
    }

    public static void o(java.lang.String name, int sample, int max) {
        p(name, sample, max);
    }

    public static void p(java.lang.String name, int sample, int max) {
        i50.n.a().e(name, sample, 1, max, max + 1);
    }

    public static void q(java.lang.String name, int sample, int min, int max, int numBuckets) {
        i50.n.a().e(name, sample, min, max, numBuckets);
    }

    public static void r(java.lang.String name, long durationMs) {
        n(name, durationMs, 1L, v60.Z.c, 50);
    }

    public static void s(java.lang.String name, long durationMs) {
        n(name, durationMs, 1L, v60.Z.c, 100);
    }

    public static void t(java.lang.String name, long durationMs) {
        n(name, durationMs, 1L, 180000L, 50);
    }

    public static void u(java.lang.String name, int sizeInKB) {
        i50.n.a().i(name, sizeInKB, 1000, 500000, 50);
    }

    public static void v(java.lang.String name, int sizeInMB) {
        i50.n.a().i(name, sizeInMB, 1, Nr.a.g, 100);
    }

    public static void w(java.lang.String name, long durationMicros) {
        l(name, durationMicros, 1L, f50.U0.h, 50);
    }

    public static void x(java.lang.String name, int sample) {
        p(name, sample, 101);
    }

    public static void y(java.lang.String name, int sample) {
        i50.n.a().f(name, sample);
    }

    public static void z(java.lang.String name, long durationMs) {
        n(name, durationMs, 1L, 10000L, 50);
    }
}

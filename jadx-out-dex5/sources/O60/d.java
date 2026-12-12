package o60;

@javax.management.MXBean
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface d {
    static o60.d b() {
        return U50.R0.m().o();
    }

    @java.lang.Deprecated
    static long e() {
        return U50.R0.m().o().g();
    }

    @java.lang.Deprecated
    static int j() {
        return (int) U50.R0.m().o().m();
    }

    default long a() {
        return l() + f();
    }

    long c();

    java.util.Map<java.lang.String, java.lang.Long> d();

    long f();

    long g();

    long k();

    long l();

    long m();

    default double n() {
        long jC = c();
        long jW = w() + jC;
        if (jW == 0) {
            return 0.0d;
        }
        return jC / jW;
    }

    default double p() {
        long jW = w() + c();
        if (jW == 0) {
            return 0.0d;
        }
        return s() / jW;
    }

    default double q() {
        long jK = k();
        long jA = a();
        if (jA == 0) {
            return 0.0d;
        }
        return jK / jA;
    }

    default double r() {
        long jA = a();
        if (jA == 0) {
            return 1.0d;
        }
        return l() / jA;
    }

    long s();

    default long t() {
        return w() + c();
    }

    void v();

    long w();

    default double x() {
        long jA = a();
        if (jA == 0) {
            return 0.0d;
        }
        return f() / jA;
    }
}

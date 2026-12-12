package org.chromium.net.impl;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {

    public interface a<T, E extends java.lang.Exception> {
        T run() throws java.lang.Exception;
    }

    public static <T, E extends java.lang.Exception> T a(org.chromium.net.impl.i.a<T, E> work, java.lang.Class<E> nonCronetException) throws java.lang.Exception {
        try {
            return work.run();
        } catch (java.lang.Exception e) {
            if (c(e)) {
                throw e(e);
            }
            if (b(e)) {
                throw d(e);
            }
            if (nonCronetException.isInstance(e)) {
                throw e;
            }
            throw e;
        }
    }

    public static boolean b(java.lang.Exception e) {
        return v50.C1697g1.a(e);
    }

    public static boolean c(java.lang.Exception e) {
        return v50.C1685c1.a(e);
    }

    public static org.chromium.net.AbstractC1306t d(java.lang.Exception e) {
        if (!b(e)) {
            throw new java.lang.IllegalArgumentException("Not an Android Cronet exception", e);
        }
        if (v50.C1733w0.a(e)) {
            return new v50.B0(v50.C1688d1.a(e));
        }
        if (K3.N.a(e)) {
            return new v50.C1735x0(K3.O.a(e));
        }
        if (v50.C1691e1.a(e)) {
            return new v50.C1704j(v50.C1694f1.a(e));
        }
        if (v50.C1697g1.a(e)) {
            return new v50.C1727t0(v50.C1700h1.a(e));
        }
        throw new java.lang.UnsupportedOperationException("Checked exception translation discrepancy", e);
    }

    public static java.lang.RuntimeException e(java.lang.Exception e) {
        if (!c(e)) {
            throw new java.lang.IllegalArgumentException("Not an Android Cronet exception", e);
        }
        if (!v50.C1685c1.a(e)) {
            throw new java.lang.UnsupportedOperationException("Unchecked exception translation discrepancy", e);
        }
        org.chromium.net.K k = new org.chromium.net.K();
        k.initCause(e);
        return k;
    }
}

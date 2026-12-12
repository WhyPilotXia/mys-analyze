package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class g<T extends Z20.o> extends b30.C0521c {
    public static final java.util.logging.Logger c = java.util.logging.Logger.getLogger(Z20.g.class.getName());

    public static java.util.List<Z20.g<?>> B() {
        return java.util.Arrays.asList(new f30.C0850c(), new g30.C0958a(), new h30.i(), new i30.C1012b(), new j30.C1040a(), new k30.C1075c(), new q30.C1441b(), new org.apache.commons.imaging.formats.png.k(), new u30.i(), new v30.C1650e(), new y30.C1879b(), new z30.j(), new H30.a(), new I30.a(), new J30.a());
    }

    public final java.util.List<java.awt.image.BufferedImage> A(byte[] bArr) throws Z20.h, java.io.IOException {
        return y(new c30.C0543b(bArr));
    }

    public abstract java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, T t) throws Z20.h, java.io.IOException;

    public final Z20.f F0(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return H0(abstractC0542a, null);
    }

    public abstract Z20.f H0(c30.AbstractC0542a abstractC0542a, T t) throws Z20.h, java.io.IOException;

    public final Z20.f I0(java.io.File file, T t) throws Z20.h, java.io.IOException {
        if (o(file)) {
            return H0(new c30.C0544c(file), t);
        }
        return null;
    }

    public final Z20.f J0(byte[] bArr, T t) throws Z20.h, java.io.IOException {
        return H0(new c30.C0543b(bArr), t);
    }

    public abstract java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, T t) throws Z20.h, java.io.IOException;

    public final java.awt.Dimension L0(java.io.File file) throws Z20.h, java.io.IOException {
        return M0(file, null);
    }

    public final java.awt.Dimension M0(java.io.File file, T t) throws Z20.h, java.io.IOException {
        if (o(file)) {
            return K0(new c30.C0544c(file), t);
        }
        return null;
    }

    public final java.awt.Dimension N0(byte[] bArr) throws Z20.h, java.io.IOException {
        return O0(bArr, null);
    }

    public final java.awt.Dimension O0(byte[] bArr, T t) throws Z20.h, java.io.IOException {
        return K0(new c30.C0543b(bArr), t);
    }

    public final java.awt.image.BufferedImage P(java.io.File file, T t) throws Z20.h, java.io.IOException {
        if (o(file)) {
            return C(new c30.C0544c(file), t);
        }
        return null;
    }

    public final b30.k P0(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return Q0(abstractC0542a, null);
    }

    public final java.awt.image.BufferedImage Q(byte[] bArr, T t) throws Z20.h, java.io.IOException {
        return C(new c30.C0543b(bArr), t);
    }

    public abstract b30.k Q0(c30.AbstractC0542a abstractC0542a, T t) throws Z20.h, java.io.IOException;

    public b30.f R(T t) {
        b30.f fVarA;
        return (t == null || (fVarA = t.a()) == null) ? new b30.o() : fVarA;
    }

    public final b30.k R0(java.io.File file) throws Z20.h, java.io.IOException {
        return S0(file, null);
    }

    public abstract java.lang.String S();

    public final b30.k S0(java.io.File file, T t) throws Z20.h, java.io.IOException {
        java.util.logging.Logger logger = c;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest(getName() + ".getMetadata: " + file.getName());
        }
        if (o(file)) {
            return Q0(new c30.C0544c(file), t);
        }
        return null;
    }

    public final b30.k T0(byte[] bArr) throws Z20.h, java.io.IOException {
        return U0(bArr, null);
    }

    public final b30.k U0(byte[] bArr, T t) throws Z20.h, java.io.IOException {
        return Q0(new c30.C0543b(bArr), t);
    }

    public abstract T V();

    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, T t) throws Z20.i, java.io.IOException {
        outputStream.close();
        throw new Z20.i("This image format (" + getName() + ") cannot be written.");
    }

    public Z20.b X(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return null;
    }

    public final Z20.b a0(java.io.File file) throws Z20.h, java.io.IOException {
        if (o(file)) {
            return X(new c30.C0544c(file));
        }
        return null;
    }

    public abstract java.lang.String getName();

    public final Z20.b k0(byte[] bArr) throws Z20.h, java.io.IOException {
        return X(new c30.C0543b(bArr));
    }

    public abstract byte[] l0(c30.AbstractC0542a abstractC0542a, T t) throws Z20.h, java.io.IOException;

    public final byte[] m0(java.io.File file) throws Z20.h, java.io.IOException {
        return p0(file, null);
    }

    public boolean o(java.io.File file) {
        return p(file.getName());
    }

    public final boolean p(java.lang.String str) {
        java.lang.String[] strArrW = w();
        if (strArrW == null) {
            return true;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            java.lang.String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase(java.util.Locale.ENGLISH);
            for (java.lang.String str2 : strArrW) {
                if (str2.equals(lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final byte[] p0(java.io.File file, T t) throws Z20.h, java.io.IOException {
        if (!o(file)) {
            return null;
        }
        java.util.logging.Logger logger = c;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest(getName() + ": " + file.getName());
        }
        return l0(new c30.C0544c(file), t);
    }

    public boolean q(Z20.d dVar) {
        for (Z20.d dVar2 : x()) {
            if (dVar2.equals(dVar)) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String r(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        java.io.PrintWriter printWriter = new java.io.PrintWriter(stringWriter);
        v(printWriter, abstractC0542a);
        printWriter.flush();
        return stringWriter.toString();
    }

    public final java.lang.String s(java.io.File file) throws Z20.h, java.io.IOException {
        if (!o(file)) {
            return null;
        }
        java.util.logging.Logger logger = c;
        if (logger.isLoggable(java.util.logging.Level.FINEST)) {
            logger.finest(getName() + ": " + file.getName());
        }
        return r(new c30.C0544c(file));
    }

    public final java.lang.String u(byte[] bArr) throws Z20.h, java.io.IOException {
        return r(new c30.C0543b(bArr));
    }

    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return false;
    }

    public final byte[] v0(byte[] bArr) throws Z20.h, java.io.IOException {
        return w0(bArr, null);
    }

    public abstract java.lang.String[] w();

    public final byte[] w0(byte[] bArr, T t) throws Z20.h, java.io.IOException {
        return l0(new c30.C0543b(bArr), t);
    }

    public abstract Z20.d[] x();

    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.awt.image.BufferedImage bufferedImageC = C(abstractC0542a, null);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(bufferedImageC);
        return arrayList;
    }

    public final java.util.List<java.awt.image.BufferedImage> z(java.io.File file) throws Z20.h, java.io.IOException {
        if (o(file)) {
            return y(new c30.C0544c(file));
        }
        return null;
    }
}

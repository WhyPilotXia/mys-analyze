package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {
    public static volatile /* synthetic */ int[] a;
    public static volatile /* synthetic */ int[] b;
    public static volatile /* synthetic */ int[] c;
    public static volatile /* synthetic */ int[] d;

    public static /* synthetic */ int[] a() {
        int[] iArr = c;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0807x.a.valuesCustom().length];
        try {
            iArr2[e60.C0807x.a.FALSE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0807x.a.INPUT.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0807x.a.TRUE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        c = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = d;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0807x.c.valuesCustom().length];
        try {
            iArr2[e60.C0807x.c.CRLF.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0807x.c.LF.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0807x.c.NATIVE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        d = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] c() {
        int[] iArr = b;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0807x.d.valuesCustom().length];
        try {
            iArr2[e60.C0807x.d.AUTO_CRLF.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0807x.d.AUTO_LF.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0807x.d.DIRECT.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.C0807x.d.TEXT_CRLF.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.C0807x.d.TEXT_LF.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        b = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] d() {
        int[] iArr = a;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[t60.C1601g.a.valuesCustom().length];
        try {
            iArr2[t60.C1601g.a.CHECKIN_OP.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[t60.C1601g.a.CHECKOUT_OP.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        a = iArr2;
        return iArr2;
    }

    public static e60.C0807x.d e(t60.k kVar, D50.b bVar) {
        if (bVar.j("text")) {
            return e60.C0807x.d.DIRECT;
        }
        if (bVar.i("crlf")) {
            return e60.C0807x.d.TEXT_LF;
        }
        if (bVar.j("crlf")) {
            return e60.C0807x.d.DIRECT;
        }
        if ("input".equals(bVar.f("crlf"))) {
            return e60.C0807x.d.TEXT_LF;
        }
        if (e60.C0802s.B.equals(bVar.f("text"))) {
            return e60.C0807x.d.AUTO_LF;
        }
        if (bVar.f(e60.C0802s.E) == null && !bVar.i("text")) {
            int i = a()[kVar.b().ordinal()];
            return i != 1 ? (i == 2 || i == 3) ? e60.C0807x.d.AUTO_LF : e60.C0807x.d.DIRECT : e60.C0807x.d.DIRECT;
        }
        return e60.C0807x.d.TEXT_LF;
    }

    public static e60.C0807x.d f(t60.k kVar, D50.b bVar) {
        if (bVar.j("text")) {
            return e60.C0807x.d.DIRECT;
        }
        if (bVar.i("crlf")) {
            return h(kVar);
        }
        if (!bVar.j("crlf") && !"input".equals(bVar.f("crlf"))) {
            java.lang.String strF = bVar.f(e60.C0802s.E);
            if (strF != null) {
                if ("crlf".equals(strF)) {
                    return e60.C0802s.B.equals(bVar.f("text")) ? e60.C0807x.d.AUTO_CRLF : e60.C0807x.d.TEXT_CRLF;
                }
                if ("lf".equals(strF)) {
                    return e60.C0807x.d.DIRECT;
                }
            }
            if (bVar.i("text")) {
                return h(kVar);
            }
            if (!e60.C0802s.B.equals(bVar.f("text"))) {
                return a()[kVar.b().ordinal()] != 2 ? e60.C0807x.d.DIRECT : e60.C0807x.d.AUTO_CRLF;
            }
            e60.C0807x.d dVarH = h(kVar);
            int i = c()[dVarH.ordinal()];
            return i != 1 ? i != 2 ? dVarH : e60.C0807x.d.AUTO_LF : e60.C0807x.d.AUTO_CRLF;
        }
        return e60.C0807x.d.DIRECT;
    }

    public static e60.C0807x.d g(t60.C1601g.a aVar, t60.k kVar, D50.b bVar) {
        int i = d()[aVar.ordinal()];
        if (i == 1) {
            return f(kVar, bVar);
        }
        if (i == 2) {
            return e(kVar, bVar);
        }
        throw new java.lang.IllegalArgumentException("unknown OperationType " + aVar);
    }

    public static e60.C0807x.d h(t60.k kVar) {
        int i = a()[kVar.b().ordinal()];
        if (i == 2) {
            return e60.C0807x.d.TEXT_CRLF;
        }
        if (i == 3) {
            return e60.C0807x.d.DIRECT;
        }
        int i2 = b()[kVar.d().ordinal()];
        return i2 != 1 ? i2 != 3 ? e60.C0807x.d.DIRECT : v60.g0.i().w() ? e60.C0807x.d.TEXT_CRLF : e60.C0807x.d.TEXT_LF : e60.C0807x.d.TEXT_CRLF;
    }

    public static java.io.InputStream i(java.io.InputStream inputStream, e60.C0807x.d dVar) {
        return j(inputStream, dVar, false);
    }

    public static java.io.InputStream j(java.io.InputStream inputStream, e60.C0807x.d dVar, boolean z) {
        int i = c()[dVar.ordinal()];
        if (i == 1) {
            return new w60.a(inputStream, false);
        }
        if (i == 2) {
            return w60.c.a(inputStream, new w60.c.b[0]);
        }
        if (i == 3) {
            return new w60.a(inputStream, true);
        }
        if (i != 4) {
            return inputStream;
        }
        return new w60.c(inputStream, z ? java.util.EnumSet.of(w60.c.b.DETECT_BINARY, w60.c.b.FOR_CHECKOUT) : java.util.EnumSet.of(w60.c.b.DETECT_BINARY));
    }

    public static java.io.OutputStream k(java.io.OutputStream outputStream, e60.C0807x.d dVar) {
        int i = c()[dVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? outputStream : new w60.d(outputStream, true) : new w60.b(outputStream, true) : new w60.d(outputStream, false) : new w60.b(outputStream, false);
    }
}

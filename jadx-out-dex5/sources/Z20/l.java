package Z20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final int[] a = {71, 73};
    public static final int[] b = {137, 80};
    public static final int[] c = {255, 216};
    public static final int[] d = {66, 77};
    public static final int[] e = {77, 77};
    public static final int[] f = {73, 73};
    public static final int[] g = {80, 55};
    public static final int[] h = {56, 66};
    public static final int[] i = {80, 49};
    public static final int[] j = {80, 52};
    public static final int[] k = {80, 50};
    public static final int[] l = {80, 53};
    public static final int[] m = {80, 51};
    public static final int[] n = {80, 54};
    public static final int[] o = {151, 74};
    public static final int[] p = {66, 50};
    public static final int[] q = {com.mihoyo.platform.utilities.permissions.XPermissionUtils.CODE_CAMERA, 99};
    public static final int[] r = {177, 104};
    public static final int[] s = {35, 63};

    public static Z20.f A(java.io.File file) throws Z20.h, java.io.IOException {
        return z(new c30.C0544c(file));
    }

    public static Z20.f B(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return z(new c30.C0545d(inputStream, str));
    }

    public static Z20.f C(java.lang.String str, byte[] bArr) throws Z20.h, java.io.IOException {
        return z(new c30.C0543b(str, bArr));
    }

    public static Z20.f D(byte[] bArr) throws Z20.h, java.io.IOException {
        return z(new c30.C0543b(bArr));
    }

    public static java.awt.Dimension E(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).K0(abstractC0542a, null);
    }

    public static java.awt.Dimension F(java.io.File file) throws Z20.h, java.io.IOException {
        return E(new c30.C0544c(file));
    }

    public static java.awt.Dimension G(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return E(new c30.C0545d(inputStream, str));
    }

    public static java.awt.Dimension H(byte[] bArr) throws Z20.h, java.io.IOException {
        return E(new c30.C0543b(bArr));
    }

    public static b30.k I(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).Q0(abstractC0542a, null);
    }

    public static b30.k J(java.io.File file) throws Z20.h, java.io.IOException {
        return I(new c30.C0544c(file));
    }

    public static b30.k K(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return I(new c30.C0545d(inputStream, str));
    }

    public static b30.k L(byte[] bArr) throws Z20.h, java.io.IOException {
        return I(new c30.C0543b(bArr));
    }

    public static java.lang.String M(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.lang.Object objF = L30.f.f(abstractC0542a);
        if (objF instanceof b30.p) {
            return ((b30.p) objF).b(abstractC0542a, null);
        }
        return null;
    }

    public static java.lang.String N(java.io.File file) throws Z20.h, java.io.IOException {
        return M(new c30.C0544c(file));
    }

    public static java.lang.String O(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return M(new c30.C0545d(inputStream, str));
    }

    public static java.lang.String P(byte[] bArr) throws Z20.h, java.io.IOException {
        return M(new c30.C0543b(bArr));
    }

    public static Z20.d Q(final c30.AbstractC0542a abstractC0542a) throws java.io.IOException {
        if (abstractC0542a == null) {
            return Z20.e.UNKNOWN;
        }
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            int i2 = inputStreamF.read();
            int i3 = inputStreamF.read();
            if (i2 < 0 || i3 < 0) {
                throw new java.lang.IllegalArgumentException("Couldn't read magic numbers to guess format.");
            }
            int[] iArr = {i2 & 255, i3 & 255};
            if (c(a, iArr)) {
                Z20.e eVar = Z20.e.GIF;
                inputStreamF.close();
                return eVar;
            }
            if (c(b, iArr)) {
                Z20.e eVar2 = Z20.e.PNG;
                inputStreamF.close();
                return eVar2;
            }
            if (c(c, iArr)) {
                Z20.e eVar3 = Z20.e.JPEG;
                inputStreamF.close();
                return eVar3;
            }
            if (c(d, iArr)) {
                Z20.e eVar4 = Z20.e.BMP;
                inputStreamF.close();
                return eVar4;
            }
            if (c(e, iArr)) {
                Z20.e eVar5 = Z20.e.TIFF;
                inputStreamF.close();
                return eVar5;
            }
            if (c(f, iArr)) {
                Z20.e eVar6 = Z20.e.TIFF;
                inputStreamF.close();
                return eVar6;
            }
            if (c(h, iArr)) {
                Z20.e eVar7 = Z20.e.PSD;
                inputStreamF.close();
                return eVar7;
            }
            if (c(g, iArr)) {
                Z20.e eVar8 = Z20.e.PAM;
                inputStreamF.close();
                return eVar8;
            }
            if (c(i, iArr)) {
                Z20.e eVar9 = Z20.e.PBM;
                inputStreamF.close();
                return eVar9;
            }
            if (c(j, iArr)) {
                Z20.e eVar10 = Z20.e.PBM;
                inputStreamF.close();
                return eVar10;
            }
            if (c(k, iArr)) {
                Z20.e eVar11 = Z20.e.PGM;
                inputStreamF.close();
                return eVar11;
            }
            if (c(l, iArr)) {
                Z20.e eVar12 = Z20.e.PGM;
                inputStreamF.close();
                return eVar12;
            }
            if (c(m, iArr)) {
                Z20.e eVar13 = Z20.e.PPM;
                inputStreamF.close();
                return eVar13;
            }
            if (c(n, iArr)) {
                Z20.e eVar14 = Z20.e.PPM;
                inputStreamF.close();
                return eVar14;
            }
            if (c(o, iArr)) {
                int i4 = inputStreamF.read();
                int i5 = inputStreamF.read();
                if (i4 < 0 || i5 < 0) {
                    throw new java.lang.IllegalArgumentException("Couldn't read magic numbers to guess format.");
                }
                if (c(p, new int[]{i4 & 255, i5 & 255})) {
                    Z20.e eVar15 = Z20.e.JBIG2;
                    inputStreamF.close();
                    return eVar15;
                }
            } else {
                if (c(q, iArr)) {
                    Z20.e eVar16 = Z20.e.ICNS;
                    inputStreamF.close();
                    return eVar16;
                }
                if (c(r, iArr)) {
                    Z20.e eVar17 = Z20.e.DCX;
                    inputStreamF.close();
                    return eVar17;
                }
                if (c(s, iArr)) {
                    Z20.e eVar18 = Z20.e.RGBE;
                    inputStreamF.close();
                    return eVar18;
                }
            }
            Z20.d dVar = (Z20.d) java.util.stream.Stream.of((java.lang.Object[]) Z20.e.values()).filter(new java.util.function.Predicate() { // from class: Z20.j
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return Z20.l.W(abstractC0542a, (Z20.e) obj);
                }
            }).findFirst().orElse(Z20.e.UNKNOWN);
            inputStreamF.close();
            return dVar;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static Z20.d R(java.io.File file) throws java.io.IOException {
        return Q(new c30.C0544c(file));
    }

    public static Z20.d S(byte[] bArr) throws java.io.IOException {
        return Q(new c30.C0543b(bArr));
    }

    public static boolean T(java.io.File file) {
        if (file == null || !file.isFile()) {
            return false;
        }
        return U(file.getName());
    }

    public static boolean U(java.lang.String str) {
        if (str == null) {
            return false;
        }
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        java.util.Iterator<Z20.g<?>> it = Z20.g.B().iterator();
        while (it.hasNext()) {
            for (java.lang.String str2 : it.next().w()) {
                if (lowerCase.endsWith(str2.toLowerCase(java.util.Locale.ENGLISH))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean V(c30.AbstractC0542a abstractC0542a, java.lang.String str) {
        java.lang.String strE = abstractC0542a.e();
        if (strE == null || strE.trim().length() == 0) {
            return false;
        }
        return str != null && str.trim().length() > 0 && strE.substring(strE.lastIndexOf(46) + 1).equalsIgnoreCase(str);
    }

    public static /* synthetic */ boolean W(final c30.AbstractC0542a abstractC0542a, Z20.e eVar) {
        return java.util.stream.Stream.of((java.lang.Object[]) eVar.getExtensions()).anyMatch(new java.util.function.Predicate() { // from class: Z20.k
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return Z20.l.V(abstractC0542a, (java.lang.String) obj);
            }
        });
    }

    public static void X(java.awt.image.BufferedImage bufferedImage, java.io.File file, Z20.d dVar) throws Z20.i, java.io.IOException {
        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
        try {
            java.io.BufferedOutputStream bufferedOutputStream = new java.io.BufferedOutputStream(fileOutputStream);
            try {
                Y(bufferedImage, bufferedOutputStream, dVar);
                bufferedOutputStream.close();
                fileOutputStream.close();
            } finally {
            }
        } catch (java.lang.Throwable th) {
            try {
                fileOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void Y(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, Z20.d dVar) throws Z20.i, java.io.IOException {
        java.util.Objects.requireNonNull(bufferedImage, "src must not be null");
        java.util.Objects.requireNonNull(outputStream, "os must not be null");
        java.util.Objects.requireNonNull(dVar, "format must not be null");
        L30.f.e(dVar).V0(bufferedImage, outputStream, null);
    }

    public static byte[] Z(java.awt.image.BufferedImage bufferedImage, Z20.d dVar) throws Z20.i, java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            Y(bufferedImage, byteArrayOutputStream, dVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        if (iArr.length == 2 || iArr2.length == 2) {
            return iArr[0] == iArr2[0] && iArr[1] == iArr2[1];
        }
        throw new java.lang.IllegalArgumentException("Invalid Byte Pair.");
    }

    public static java.lang.String d(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).r(abstractC0542a);
    }

    public static java.lang.String e(java.io.File file) throws Z20.h, java.io.IOException {
        return d(new c30.C0544c(file));
    }

    public static java.lang.String f(byte[] bArr) throws Z20.h, java.io.IOException {
        return d(new c30.C0543b(bArr));
    }

    public static java.util.List<java.awt.image.BufferedImage> g(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).y(abstractC0542a);
    }

    public static java.util.List<java.awt.image.BufferedImage> h(java.io.File file) throws Z20.h, java.io.IOException {
        return g(new c30.C0544c(file));
    }

    public static java.util.List<java.awt.image.BufferedImage> i(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return g(new c30.C0545d(inputStream, str));
    }

    public static java.util.List<java.awt.image.BufferedImage> j(byte[] bArr) throws Z20.h, java.io.IOException {
        return g(new c30.C0543b(bArr));
    }

    public static java.awt.image.BufferedImage k(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).C(abstractC0542a, null);
    }

    public static java.awt.image.BufferedImage l(java.io.File file) throws Z20.h, java.io.IOException {
        return k(new c30.C0544c(file));
    }

    public static java.awt.image.BufferedImage m(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        return n(inputStream, null);
    }

    public static java.awt.image.BufferedImage n(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return k(new c30.C0545d(inputStream, str));
    }

    public static java.awt.image.BufferedImage o(byte[] bArr) throws Z20.h, java.io.IOException {
        return k(new c30.C0543b(bArr));
    }

    public static Z20.b p(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).X(abstractC0542a);
    }

    public static Z20.b q(java.io.File file) throws Z20.h, java.io.IOException {
        return p(new c30.C0544c(file));
    }

    public static Z20.b r(byte[] bArr) throws Z20.h, java.io.IOException {
        return p(new c30.C0543b(bArr));
    }

    public static java.awt.color.ICC_Profile s(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        K30.c cVarR;
        byte[] bArrW = w(abstractC0542a);
        if (bArrW == null || (cVarR = new K30.d().r(bArrW)) == null || cVarR.e()) {
            return null;
        }
        return java.awt.color.ICC_Profile.getInstance(bArrW);
    }

    public static java.awt.color.ICC_Profile t(java.io.File file) throws Z20.h, java.io.IOException {
        return s(new c30.C0544c(file));
    }

    public static java.awt.color.ICC_Profile u(java.io.InputStream inputStream, java.lang.String str) throws Z20.h, java.io.IOException {
        return s(new c30.C0545d(inputStream, str));
    }

    public static java.awt.color.ICC_Profile v(byte[] bArr) throws Z20.h, java.io.IOException {
        return s(new c30.C0543b(bArr));
    }

    public static byte[] w(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).l0(abstractC0542a, null);
    }

    public static byte[] x(java.io.File file) throws Z20.h, java.io.IOException {
        return w(new c30.C0544c(file));
    }

    public static byte[] y(byte[] bArr) throws Z20.h, java.io.IOException {
        return w(new c30.C0543b(bArr));
    }

    public static Z20.f z(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return L30.f.f(abstractC0542a).H0(abstractC0542a, null);
    }
}

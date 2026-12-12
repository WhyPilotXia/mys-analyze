package v30;

/* renamed from: v30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1650e extends Z20.g<v30.C1651f> implements b30.p {
    public static final java.lang.String d;
    public static final java.lang.String[] e;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final int k = 26;
    public static final int l = 2;
    public static final int m = 1039;
    public static final int n = 1060;
    public static final java.lang.String o = "XMP";

    static {
        Z20.e eVar = Z20.e.PSD;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    public C1650e() {
        super.n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, v30.C1651f c1651f) throws Z20.h, java.io.IOException {
        w30.AbstractC1770a c1771b;
        x30.InterfaceC1859b c1860c;
        v30.C1649d c1649dI1 = i1(abstractC0542a);
        v30.C1648c c1648c = c1649dI1.a;
        if (c1648c == null) {
            throw new Z20.h("PSD: Couldn't read Header");
        }
        k1(abstractC0542a, null, -1);
        java.awt.image.BufferedImage bufferedImageB = R(c1651f).b(c1648c.e, c1648c.d, false);
        int i2 = c1649dI1.a.g;
        if (i2 == 0) {
            c1771b = new w30.C1771b();
        } else if (i2 == 1) {
            c1771b = new w30.C1773d();
        } else if (i2 == 2) {
            c1771b = new w30.C1774e(Y0(abstractC0542a, 1));
        } else if (i2 == 3) {
            c1771b = new w30.g();
        } else if (i2 == 4) {
            c1771b = new w30.C1772c();
        } else if (i2 != 8) {
            if (i2 != 9) {
                throw new Z20.h("Unknown Mode: " + c1649dI1.a.g);
            }
            c1771b = new w30.C1775f();
        }
        int i3 = c1649dI1.e;
        if (i3 == 0) {
            c1860c = new x30.C1860c(c1771b);
        } else {
            if (i3 != 1) {
                throw new Z20.h("Unknown Compression: " + c1649dI1.e);
            }
            c1860c = new x30.C1858a(c1771b);
        }
        java.io.InputStream inputStreamD1 = d1(abstractC0542a, 4);
        try {
            c1860c.a(inputStreamD1, bufferedImageB, c1649dI1, this);
            if (inputStreamD1 != null) {
                inputStreamD1.close();
            }
            return bufferedImageB;
        } catch (java.lang.Throwable th) {
            if (inputStreamD1 != null) {
                try {
                    inputStreamD1.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final int X0(int i2) {
        int i3 = 1;
        if (i2 != 0 && i2 != 1) {
            i3 = 3;
            if (i2 != 3) {
                i3 = 4;
                if (i2 != 4 && i2 != 9) {
                    return -1;
                }
            }
        }
        return i3;
    }

    public final byte[] Y0(c30.AbstractC0542a abstractC0542a, int i2) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            if (i2 == 0) {
                byte[] bArrU = b30.C0522d.u("Header", inputStreamF, 26, "Not a Valid PSD File");
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return bArrU;
            }
            b30.C0522d.x(inputStreamF, 26L);
            int iO = b30.C0522d.o("ColorModeDataLength", inputStreamF, "Not a Valid PSD File", j());
            if (i2 == 1) {
                byte[] bArrU2 = b30.C0522d.u("ColorModeData", inputStreamF, iO, "Not a Valid PSD File");
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return bArrU2;
            }
            b30.C0522d.x(inputStreamF, iO);
            int iO2 = b30.C0522d.o("ImageResourcesLength", inputStreamF, "Not a Valid PSD File", j());
            if (i2 == 2) {
                byte[] bArrU3 = b30.C0522d.u("ImageResources", inputStreamF, iO2, "Not a Valid PSD File");
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return bArrU3;
            }
            b30.C0522d.x(inputStreamF, iO2);
            int iO3 = b30.C0522d.o("LayerAndMaskDataLength", inputStreamF, "Not a Valid PSD File", j());
            if (i2 == 3) {
                byte[] bArrU4 = b30.C0522d.u("LayerAndMaskData", inputStreamF, iO3, "Not a Valid PSD File");
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return bArrU4;
            }
            b30.C0522d.x(inputStreamF, iO3);
            b30.C0522d.m(org.eclipse.jgit.transport.C1336h1.k, inputStreamF, "Not a Valid PSD File", j());
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            throw new Z20.h("getInputStream: Unknown Section: " + i2);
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

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public v30.C1651f V() {
        return new v30.C1651f();
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, v30.C1651f c1651f) throws Z20.h, java.io.IOException {
        byte[] bArr;
        java.util.List<v30.C1646a> listK1 = k1(abstractC0542a, new int[]{1039}, 1);
        if (listK1.isEmpty() || (bArr = listK1.get(0).c) == null || bArr.length < 1) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    @Override // b30.p
    public java.lang.String b(c30.AbstractC0542a abstractC0542a, b30.q qVar) throws Z20.h, java.io.IOException {
        if (i1(abstractC0542a).a == null) {
            throw new Z20.h("PSD: Couldn't read Header");
        }
        java.util.List<v30.C1646a> listK1 = k1(abstractC0542a, new int[]{1060}, -1);
        if (listK1.isEmpty()) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(listK1);
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            throw new Z20.h("PSD contains more than one XMP block.");
        }
        byte[] bArr = ((v30.C1646a) arrayList.get(0)).c;
        return new java.lang.String(bArr, 0, bArr.length, java.nio.charset.StandardCharsets.UTF_8);
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, v30.C1651f c1651f) throws Z20.h, java.io.IOException {
        v30.C1649d c1649dI1 = i1(abstractC0542a);
        v30.C1648c c1648c = c1649dI1.a;
        if (c1648c == null) {
            throw new Z20.h("PSD: Couldn't read Header");
        }
        int i2 = c1648c.e;
        int i3 = c1648c.d;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int iX0 = c1648c.f * X0(c1648c.g);
        int i4 = iX0 < 0 ? 0 : iX0;
        Z20.e eVar = Z20.e.PSD;
        float f2 = (float) (i2 / 72.0d);
        float f3 = (float) (i3 / 72.0d);
        boolean z = c1648c.g == 2;
        Z20.f.a aVar = Z20.f.a.UNKNOWN;
        int i5 = c1649dI1.e;
        return new Z20.f("Psd", i4, arrayList, eVar, "Photoshop", i3, "image/x-photoshop", -1, 72, f3, 72, f2, i2, false, false, z, aVar, i5 != 0 ? i5 != 1 ? Z20.f.b.UNKNOWN : Z20.f.b.PSD : Z20.f.b.NONE);
    }

    @Override // Z20.g
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, v30.C1651f c1651f) throws Z20.h, java.io.IOException {
        v30.C1648c c1648cG1 = g1(abstractC0542a);
        return new java.awt.Dimension(c1648cG1.e, c1648cG1.d);
    }

    public final java.io.InputStream d1(c30.AbstractC0542a abstractC0542a, int i2) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        if (i2 == 0) {
            return inputStreamF;
        }
        b30.C0522d.x(inputStreamF, 26L);
        int iO = b30.C0522d.o("ColorModeDataLength", inputStreamF, "Not a Valid PSD File", j());
        if (i2 == 1) {
            return inputStreamF;
        }
        b30.C0522d.x(inputStreamF, iO);
        int iO2 = b30.C0522d.o("ImageResourcesLength", inputStreamF, "Not a Valid PSD File", j());
        if (i2 == 2) {
            return inputStreamF;
        }
        b30.C0522d.x(inputStreamF, iO2);
        int iO3 = b30.C0522d.o("LayerAndMaskDataLength", inputStreamF, "Not a Valid PSD File", j());
        if (i2 == 3) {
            return inputStreamF;
        }
        b30.C0522d.x(inputStreamF, iO3);
        b30.C0522d.m(org.eclipse.jgit.transport.C1336h1.k, inputStreamF, "Not a Valid PSD File", j());
        if (i2 == 4) {
            return inputStreamF;
        }
        if (inputStreamF != null) {
            inputStreamF.close();
        }
        throw new Z20.h("getInputStream: Unknown Section: " + i2);
    }

    @Override // Z20.g
    /* renamed from: e1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, v30.C1651f c1651f) throws Z20.h, java.io.IOException {
        return null;
    }

    public final boolean f1(int i2, int[] iArr) {
        if (iArr == null) {
            return true;
        }
        for (int i3 : iArr) {
            if (i2 == i3) {
                return true;
            }
        }
        return false;
    }

    public final v30.C1648c g1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            v30.C1648c c1648cH1 = h1(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return c1648cH1;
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

    @Override // Z20.g
    public java.lang.String getName() {
        return "PSD-Custom";
    }

    public final v30.C1648c h1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        b30.C0522d.q(inputStream, new byte[]{56, 66, 80, A20.i.c1}, "Not a Valid PSD File");
        return new v30.C1648c(b30.C0522d.m("Version", inputStream, "Not a Valid PSD File", j()), b30.C0522d.u("Reserved", inputStream, 6, "Not a Valid PSD File"), b30.C0522d.m("Channels", inputStream, "Not a Valid PSD File", j()), b30.C0522d.o("Rows", inputStream, "Not a Valid PSD File", j()), b30.C0522d.o("Columns", inputStream, "Not a Valid PSD File", j()), b30.C0522d.m(P30.p.t, inputStream, "Not a Valid PSD File", j()), b30.C0522d.m("Mode", inputStream, "Not a Valid PSD File", j()));
    }

    public final v30.C1649d i1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            v30.C1649d c1649dJ1 = j1(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return c1649dJ1;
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

    public final v30.C1649d j1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        v30.C1648c c1648cH1 = h1(inputStream);
        int iO = b30.C0522d.o("ColorModeDataLength", inputStream, "Not a Valid PSD File", j());
        b30.C0522d.x(inputStream, iO);
        int iO2 = b30.C0522d.o("ImageResourcesLength", inputStream, "Not a Valid PSD File", j());
        b30.C0522d.x(inputStream, iO2);
        int iO3 = b30.C0522d.o("LayerAndMaskDataLength", inputStream, "Not a Valid PSD File", j());
        b30.C0522d.x(inputStream, iO3);
        return new v30.C1649d(c1648cH1, iO, iO2, iO3, b30.C0522d.m(org.eclipse.jgit.transport.C1336h1.k, inputStream, "Not a Valid PSD File", j()));
    }

    public final java.util.List<v30.C1646a> k1(c30.AbstractC0542a abstractC0542a, int[] iArr, int i2) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            java.io.InputStream inputStreamD1 = d1(abstractC0542a, 2);
            try {
                java.util.List<v30.C1646a> listM1 = m1(b30.C0522d.u("ImageResources", inputStreamD1, j1(inputStreamF).c, "Not a Valid PSD File"), iArr, i2);
                if (inputStreamD1 != null) {
                    inputStreamD1.close();
                }
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return listM1;
            } finally {
            }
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

    public final java.util.List<v30.C1646a> l1(java.io.InputStream inputStream, int[] iArr, int i2, int i3) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (i3 > 0) {
            b30.C0522d.q(inputStream, new byte[]{56, 66, 73, 77}, "Not a Valid PSD File");
            int iM = b30.C0522d.m("ID", inputStream, "Not a Valid PSD File", j());
            byte bR = b30.C0522d.r("NameLength", inputStream, "Not a Valid PSD File");
            byte[] bArrU = b30.C0522d.u("NameData", inputStream, bR, "Not a Valid PSD File");
            int i4 = (i3 - 7) - bR;
            if ((bR + 1) % 2 != 0) {
                b30.C0522d.r("NameDiscard", inputStream, "Not a Valid PSD File");
                i4--;
            }
            int iO = b30.C0522d.o("Size", inputStream, "Not a Valid PSD File", j());
            byte[] bArrU2 = b30.C0522d.u("Data", inputStream, iO, "Not a Valid PSD File");
            i3 = (i4 - 4) - iO;
            if (iO % 2 != 0) {
                b30.C0522d.r("DataDiscard", inputStream, "Not a Valid PSD File");
                i3--;
            }
            if (f1(iM, iArr)) {
                arrayList.add(new v30.C1646a(iM, bArrU, bArrU2));
                if (i2 >= 0 && arrayList.size() >= i2) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public final java.util.List<v30.C1646a> m1(byte[] bArr, int[] iArr, int i2) throws Z20.h, java.io.IOException {
        return l1(new java.io.ByteArrayInputStream(bArr), iArr, i2, bArr.length);
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        printWriter.println("gif.dumpImageFile");
        Z20.f fVarF0 = F0(abstractC0542a);
        if (fVarF0 == null) {
            return false;
        }
        fVarF0.s(printWriter, "");
        v30.C1649d c1649dI1 = i1(abstractC0542a);
        c1649dI1.b(printWriter);
        c1649dI1.a.b(printWriter);
        java.util.List<v30.C1646a> listK1 = k1(abstractC0542a, null, -1);
        printWriter.println("blocks.size(): " + listK1.size());
        for (int i2 = 0; i2 < listK1.size(); i2++) {
            v30.C1646a c1646a = listK1.get(i2);
            printWriter.println(b60.C0535b.g + i2 + " (" + java.lang.Integer.toHexString(c1646a.a) + ", '" + new java.lang.String(c1646a.b, java.nio.charset.StandardCharsets.ISO_8859_1) + "' (" + c1646a.b.length + "),  data: " + c1646a.c.length + " type: '" + v30.C1647b.a(c1646a.a) + "' )");
        }
        printWriter.println("");
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return (java.lang.String[]) e.clone();
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.PSD};
    }
}

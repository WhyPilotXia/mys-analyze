package i30;

/* renamed from: i30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1012b extends Z20.g<i30.c> {
    public static final int d = i30.d.typeAsInt("icns");
    public static final java.lang.String e;
    public static final java.lang.String[] f;

    /* renamed from: i30.b$a */
    public static class a {
        public final i30.C1012b.c a;
        public final i30.C1012b.C0134b[] b;

        public a(i30.C1012b.c cVar, i30.C1012b.C0134b[] c0134bArr) {
            this.a = cVar;
            this.b = c0134bArr;
        }
    }

    /* renamed from: i30.b$b, reason: collision with other inner class name */
    public static class C0134b {
        public final int a;
        public final int b;
        public final byte[] c;

        public C0134b(int i, int i2, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = bArr;
        }

        public void a(java.io.PrintWriter printWriter) {
            java.lang.String str;
            printWriter.println("IcnsElement");
            i30.d dVarFindAnyType = i30.d.findAnyType(this.a);
            if (dVarFindAnyType == null) {
                str = "";
            } else {
                str = org.eclipse.jgit.transport.M.c + dVarFindAnyType.toString();
            }
            printWriter.println("Type: 0x" + java.lang.Integer.toHexString(this.a) + " (" + i30.d.describeType(this.a) + ")" + str);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("ElementSize: ");
            sb.append(this.b);
            printWriter.println(sb.toString());
            printWriter.println("");
        }
    }

    /* renamed from: i30.b$c */
    public static class c {
        public final int a;
        public final int b;

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("IcnsHeader");
            printWriter.println("Magic: 0x" + java.lang.Integer.toHexString(this.a) + " (" + i30.d.describeType(this.a) + ")");
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("FileSize: ");
            sb.append(this.b);
            printWriter.println(sb.toString());
            printWriter.println("");
        }
    }

    static {
        Z20.e eVar = Z20.e.ICNS;
        e = eVar.getDefaultExtension();
        f = eVar.getExtensions();
    }

    public C1012b() {
        super.n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return e;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, i30.c cVar) throws Z20.h, java.io.IOException {
        java.util.List<java.awt.image.BufferedImage> listG = i30.C1011a.g(e1(abstractC0542a).b);
        if (listG.isEmpty()) {
            throw new Z20.h("No icons in ICNS file");
        }
        return listG.get(0);
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public i30.c V() {
        return new i30.c();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, i30.c cVar) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, i30.c cVar) throws Z20.h, java.io.IOException {
        java.util.List<java.awt.image.BufferedImage> listG = i30.C1011a.g(e1(abstractC0542a).b);
        if (listG.isEmpty()) {
            throw new Z20.h("No icons in ICNS file");
        }
        java.awt.image.BufferedImage bufferedImage = listG.get(0);
        return new Z20.f("Icns", 32, new java.util.ArrayList(), Z20.e.ICNS, "ICNS Apple Icon Image", bufferedImage.getHeight(), "image/x-icns", listG.size(), 0, 0.0f, 0, 0.0f, bufferedImage.getWidth(), false, true, false, Z20.f.a.RGB, Z20.f.b.UNKNOWN);
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, i30.c cVar) throws Z20.h, java.io.IOException {
        java.util.List<java.awt.image.BufferedImage> listG = i30.C1011a.g(e1(abstractC0542a).b);
        if (listG.isEmpty()) {
            throw new Z20.h("No icons in ICNS file");
        }
        java.awt.image.BufferedImage bufferedImage = listG.get(0);
        return new java.awt.Dimension(bufferedImage.getWidth(), bufferedImage.getHeight());
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, i30.c cVar) throws Z20.h, java.io.IOException {
        return null;
    }

    public final i30.C1012b.C0134b c1(java.io.InputStream inputStream, int i) throws java.io.IOException {
        int iO = b30.C0522d.o("Type", inputStream, "Not a valid ICNS file", j());
        int iO2 = b30.C0522d.o("ElementSize", inputStream, "Not a valid ICNS file", j());
        if (iO2 <= i) {
            return new i30.C1012b.C0134b(iO, iO2, b30.C0522d.u("Data", inputStream, iO2 - 8, "Not a valid ICNS file"));
        }
        throw new java.io.IOException(java.lang.String.format("Corrupted ICNS file: element size %d is greater than remaining size %d", java.lang.Integer.valueOf(iO2), java.lang.Integer.valueOf(i)));
    }

    public final i30.C1012b.c d1(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        int iO = b30.C0522d.o("Magic", inputStream, "Not a Valid ICNS File", j());
        int iO2 = b30.C0522d.o("FileSize", inputStream, "Not a Valid ICNS File", j());
        if (iO == d) {
            return new i30.C1012b.c(iO, iO2);
        }
        throw new Z20.h("Not a Valid ICNS File: magic is 0x" + java.lang.Integer.toHexString(iO));
    }

    public final i30.C1012b.a e1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            i30.C1012b.c cVarD1 = d1(inputStreamF);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i = cVarD1.b - 8;
            while (i > 0) {
                i30.C1012b.C0134b c0134bC1 = c1(inputStreamF, i);
                arrayList.add(c0134bC1);
                i -= c0134bC1.b;
            }
            int size = arrayList.size();
            i30.C1012b.C0134b[] c0134bArr = new i30.C1012b.C0134b[size];
            for (int i2 = 0; i2 < size; i2++) {
                c0134bArr[i2] = (i30.C1012b.C0134b) arrayList.get(i2);
            }
            i30.C1012b.a aVar = new i30.C1012b.a(cVarD1, c0134bArr);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return aVar;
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
    /* renamed from: f1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, i30.c cVar) throws Z20.i, java.io.IOException {
        i30.d dVar;
        if (bufferedImage.getWidth() == 16 && bufferedImage.getHeight() == 16) {
            dVar = i30.d.ICNS_16x16_32BIT_IMAGE;
        } else if (bufferedImage.getWidth() == 32 && bufferedImage.getHeight() == 32) {
            dVar = i30.d.ICNS_32x32_32BIT_IMAGE;
        } else if (bufferedImage.getWidth() == 48 && bufferedImage.getHeight() == 48) {
            dVar = i30.d.ICNS_48x48_32BIT_IMAGE;
        } else {
            if (bufferedImage.getWidth() != 128 || bufferedImage.getHeight() != 128) {
                throw new Z20.i("Invalid/unsupported source width " + bufferedImage.getWidth() + " and height " + bufferedImage.getHeight());
            }
            dVar = i30.d.ICNS_128x128_32BIT_IMAGE;
        }
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.BIG_ENDIAN);
        try {
            eVar.f(d);
            eVar.f((dVar.getWidth() * 4 * dVar.getHeight()) + 24 + (dVar.getWidth() * dVar.getHeight()));
            eVar.f(dVar.getType());
            eVar.f((dVar.getWidth() * 4 * dVar.getHeight()) + 8);
            for (int i = 0; i < bufferedImage.getHeight(); i++) {
                for (int i2 = 0; i2 < bufferedImage.getWidth(); i2++) {
                    int rgb = bufferedImage.getRGB(i2, i);
                    eVar.write(0);
                    eVar.write(rgb >> 16);
                    eVar.write(rgb >> 8);
                    eVar.write(rgb);
                }
            }
            eVar.f(i30.d.find8BPPMaskType(dVar).getType());
            eVar.f((dVar.getWidth() * dVar.getWidth()) + 8);
            for (int i3 = 0; i3 < bufferedImage.getHeight(); i3++) {
                for (int i4 = 0; i4 < bufferedImage.getWidth(); i4++) {
                    eVar.write(bufferedImage.getRGB(i4, i3) >> 24);
                }
            }
            eVar.close();
        } catch (java.lang.Throwable th) {
            try {
                eVar.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Apple Icon Image";
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        i30.C1012b.a aVarE1 = e1(abstractC0542a);
        aVarE1.a.a(printWriter);
        for (i30.C1012b.C0134b c0134b : aVarE1.b) {
            c0134b.a(printWriter);
        }
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return f;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.ICNS};
    }

    @Override // Z20.g
    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        return i30.C1011a.g(e1(abstractC0542a).b);
    }
}

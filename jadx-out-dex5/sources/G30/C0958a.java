package g30;

/* renamed from: g30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0958a extends Z20.g<q30.C1442c> {
    public static final java.lang.String d;
    public static final java.lang.String[] e;

    /* renamed from: g30.a$a, reason: collision with other inner class name */
    public static class C0131a {
        public static final int c = 987654321;
        public final int a;
        public final long[] b;

        public C0131a(int i, long[] jArr) {
            this.a = i;
            this.b = jArr;
        }

        public void a(java.io.PrintWriter printWriter) {
            printWriter.println("DcxHeader");
            printWriter.println("Id: 0x" + java.lang.Integer.toHexString(this.a));
            printWriter.println("Pages: " + this.b.length);
            printWriter.println();
        }
    }

    static {
        Z20.e eVar = Z20.e.DCX;
        d = eVar.getDefaultExtension();
        e = eVar.getExtensions();
    }

    public C0958a() {
        super.n(java.nio.ByteOrder.LITTLE_ENDIAN);
    }

    @Override // Z20.g
    public java.lang.String S() {
        return d;
    }

    @Override // Z20.g
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public final java.awt.image.BufferedImage C(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws java.lang.Throwable {
        java.util.List<java.awt.image.BufferedImage> listY = y(abstractC0542a);
        if (listY.isEmpty()) {
            return null;
        }
        return listY.get(0);
    }

    @Override // Z20.g
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public q30.C1442c V() {
        return new q30.C1442c();
    }

    @Override // Z20.g
    /* renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public byte[] l0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Z20.f H0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public java.awt.Dimension K0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    @Override // Z20.g
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public b30.k Q0(c30.AbstractC0542a abstractC0542a, q30.C1442c c1442c) throws Z20.h, java.io.IOException {
        return null;
    }

    public final g30.C0958a.C0131a c1(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            int iO = b30.C0522d.o("Id", inputStreamF, "Not a Valid DCX File", j());
            java.util.ArrayList arrayList = new java.util.ArrayList(1024);
            for (int i = 0; i < 1024; i++) {
                long jO = b30.C0522d.o("PageTable", inputStreamF, "Not a Valid DCX File", j()) & 4294967295L;
                if (jO == 0) {
                    break;
                }
                arrayList.add(java.lang.Long.valueOf(jO));
            }
            if (iO != 987654321) {
                throw new Z20.h("Not a Valid DCX File: file id incorrect");
            }
            if (arrayList.size() == 1024) {
                throw new Z20.h("DCX page table not terminated by zero entry");
            }
            java.lang.Object[] array = arrayList.toArray();
            long[] jArr = new long[array.length];
            for (int i2 = 0; i2 < array.length; i2++) {
                jArr[i2] = ((java.lang.Long) array[i2]).longValue();
            }
            g30.C0958a.C0131a c0131a = new g30.C0958a.C0131a(iO, jArr);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return c0131a;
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
    /* renamed from: d1, reason: merged with bridge method [inline-methods] */
    public void V0(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, q30.C1442c c1442c) throws Z20.i, java.io.IOException {
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        eVar.f(g30.C0958a.C0131a.c);
        eVar.f(4100);
        for (int i = 0; i < 1023; i++) {
            eVar.f(0);
        }
        new q30.C1441b().V0(bufferedImage, eVar, c1442c);
    }

    @Override // Z20.g
    public java.lang.String getName() {
        return "Dcx-Custom";
    }

    @Override // Z20.g
    public boolean v(java.io.PrintWriter printWriter, c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        c1(abstractC0542a).a(printWriter);
        return true;
    }

    @Override // Z20.g
    public java.lang.String[] w() {
        return e;
    }

    @Override // Z20.g
    public Z20.d[] x() {
        return new Z20.d[]{Z20.e.DCX};
    }

    @Override // Z20.g
    public java.util.List<java.awt.image.BufferedImage> y(c30.AbstractC0542a abstractC0542a) throws java.lang.Throwable {
        g30.C0958a.C0131a c0131aC1 = c1(abstractC0542a);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        q30.C1441b c1441b = new q30.C1441b();
        for (long j : c0131aC1.b) {
            java.io.InputStream inputStreamG = abstractC0542a.g(j);
            try {
                arrayList.add(c1441b.C(new c30.C0545d(inputStreamG, null), new q30.C1442c()));
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
            } catch (java.lang.Throwable th) {
                if (inputStreamG != null) {
                    try {
                        inputStreamG.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return arrayList;
    }
}

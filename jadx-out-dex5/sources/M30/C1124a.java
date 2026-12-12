package m30;

/* renamed from: m30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1124a extends b30.C0521c {

    /* renamed from: m30.a$a, reason: collision with other inner class name */
    public class C0143a implements k30.C1078f.b {
        public final /* synthetic */ java.util.List a;
        public final /* synthetic */ java.util.List b;

        public C0143a(java.util.List list, java.util.List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return true;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
            if (i != 65505) {
                this.a.add(new m30.C1124a.e(i, bArr, bArr2, bArr3));
                return true;
            }
            if (!b30.C0522d.A(bArr3, k30.C1073a.d)) {
                this.a.add(new m30.C1124a.e(i, bArr, bArr2, bArr3));
                return true;
            }
            m30.C1124a.f fVar = new m30.C1124a.f(i, bArr, bArr2, bArr3);
            this.a.add(fVar);
            this.b.add(fVar);
            return true;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
            this.a.add(new m30.C1124a.d(bArr, bArr2));
        }
    }

    /* renamed from: m30.a$b */
    public static class b extends Z20.i {
        public static final long c = 1401484357224931218L;

        public b(java.lang.String str) {
            super(str);
        }
    }

    /* renamed from: m30.a$c */
    public static abstract class c {
        public c() {
        }

        public abstract void a(java.io.OutputStream outputStream) throws java.io.IOException;

        public /* synthetic */ c(m30.C1124a.C0143a c0143a) {
            this();
        }
    }

    /* renamed from: m30.a$d */
    public static class d extends m30.C1124a.c {
        public final byte[] a;
        public final byte[] b;

        public d(byte[] bArr, byte[] bArr2) {
            super(null);
            this.a = bArr;
            this.b = bArr2;
        }

        @Override // m30.C1124a.c
        public void a(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(this.a);
            outputStream.write(this.b);
        }
    }

    /* renamed from: m30.a$e */
    public static class e extends m30.C1124a.c {
        public final int a;
        public final byte[] b;
        public final byte[] c;
        public final byte[] d;

        public e(int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
            super(null);
            this.a = i;
            this.b = bArr;
            this.c = bArr2;
            this.d = bArr3;
        }

        @Override // m30.C1124a.c
        public void a(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(this.b);
            outputStream.write(this.c);
            outputStream.write(this.d);
        }
    }

    /* renamed from: m30.a$f */
    public static class f extends m30.C1124a.e {
        public f(int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
            super(i, bArr, bArr2, bArr3);
        }
    }

    /* renamed from: m30.a$g */
    public static class g {
        public final java.util.List<m30.C1124a.c> a;
        public final java.util.List<m30.C1124a.c> b;

        public g(java.util.List<m30.C1124a.c> list, java.util.List<m30.C1124a.c> list2) {
            this.a = list;
            this.b = list2;
        }
    }

    public C1124a() {
        this(java.nio.ByteOrder.BIG_ENDIAN);
    }

    public void A(java.io.InputStream inputStream, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        y(new c30.C0545d(inputStream, null), outputStream, lVar);
    }

    public void B(byte[] bArr, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        y(new c30.C0543b(bArr), outputStream, lVar);
    }

    public final byte[] C(G30.b bVar, G30.l lVar, boolean z) throws Z20.i, java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        if (z) {
            k30.C1073a.d.f(byteArrayOutputStream);
            byteArrayOutputStream.write(0);
            byteArrayOutputStream.write(0);
        }
        bVar.g(byteArrayOutputStream, lVar);
        return byteArrayOutputStream.toByteArray();
    }

    public final void P(java.io.OutputStream outputStream, java.util.List<m30.C1124a.c> list, byte[] bArr) throws Z20.i, java.io.IOException {
        boolean z;
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(outputStream);
        try {
            k30.C1073a.f.f(dataOutputStream);
            java.util.Iterator<m30.C1124a.c> it = list.iterator();
            while (true) {
                z = false;
                if (it.hasNext()) {
                    if (it.next() instanceof m30.C1124a.f) {
                        break;
                    }
                } else if (bArr != null) {
                    byte[] bArrJ = b30.g.j((short) -31, j());
                    if (bArr.length > 65535) {
                        throw new m30.C1124a.b("APP1 Segment is too long: " + bArr.length);
                    }
                    list.add(((m30.C1124a.e) list.get(0)).a == 65504 ? 1 : 0, new m30.C1124a.f(k30.C1073a.j, bArrJ, b30.g.j((short) (bArr.length + 2), j()), bArr));
                }
            }
            for (m30.C1124a.c cVar : list) {
                if (!(cVar instanceof m30.C1124a.f)) {
                    cVar.a(dataOutputStream);
                } else if (!z) {
                    if (bArr != null) {
                        byte[] bArrJ2 = b30.g.j((short) -31, j());
                        if (bArr.length > 65535) {
                            throw new m30.C1124a.b("APP1 Segment is too long: " + bArr.length);
                        }
                        byte[] bArrJ3 = b30.g.j((short) (bArr.length + 2), j());
                        dataOutputStream.write(bArrJ2);
                        dataOutputStream.write(bArrJ3);
                        dataOutputStream.write(bArr);
                    }
                    z = true;
                }
            }
            dataOutputStream.close();
        } catch (java.lang.Throwable th) {
            try {
                dataOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final m30.C1124a.g o(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        new k30.C1078f().q(abstractC0542a, new m30.C1124a.C0143a(arrayList, arrayList2));
        return new m30.C1124a.g(arrayList, arrayList2);
    }

    public void p(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        P(outputStream, o(abstractC0542a).a, null);
    }

    public void q(java.io.File file, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        p(new c30.C0544c(file), outputStream);
    }

    public void r(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        p(new c30.C0545d(inputStream, null), outputStream);
    }

    public void s(byte[] bArr, java.io.OutputStream outputStream) throws Z20.i, Z20.h, java.io.IOException {
        p(new c30.C0543b(bArr), outputStream);
    }

    public void u(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        G30.b fVar;
        m30.C1124a.g gVarO = o(abstractC0542a);
        java.util.List<m30.C1124a.c> list = gVarO.a;
        if (gVarO.b.isEmpty()) {
            fVar = new G30.f(lVar.a);
        } else {
            fVar = new G30.e(lVar.a, b30.C0522d.v("trimmed exif bytes", ((m30.C1124a.e) gVarO.b.get(0)).d, 6));
        }
        P(outputStream, list, C(fVar, lVar, true));
    }

    public void v(java.io.File file, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        u(new c30.C0544c(file), outputStream, lVar);
    }

    public void w(java.io.InputStream inputStream, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        u(new c30.C0545d(inputStream, null), outputStream, lVar);
    }

    public void x(byte[] bArr, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        u(new c30.C0543b(bArr), outputStream, lVar);
    }

    public void y(c30.AbstractC0542a abstractC0542a, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        P(outputStream, o(abstractC0542a).a, C(new G30.f(lVar.a), lVar, true));
    }

    public void z(java.io.File file, java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, Z20.h, java.io.IOException {
        y(new c30.C0544c(file), outputStream, lVar);
    }

    public C1124a(java.nio.ByteOrder byteOrder) {
        n(byteOrder);
    }
}

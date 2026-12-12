package p30;

/* renamed from: p30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1421d extends b30.C0521c {
    public static final java.nio.ByteOrder c = java.nio.ByteOrder.BIG_ENDIAN;
    public static final p30.C1421d.g d = new p30.C1421d.g() { // from class: p30.a
        @Override // p30.C1421d.g
        public final boolean a(p30.C1421d.C0162d c0162d) {
            return c0162d.e();
        }
    };
    public static final p30.C1421d.g e = new p30.C1421d.g() { // from class: p30.b
        @Override // p30.C1421d.g
        public final boolean a(p30.C1421d.C0162d c0162d) {
            return c0162d.g();
        }
    };
    public static final p30.C1421d.g f = new p30.C1421d.g() { // from class: p30.c
        @Override // p30.C1421d.g
        public final boolean a(p30.C1421d.C0162d c0162d) {
            return c0162d.f();
        }
    };

    /* renamed from: p30.d$a */
    public class a implements k30.C1078f.b {
        public final /* synthetic */ java.util.List a;
        public final /* synthetic */ java.util.List b;

        public a(java.util.List list, java.util.List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // k30.C1078f.b
        public boolean a() {
            return true;
        }

        @Override // k30.C1078f.b
        public boolean c(int i, byte[] bArr, int i2, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
            p30.C1421d.C0162d c0162d = new p30.C1421d.C0162d(i, bArr, bArr2, bArr3);
            this.a.add(c0162d);
            this.b.add(c0162d);
            return true;
        }

        @Override // k30.C1078f.b
        public void d(int i, byte[] bArr, byte[] bArr2) {
            this.a.add(new p30.C1421d.c(bArr, bArr2));
        }
    }

    /* renamed from: p30.d$b */
    public static abstract class b {
        public abstract void a(java.io.OutputStream outputStream) throws java.io.IOException;

        public java.lang.String toString() {
            return "[" + getClass().getName() + "]";
        }
    }

    /* renamed from: p30.d$c */
    public static class c extends p30.C1421d.b {
        public final byte[] a;
        public final byte[] b;

        public c(byte[] bArr, byte[] bArr2) {
            this.a = bArr;
            this.b = bArr2;
        }

        @Override // p30.C1421d.b
        public void a(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(this.a);
            outputStream.write(this.b);
        }
    }

    /* renamed from: p30.d$e */
    public static class e {
        public final java.util.List<p30.C1421d.b> a;
        public final java.util.List<p30.C1421d.b> b;

        public e(java.util.List<p30.C1421d.b> list, java.util.List<p30.C1421d.b> list2) {
            this.a = list;
            this.b = list2;
        }
    }

    /* renamed from: p30.d$f */
    public static class f extends Z20.i {
        public static final long c = -1062145751550646846L;

        public f(java.lang.String str) {
            super(str);
        }
    }

    /* renamed from: p30.d$g */
    public interface g {
        boolean a(p30.C1421d.C0162d c0162d);
    }

    public C1421d() {
        n(c);
    }

    public p30.C1421d.e p(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        new k30.C1078f().q(abstractC0542a, new p30.C1421d.a(arrayList, arrayList2));
        return new p30.C1421d.e(arrayList, arrayList2);
    }

    public <T extends p30.C1421d.b> java.util.List<T> q(java.util.List<T> list, p30.C1421d.g gVar) {
        return r(list, gVar, false);
    }

    public <T extends p30.C1421d.b> java.util.List<T> r(java.util.List<T> list, p30.C1421d.g gVar, boolean z) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (T t : list) {
            if (t instanceof p30.C1421d.C0162d) {
                if (gVar.a((p30.C1421d.C0162d) t) == z) {
                    arrayList.add(t);
                }
            } else if (!z) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public <T extends p30.C1421d.b> java.util.List<T> s(java.util.List<T> list) {
        return r(list, f, true);
    }

    public <T extends p30.C1421d.b, U extends p30.C1421d.b> java.util.List<p30.C1421d.b> u(java.util.List<T> list, java.util.List<U> list2) throws Z20.i {
        int i = -1;
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            if ((t instanceof p30.C1421d.C0162d) && ((p30.C1421d.C0162d) t).d()) {
                i = i2;
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list);
        if (i != -1) {
            arrayList.addAll(i + 1, list2);
        } else {
            if (list.isEmpty()) {
                throw new Z20.i("JPEG file has no APP segments.");
            }
            arrayList.addAll(1, list2);
        }
        return arrayList;
    }

    public <T extends p30.C1421d.b, U extends p30.C1421d.b> java.util.List<p30.C1421d.b> v(java.util.List<T> list, java.util.List<U> list2) throws Z20.i {
        int i = -1;
        for (int i2 = 0; i2 < list.size(); i2++) {
            T t = list.get(i2);
            if ((t instanceof p30.C1421d.C0162d) && ((p30.C1421d.C0162d) t).d() && i == -1) {
                i = i2;
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list);
        if (i == -1) {
            throw new Z20.i("JPEG file has no APP segments.");
        }
        arrayList.addAll(i, list2);
        return arrayList;
    }

    public <T extends p30.C1421d.b> java.util.List<T> w(java.util.List<T> list) {
        return q(list, d);
    }

    public <T extends p30.C1421d.b> java.util.List<T> x(java.util.List<T> list) {
        return q(list, f);
    }

    public <T extends p30.C1421d.b> java.util.List<T> y(java.util.List<T> list) {
        return q(list, e);
    }

    public void z(java.io.OutputStream outputStream, java.util.List<? extends p30.C1421d.b> list) throws java.io.IOException {
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(outputStream);
        try {
            k30.C1073a.f.f(dataOutputStream);
            java.util.Iterator<? extends p30.C1421d.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(dataOutputStream);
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

    /* renamed from: p30.d$d, reason: collision with other inner class name */
    public static class C0162d extends p30.C1421d.b {
        public final int a;
        public final byte[] b;
        public final byte[] c;
        public final byte[] d;

        public C0162d(int i, byte[] bArr) {
            this(i, b30.g.j((short) i, p30.C1421d.c), b30.g.j((short) (bArr.length + 2), p30.C1421d.c), bArr);
        }

        @Override // p30.C1421d.b
        public void a(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(this.b);
            outputStream.write(this.c);
            outputStream.write(this.d);
        }

        public byte[] b() {
            return (byte[]) this.d.clone();
        }

        public boolean c() {
            return this.a == 65505;
        }

        public boolean d() {
            int i = this.a;
            return i >= 65504 && i <= 65519;
        }

        public boolean e() {
            return this.a == 65505 && b30.C0522d.A(this.d, k30.C1073a.d);
        }

        public boolean f() {
            return this.a == 65517 && new n30.C1177d().q(this.d);
        }

        public boolean g() {
            return this.a == 65505 && b30.C0522d.A(this.d, k30.C1073a.e);
        }

        @Override // p30.C1421d.b
        public java.lang.String toString() {
            return "[" + getClass().getName() + " (0x" + java.lang.Integer.toHexString(this.a) + ")]";
        }

        public C0162d(int i, byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.a = i;
            this.b = bArr;
            this.c = bArr2;
            this.d = (byte[]) bArr3.clone();
        }
    }
}

package e30;

/* renamed from: e30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0748d {
    public int a;
    public final int b;
    public int c;
    public final java.nio.ByteOrder d;
    public final boolean e;
    public final int f;
    public final int g;
    public final e30.C0748d.b h;
    public final java.util.Map<e30.C0748d.a, java.lang.Integer> i;

    /* renamed from: e30.d$a */
    public static final class a {
        public final byte[] a;
        public final int b;
        public final int c;
        public final int d;

        public a(byte[] bArr, int i, int i2) {
            this.a = bArr;
            this.b = i;
            this.c = i2;
            int i3 = i2;
            for (int i4 = 0; i4 < i2; i4++) {
                i3 = ((i3 + (i3 << 8)) ^ (bArr[i4 + i] & 255)) ^ i4;
            }
            this.d = i3;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof e30.C0748d.a)) {
                return false;
            }
            e30.C0748d.a aVar = (e30.C0748d.a) obj;
            if (aVar.d != this.d || aVar.c != this.c) {
                return false;
            }
            for (int i = 0; i < this.c; i++) {
                if (aVar.a[aVar.b + i] != this.a[this.b + i]) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return this.d;
        }
    }

    /* renamed from: e30.d$b */
    public interface b {
        void b(int i, int i2);

        void c(int i);

        void d(int i);

        void e(int i);
    }

    public C0748d(int i, java.nio.ByteOrder byteOrder, boolean z) {
        this(i, byteOrder, z, null);
    }

    public final boolean a(e30.C0747c c0747c, e30.C0748d.a aVar) throws java.io.IOException {
        boolean z;
        int i = this.a;
        int i2 = 1 << i;
        if (this.e) {
            i2--;
        }
        if (this.c != i2) {
            z = false;
        } else if (i < 12) {
            h();
            z = false;
        } else {
            k(c0747c);
            e();
            z = true;
        }
        if (!z) {
            this.i.put(aVar, java.lang.Integer.valueOf(this.c));
            this.c++;
        }
        return z;
    }

    public final boolean b(e30.C0747c c0747c, byte[] bArr, int i, int i2) throws java.io.IOException {
        return a(c0747c, d(bArr, i, i2));
    }

    public final e30.C0748d.a c(byte b2) {
        return d(new byte[]{b2}, 0, 1);
    }

    public final e30.C0748d.a d(byte[] bArr, int i, int i2) {
        return new e30.C0748d.a(bArr, i, i2);
    }

    public final void e() {
        i();
        h();
    }

    public final int f(byte[] bArr, int i, int i2) throws java.io.IOException {
        java.lang.Integer num = this.i.get(d(bArr, i, i2));
        if (num != null) {
            return num.intValue();
        }
        throw new java.io.IOException("CodeFromString");
    }

    public byte[] g(byte[] bArr) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(bArr.length);
        e30.C0747c c0747c = new e30.C0747c(byteArrayOutputStream, this.d);
        i();
        e();
        k(c0747c);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = i2 + 1;
            if (j(bArr, i, i4)) {
                i2 = i4;
            } else {
                m(c0747c, f(bArr, i, i2));
                b(c0747c, bArr, i, i4);
                i2 = 1;
                i = i3;
            }
        }
        m(c0747c, f(bArr, i, i2));
        n(c0747c);
        c0747c.b();
        return byteArrayOutputStream.toByteArray();
    }

    public final void h() {
        int i = this.a;
        if (i != 12) {
            this.a = i + 1;
        }
    }

    public final void i() {
        int i = this.b;
        this.a = i;
        int i2 = (1 << i) + 2;
        this.i.clear();
        int i3 = 0;
        while (true) {
            this.c = i3;
            int i4 = this.c;
            if (i4 >= i2) {
                return;
            }
            if (i4 != this.f && i4 != this.g) {
                this.i.put(c((byte) i4), java.lang.Integer.valueOf(this.c));
            }
            i3 = this.c + 1;
        }
    }

    public final boolean j(byte[] bArr, int i, int i2) {
        return this.i.containsKey(d(bArr, i, i2));
    }

    public final void k(e30.C0747c c0747c) throws java.io.IOException {
        e30.C0748d.b bVar = this.h;
        if (bVar != null) {
            bVar.e(this.f);
        }
        l(c0747c, this.f);
    }

    public final void l(e30.C0747c c0747c, int i) throws java.io.IOException {
        c0747c.d(i, this.a);
    }

    public final void m(e30.C0747c c0747c, int i) throws java.io.IOException {
        e30.C0748d.b bVar = this.h;
        if (bVar != null) {
            bVar.e(i);
        }
        l(c0747c, i);
    }

    public final void n(e30.C0747c c0747c) throws java.io.IOException {
        e30.C0748d.b bVar = this.h;
        if (bVar != null) {
            bVar.d(this.g);
        }
        l(c0747c, this.g);
    }

    public C0748d(int i, java.nio.ByteOrder byteOrder, boolean z, e30.C0748d.b bVar) {
        this.c = -1;
        this.i = new java.util.HashMap();
        this.h = bVar;
        this.d = byteOrder;
        this.e = z;
        this.b = i;
        int i2 = 1 << i;
        this.f = i2;
        int i3 = i2 + 1;
        this.g = i3;
        if (bVar != null) {
            bVar.b(i2, i3);
        }
        i();
    }
}

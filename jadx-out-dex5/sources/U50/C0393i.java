package U50;

/* renamed from: U50.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0393i {
    public static final int f = 1024;
    public static final java.lang.ref.SoftReference<U50.C0393i.a> g = new java.lang.ref.SoftReference<>(null);
    public static volatile int h;
    public final int a = h;
    public final U50.C0393i.b[] b = new U50.C0393i.b[1024];
    public U50.C0393i.b c;
    public U50.C0393i.b d;
    public int e;

    /* renamed from: U50.i$a */
    public static class a {
        public final byte[] a;
        public final int b;

        public a(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    static {
        e(new o60.c());
    }

    public static int c(long j) {
        return (((int) j) << 22) >>> 22;
    }

    public static void e(o60.c cVar) {
        h = cVar.b();
    }

    public final void a(U50.C0393i.b bVar) {
        this.e -= bVar.e;
        bVar.c = null;
        bVar.f = g;
        bVar.e = 0;
    }

    public U50.C0393i.a b(U50.C0408p0 c0408p0, long j) {
        U50.C0393i.a aVar;
        U50.C0393i.b bVar = this.b[c(j)];
        if (bVar == null || bVar.c != c0408p0 || bVar.d != j || (aVar = bVar.f.get()) == null) {
            return null;
        }
        d(bVar);
        return aVar;
    }

    public final void d(U50.C0393i.b bVar) {
        h(bVar);
        bVar.a = null;
        U50.C0393i.b bVar2 = this.c;
        bVar.b = bVar2;
        if (bVar2 != null) {
            bVar2.a = bVar;
        } else {
            this.d = bVar;
        }
        this.c = bVar;
    }

    public final void f() {
        U50.C0393i.b bVar;
        while (this.e > this.a && (bVar = this.d) != null) {
            U50.C0393i.b bVar2 = bVar.a;
            a(bVar);
            bVar.a = null;
            bVar.b = null;
            if (bVar2 == null) {
                this.c = null;
            } else {
                bVar2.b = null;
            }
            this.d = bVar2;
        }
    }

    public void g(U50.C0408p0 c0408p0, long j, byte[] bArr, int i) {
        if (bArr.length > this.a) {
            return;
        }
        U50.C0393i.b bVar = this.b[c(j)];
        if (bVar == null) {
            bVar = new U50.C0393i.b(null);
            this.b[c(j)] = bVar;
        } else {
            a(bVar);
        }
        this.e += bArr.length;
        f();
        bVar.c = c0408p0;
        bVar.d = j;
        bVar.e = bArr.length;
        bVar.f = new java.lang.ref.SoftReference<>(new U50.C0393i.a(bArr, i));
        d(bVar);
    }

    public final void h(U50.C0393i.b bVar) {
        U50.C0393i.b bVar2 = bVar.a;
        U50.C0393i.b bVar3 = bVar.b;
        if (bVar2 != null) {
            bVar2.b = bVar3;
        }
        if (bVar3 != null) {
            bVar3.a = bVar2;
        }
    }

    /* renamed from: U50.i$b */
    public static class b {
        public U50.C0393i.b a;
        public U50.C0393i.b b;
        public U50.C0408p0 c;
        public long d;
        public int e;
        public java.lang.ref.SoftReference<U50.C0393i.a> f;

        public b() {
            this.f = U50.C0393i.g;
        }

        public /* synthetic */ b(U50.C0393i.b bVar) {
            this();
        }
    }
}

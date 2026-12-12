package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {
    public static final C30.c d;
    public static final C30.b e;
    public static final C30.h f;
    public static final C30.f g;
    public static final C30.g h;
    public static final C30.c i;
    public static final C30.c j;
    public static final C30.h k;
    public static final C30.f l;
    public static final C30.g m;
    public static final C30.e n;
    public static final C30.d o;
    public static final C30.f p;
    public static final java.util.List<C30.a> q;
    public static final java.util.List<C30.a> r;
    public static final java.util.List<C30.a> s;
    public static final java.util.List<C30.a> t;
    public static final java.util.List<C30.a> u;
    public static final java.util.List<C30.a> v;
    public static final java.util.List<C30.a> w;
    public static final java.util.List<C30.a> x;
    public static final java.util.List<C30.a> y;
    public final int a;
    public final java.lang.String b;
    public final int c;

    static {
        C30.c cVar = new C30.c(1, "Byte");
        d = cVar;
        C30.b bVar = new C30.b(2, "ASCII");
        e = bVar;
        C30.h hVar = new C30.h(3, "Short");
        f = hVar;
        C30.f fVar = new C30.f(4, "Long");
        g = fVar;
        C30.g gVar = new C30.g(5, "Rational");
        h = gVar;
        C30.c cVar2 = new C30.c(6, "SByte");
        i = cVar2;
        C30.c cVar3 = new C30.c(7, "Undefined");
        j = cVar3;
        C30.h hVar2 = new C30.h(8, "SShort");
        k = hVar2;
        C30.f fVar2 = new C30.f(9, "SLong");
        l = fVar2;
        C30.g gVar2 = new C30.g(10, "SRational");
        m = gVar2;
        C30.e eVar = new C30.e(11, "Float");
        n = eVar;
        C30.d dVar = new C30.d(12, "Double");
        o = dVar;
        C30.f fVar3 = new C30.f(13, "IFD");
        p = fVar3;
        q = java.util.Collections.unmodifiableList(java.util.Arrays.asList(cVar, bVar, hVar, fVar, gVar, cVar2, cVar3, hVar2, fVar2, gVar2, eVar, dVar, fVar3));
        r = java.util.Collections.unmodifiableList(java.util.Arrays.asList(hVar, fVar));
        s = java.util.Collections.unmodifiableList(java.util.Arrays.asList(hVar, gVar));
        t = java.util.Collections.unmodifiableList(java.util.Arrays.asList(hVar, fVar, gVar));
        u = java.util.Collections.unmodifiableList(java.util.Arrays.asList(hVar, fVar));
        v = java.util.Collections.unmodifiableList(java.util.Arrays.asList(hVar, cVar));
        w = java.util.Collections.unmodifiableList(java.util.Arrays.asList(fVar, fVar3));
        x = java.util.Collections.unmodifiableList(java.util.Arrays.asList(bVar, gVar));
        y = java.util.Collections.unmodifiableList(java.util.Arrays.asList(bVar, cVar));
    }

    public a(int i2, java.lang.String str, int i3) {
        this.a = i2;
        this.b = str;
        this.c = i3;
    }

    public static C30.a a(int i2) throws Z20.h {
        for (C30.a aVar : q) {
            if (aVar.d() == i2) {
                return aVar;
            }
        }
        throw new Z20.h("Field type " + i2 + " is unsupported");
    }

    public java.lang.String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public abstract java.lang.Object e(z30.f fVar);

    public abstract byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i;
}

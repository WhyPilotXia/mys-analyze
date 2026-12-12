package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s {
    public static final java.lang.String c = H60.b.H("jsoup.sourceRange");
    public static final java.lang.String d = H60.b.H("jsoup.endSourceRange");
    public static final H60.s.a e;
    public static final H60.s f;
    public final H60.s.a a;
    public final H60.s.a b;

    public static class a {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int a() {
            return this.c;
        }

        public boolean b() {
            return this != H60.s.e;
        }

        public int c() {
            return this.b;
        }

        public int d() {
            return this.a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            H60.s.a aVar = (H60.s.a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        public java.lang.String toString() {
            return this.b + "," + this.c + ":" + this.a;
        }
    }

    static {
        H60.s.a aVar = new H60.s.a(-1, -1, -1);
        e = aVar;
        f = new H60.s(aVar, aVar);
    }

    public s(H60.s.a aVar, H60.s.a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static H60.s d(H60.p pVar, boolean z) {
        java.lang.String str = z ? c : d;
        return !pVar.D(str) ? f : (H60.s) F60.f.a(pVar.j().y(str));
    }

    public H60.s.a b() {
        return this.b;
    }

    public boolean c() {
        return this != f;
    }

    public H60.s.a e() {
        return this.a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        H60.s sVar = (H60.s) obj;
        if (this.a.equals(sVar.a)) {
            return this.b.equals(sVar.b);
        }
        return false;
    }

    public void f(H60.p pVar, boolean z) {
        pVar.j().O(z ? c : d, this);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public java.lang.String toString() {
        return this.a + "-" + this.b;
    }
}

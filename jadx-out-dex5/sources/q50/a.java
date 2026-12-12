package Q50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public final java.util.Set<Q50.a.b> a = new java.util.HashSet();
    public final java.util.Set<e60.M> b = new java.util.HashSet();
    public final java.util.Set<Q50.a.C0058a> c = new java.util.HashSet();
    public final java.util.Set<java.lang.String> d = new java.util.HashSet();

    /* renamed from: Q50.a$a, reason: collision with other inner class name */
    public static class C0058a {
        public java.lang.String a;
        public H50.C0248i.a b;

        public C0058a(java.lang.String str, H50.C0248i.a aVar) {
            this.a = str;
            this.b = aVar;
        }

        public H50.C0248i.a a() {
            return this.b;
        }

        public java.lang.String b() {
            return this.a;
        }
    }

    public static class b {
        public final e60.M a;
        public final int b;

        @A50.b
        public final e60.K.a c;

        public b(e60.M m, int i, @A50.b e60.K.a aVar) {
            this.a = m;
            this.b = i;
            this.c = aVar;
        }

        @A50.b
        public e60.K.a a() {
            return this.c;
        }

        public e60.M b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }
    }

    public java.util.Set<Q50.a.C0058a> a() {
        return this.c;
    }

    public java.util.Set<Q50.a.b> b() {
        return this.a;
    }

    public java.util.Set<e60.M> c() {
        return this.b;
    }

    public java.util.Set<java.lang.String> d() {
        return this.d;
    }
}

package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {

    public static class a extends n60.j {
        public a(java.lang.String str) {
            super(str, true, true, 34);
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return new n60.f.a(f());
        }

        @Override // n60.j
        public java.lang.CharSequence g(m60.F f) {
            return n60.f.b(f);
        }
    }

    public static class b extends n60.n {
        public b(java.lang.String str) {
            super(str);
        }

        @Override // n60.n
        public v60.M f(m60.F f) {
            return n60.f.b(f);
        }
    }

    public static n60.k a(java.lang.String str) {
        if (str.length() != 0) {
            return n60.n.e(str) ? new n60.f.b(str) : new n60.f.a(str);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().E0);
    }

    public static v60.M b(m60.F f) {
        byte[] bArrW1 = f.w1();
        int iC = v60.O.c(bArrW1, 0);
        return iC < 0 ? v60.M.d : new v60.M(bArrW1, iC, bArrW1.length);
    }
}

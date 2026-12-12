package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {

    public static class a extends n60.j {
        public a(java.lang.String str) {
            super(str, true, true, 2);
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return new n60.b.a(f());
        }

        @Override // n60.j
        public java.lang.CharSequence g(m60.F f) {
            return n60.b.b(f);
        }
    }

    /* renamed from: n60.b$b, reason: collision with other inner class name */
    public static class C0149b extends n60.n {
        public C0149b(java.lang.String str) {
            super(str);
        }

        @Override // n60.n
        public v60.M f(m60.F f) {
            return n60.b.b(f);
        }
    }

    public static n60.k a(java.lang.String str) {
        if (str.length() != 0) {
            return n60.n.e(str) ? new n60.b.C0149b(str) : new n60.b.a(str);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().E0);
    }

    public static v60.M b(m60.F f) {
        byte[] bArrW1 = f.w1();
        int iA = v60.O.a(bArrW1, 0);
        return iA < 0 ? v60.M.d : new v60.M(bArrW1, iA, v60.O.y(bArrW1, iA, '>'));
    }
}

package h60;

/* renamed from: h60.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1002n extends h60.AbstractC0997i {
    public final java.lang.String g;
    public final int h;

    public C1002n(java.lang.String str, int i) {
        this.g = str;
        this.h = i;
    }

    @Override // h60.AbstractC0997i
    public java.lang.String c() {
        return this.g;
    }

    @Override // h60.AbstractC0997i
    public h60.AbstractC0998j d(e60.T t, e60.r rVar) {
        return new h60.C1002n.a(t, this.h);
    }

    @Override // h60.AbstractC0997i
    public h60.AbstractC0998j e(e60.n0 n0Var) {
        return new h60.C1002n.a(n0Var, this.h);
    }

    @Override // h60.AbstractC0997i
    public h60.AbstractC0998j f(e60.n0 n0Var, boolean z) {
        return new h60.C1002n.a(n0Var, this.h);
    }

    /* renamed from: h60.n$a */
    public static class a extends h60.AbstractC0998j {
        public final int i;

        public a(e60.n0 n0Var, int i) {
            super(n0Var);
            this.i = i;
        }

        @Override // h60.AbstractC0998j
        public e60.M b() {
            return null;
        }

        @Override // h60.AbstractC0998j
        public e60.M e() {
            return this.g[this.i];
        }

        @Override // h60.AbstractC0998j
        public boolean h() throws java.io.IOException {
            return this.i < this.g.length;
        }

        public a(e60.T t, int i) {
            super(t);
            this.i = i;
        }
    }
}

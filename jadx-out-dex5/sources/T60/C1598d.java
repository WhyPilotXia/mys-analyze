package t60;

/* renamed from: t60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1598d extends t60.AbstractC1603i {
    public final java.io.File H;
    public final v60.AbstractC1745f I;
    public final t60.C1598d.c J;

    /* renamed from: t60.d$a */
    public static class a implements t60.C1598d.c {
        public static final t60.C1598d.a a = new t60.C1598d.a();

        @Override // t60.C1598d.c
        public e60.AbstractC0773A a(java.io.File file, v60.AbstractC1745f.a aVar) {
            return aVar.k() ? e60.AbstractC0773A.k : aVar.h() ? new java.io.File(file, ".git").exists() ? e60.AbstractC0773A.n : e60.AbstractC0773A.j : aVar.i() ? e60.AbstractC0773A.m : e60.AbstractC0773A.l;
        }
    }

    /* renamed from: t60.d$b */
    public static class b extends t60.AbstractC1603i.a {
        public final e60.AbstractC0773A c;
        public v60.AbstractC1745f.a d;
        public v60.AbstractC1745f e;

        public b(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            this(file, abstractC1745f, t60.C1598d.a.a);
        }

        @Override // t60.AbstractC1603i.a
        @java.lang.Deprecated
        public long b() {
            return this.d.d().toEpochMilli();
        }

        @Override // t60.AbstractC1603i.a
        public java.time.Instant c() {
            return this.d.d();
        }

        @Override // t60.AbstractC1603i.a
        public long d() {
            return this.d.f();
        }

        @Override // t60.AbstractC1603i.a
        public e60.AbstractC0773A e() {
            return this.c;
        }

        @Override // t60.AbstractC1603i.a
        public java.lang.String f() {
            return this.d.g();
        }

        @Override // t60.AbstractC1603i.a
        public java.io.InputStream g() throws java.io.IOException {
            return this.d.k() ? new java.io.ByteArrayInputStream(this.e.N(h()).getBytes(java.nio.charset.StandardCharsets.UTF_8)) : new java.io.FileInputStream(h());
        }

        public java.io.File h() {
            return this.d.c();
        }

        public b(java.io.File file, v60.AbstractC1745f abstractC1745f, t60.C1598d.c cVar) {
            this.e = abstractC1745f;
            java.io.File fileJ = abstractC1745f.J(file);
            v60.AbstractC1745f.a aVarR = abstractC1745f.r(fileJ);
            this.d = aVarR;
            this.c = cVar.a(fileJ, aVarR);
        }

        public b(java.io.File file, v60.AbstractC1745f abstractC1745f, v60.AbstractC1745f.a aVar, t60.C1598d.c cVar) {
            this.e = abstractC1745f;
            this.d = aVar;
            this.c = cVar.a(abstractC1745f.J(file), aVar);
        }
    }

    /* renamed from: t60.d$c */
    public interface c {
        e60.AbstractC0773A a(java.io.File file, v60.AbstractC1745f.a aVar);
    }

    /* renamed from: t60.d$d, reason: collision with other inner class name */
    public static class C0172d implements t60.C1598d.c {
        public static final t60.C1598d.C0172d a = new t60.C1598d.C0172d();

        @Override // t60.C1598d.c
        public e60.AbstractC0773A a(java.io.File file, v60.AbstractC1745f.a aVar) {
            return aVar.k() ? e60.AbstractC0773A.k : aVar.h() ? e60.AbstractC0773A.j : aVar.i() ? e60.AbstractC0773A.m : e60.AbstractC0773A.l;
        }
    }

    public C1598d(e60.n0 n0Var) {
        this(n0Var, ((t60.k) n0Var.z().l(t60.k.h)).g() ? t60.C1598d.C0172d.a : t60.C1598d.a.a);
    }

    @Override // t60.AbstractC1603i
    public java.lang.String G0(t60.AbstractC1603i.a aVar) throws java.io.IOException {
        return this.I.N(O0());
    }

    public t60.AbstractC1595a L0() {
        return new t60.C1598d(this, ((t60.C1598d.b) T()).h(), this.I, this.J);
    }

    public final t60.AbstractC1603i.a[] M0() {
        return this.I.H(this.H, this.J);
    }

    public java.io.File N0() {
        return this.H;
    }

    public java.io.File O0() {
        return ((t60.C1598d.b) T()).h();
    }

    @Override // t60.AbstractC1595a
    public t60.AbstractC1595a d(e60.V v) throws java.io.IOException {
        return (!K0() && v0() && Y() == null) ? new t60.C1597c(this) : L0();
    }

    @Override // t60.AbstractC1603i
    public byte[] p0(t60.AbstractC1603i.a aVar) {
        return o0(N0(), aVar);
    }

    public C1598d(e60.n0 n0Var, t60.C1598d.c cVar) {
        this(n0Var.I0(), n0Var.P(), (t60.k) n0Var.z().l(t60.k.h), cVar);
        r0(n0Var);
    }

    public C1598d(java.io.File file, v60.AbstractC1745f abstractC1745f, t60.k kVar) {
        this(file, abstractC1745f, kVar, t60.C1598d.a.a);
    }

    public C1598d(java.io.File file, v60.AbstractC1745f abstractC1745f, t60.k kVar, t60.C1598d.c cVar) throws java.nio.charset.CharacterCodingException {
        super(kVar);
        this.H = file;
        this.I = abstractC1745f;
        this.J = cVar;
        q0(M0());
    }

    public C1598d(t60.C1598d c1598d, java.io.File file, v60.AbstractC1745f abstractC1745f) {
        this(c1598d, file, abstractC1745f, c1598d.J);
    }

    public C1598d(t60.AbstractC1603i abstractC1603i, java.io.File file, v60.AbstractC1745f abstractC1745f, t60.C1598d.c cVar) throws java.nio.charset.CharacterCodingException {
        super(abstractC1603i);
        this.H = file;
        this.I = abstractC1745f;
        this.J = cVar;
        q0(M0());
    }
}

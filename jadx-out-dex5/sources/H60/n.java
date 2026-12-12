package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n extends H60.p {
    public java.lang.Object e;

    @Override // H60.p
    public boolean D(java.lang.String str) {
        r0();
        return super.D(str);
    }

    @Override // H60.p
    public final boolean E() {
        return this.e instanceof H60.b;
    }

    @Override // H60.p
    public H60.p Y(java.lang.String str) {
        r0();
        return super.Y(str);
    }

    @Override // H60.p
    public java.lang.String b(java.lang.String str) {
        r0();
        return super.b(str);
    }

    @Override // H60.p
    public H60.p h(java.lang.String str, java.lang.String str2) {
        if (E() || !str.equals(M())) {
            r0();
            super.h(str, str2);
        } else {
            this.e = str2;
        }
        return this;
    }

    @Override // H60.p
    public java.lang.String i(java.lang.String str) {
        return !E() ? M().equals(str) ? (java.lang.String) this.e : "" : super.i(str);
    }

    @Override // H60.p
    public final H60.b j() {
        r0();
        return (H60.b) this.e;
    }

    @Override // H60.p
    public java.lang.String l() {
        return F() ? T().l() : "";
    }

    public java.lang.String o0() {
        return i(M());
    }

    @Override // H60.p
    public int p() {
        return 0;
    }

    public void p0(java.lang.String str) {
        h(M(), str);
    }

    @Override // H60.p
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public H60.n v(H60.p pVar) {
        H60.n nVar = (H60.n) super.v(pVar);
        if (E()) {
            nVar.e = ((H60.b) this.e).clone();
        }
        return nVar;
    }

    public final void r0() {
        if (E()) {
            return;
        }
        java.lang.Object obj = this.e;
        H60.b bVar = new H60.b();
        this.e = bVar;
        if (obj != null) {
            bVar.L(M(), (java.lang.String) obj);
        }
    }

    @Override // H60.p
    public void w(java.lang.String str) {
    }

    @Override // H60.p
    public H60.p x() {
        return this;
    }

    @Override // H60.p
    public java.util.List<H60.p> y() {
        return H60.p.c;
    }
}

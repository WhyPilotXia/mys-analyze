package S50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends n60.k {
    public final e60.InterfaceC0794j.b f;

    public a(e60.InterfaceC0794j.b bVar) {
        this.f = bVar;
    }

    @Override // n60.k
    /* renamed from: a */
    public final n60.k clone() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // n60.k
    public final boolean b(m60.O o, m60.F f) {
        if (!this.f.o(f)) {
            e60.InterfaceC0794j.a aVarB = this.f.I0().b(f);
            if (aVarB == null) {
                this.f.X(f, 1);
                return true;
            }
            this.f.a(aVarB);
        }
        for (m60.F f2 : f.v1()) {
            f2.Q0(m60.H.e);
        }
        return false;
    }

    @Override // n60.k
    public final boolean d() {
        return false;
    }
}

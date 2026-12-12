package S50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends n60.k {
    public final e60.AbstractC0782b f;
    public final e60.InterfaceC0794j.a g;
    public final e60.InterfaceC0794j.b h;

    public b(e60.AbstractC0782b abstractC0782b, e60.InterfaceC0794j.a aVar, e60.InterfaceC0794j.b bVar) {
        this.f = abstractC0782b;
        this.g = aVar;
        this.h = bVar;
    }

    @Override // n60.k
    /* renamed from: a */
    public final n60.k clone() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // n60.k
    public final boolean b(m60.O o, m60.F f) {
        if (!this.h.o(f)) {
            e60.InterfaceC0794j.a aVarB = this.h.I0().b(f);
            if (aVarB != null) {
                this.h.a(aVarB);
            } else {
                if (!this.f.w(f)) {
                    this.h.X(f, 1);
                    return true;
                }
                this.h.a(this.g);
            }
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

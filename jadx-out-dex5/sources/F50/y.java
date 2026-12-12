package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class y<S extends F50.t> extends F50.u<F50.x<S>> {
    public final F50.u<? super S> a;

    public y(F50.u<? super S> uVar) {
        this.a = uVar;
    }

    @Override // F50.u
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(F50.x<S> xVar, int i, F50.x<S> xVar2, int i2) {
        return this.a.a(xVar.a, i + xVar.b, xVar2.a, i2 + xVar2.b);
    }

    @Override // F50.u
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int b(F50.x<S> xVar, int i) {
        return this.a.b(xVar.a, i + xVar.b);
    }
}

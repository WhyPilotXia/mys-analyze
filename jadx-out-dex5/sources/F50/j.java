package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j<S extends F50.t> extends F50.u<F50.i<S>> {
    public final F50.u<? super S> a;

    public j(F50.u<? super S> uVar) {
        this.a = uVar;
    }

    @Override // F50.u
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(F50.i<S> iVar, int i, F50.i<S> iVar2, int i2) {
        return iVar.b[i] == iVar2.b[i2] && this.a.a(iVar.a, i, iVar2.a, i2);
    }

    @Override // F50.u
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int b(F50.i<S> iVar, int i) {
        return iVar.b[i];
    }
}

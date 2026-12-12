package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i0 extends B50.C<java.util.Collection<m60.F>> {
    public i0(e60.n0 n0Var) {
        super(n0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<m60.F> call() throws C50.AbstractC0228i {
        a();
        try {
            if (this.a.g(e60.C0805v.H) == null) {
                return java.util.Collections.emptyList();
            }
            B50.U u = new B50.U(this.a);
            u.f(e60.C0805v.H);
            java.util.Collection<e60.k0> collectionCall = u.call();
            if (collectionCall.isEmpty()) {
                return java.util.Collections.emptyList();
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(collectionCall.size());
            ?? r2 = 0;
            r2 = 0;
            r2 = 0;
            r2 = 0;
            try {
                m60.O o = new m60.O(this.a);
                try {
                    for (e60.k0 k0Var : collectionCall) {
                        try {
                            arrayList.add(o.D2(k0Var.d()));
                        } catch (java.io.IOException e) {
                            r2 = java.text.MessageFormat.format(P50.a.d().P0, k0Var.d());
                            throw new C50.p(r2, e);
                        }
                    }
                    return arrayList;
                } finally {
                    o.close();
                }
            } finally {
            }
        } catch (java.io.IOException e2) {
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().M0, e60.C0805v.H), e2);
        }
    }
}

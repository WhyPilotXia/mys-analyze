package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class W extends B50.C<java.util.List<org.eclipse.jgit.transport.W0>> {
    public W(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.List<org.eclipse.jgit.transport.W0> call() throws C50.AbstractC0228i {
        a();
        try {
            return org.eclipse.jgit.transport.W0.e(this.a.z());
        } catch (java.net.URISyntaxException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }
}

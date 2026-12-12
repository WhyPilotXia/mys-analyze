package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U extends B50.C<java.util.Collection<e60.k0>> {
    public java.lang.String c;

    public U(e60.n0 n0Var) {
        super(n0Var);
        this.c = "HEAD";
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<e60.k0> call() throws C50.AbstractC0228i {
        a();
        try {
            e60.l0 l0VarO0 = this.a.o0(this.c);
            if (l0VarO0 != null) {
                return l0VarO0.d();
            }
            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, this.c));
        } catch (java.io.IOException e) {
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().M0, this.c), e);
        }
    }

    public B50.U f(java.lang.String str) {
        a();
        this.c = str;
        return this;
    }
}

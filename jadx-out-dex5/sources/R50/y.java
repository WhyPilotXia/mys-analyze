package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class y {
    public final R50.d a;
    public final R50.n b;
    public R50.n c;
    public java.util.List<org.eclipse.jgit.transport.M0> d;

    public y(R50.d dVar, R50.n nVar) {
        this.a = dVar;
        this.b = nVar;
    }

    public R50.h a() {
        return this.a.h();
    }

    public void b(e60.AbstractC0782b abstractC0782b) {
        this.c = this.b.U0(abstractC0782b);
        this.a.r(this);
    }

    public abstract void c() throws java.io.IOException;

    public abstract void d();
}

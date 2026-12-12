package m40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements R30.e {
    public final m40.t a;
    public final boolean b;

    public p(m40.t tVar, boolean z) {
        this.a = tVar;
        this.b = z;
    }

    @Override // R30.e
    public R30.d a(w40.i iVar) {
        return new m40.o(this.a, this.b);
    }

    public m40.t b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public p(m40.t tVar) {
        this(tVar, false);
    }

    public p() {
        this(null, false);
    }
}

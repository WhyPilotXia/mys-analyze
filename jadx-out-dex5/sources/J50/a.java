package J50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a implements J50.e {
    public java.util.List<J50.e> a = null;
    public final boolean b;

    public a(boolean z) {
        this.b = z;
    }

    @Override // J50.e
    public java.util.List<J50.e> a(char c) {
        return c(c) ? this.a : J50.c.d;
    }

    public boolean b() {
        return this.b;
    }

    public abstract boolean c(char c);

    public final void d(java.util.List<J50.e> list) {
        if (this.a != null) {
            throw new java.lang.IllegalStateException(P50.a.d().g9);
        }
        this.a = list;
    }
}

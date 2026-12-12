package I50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i<T extends I50.j> {
    public e60.n0 a;

    public abstract void a(T t);

    public abstract java.lang.Class<T> b();

    public e60.n0 c() {
        return this.a;
    }

    public void d(e60.n0 n0Var) {
        if (this.a == null) {
            this.a = n0Var;
        }
    }

    public java.lang.String toString() {
        java.lang.String simpleName = getClass().getSimpleName();
        if (this.a == null) {
            return simpleName;
        }
        return simpleName + "[" + this.a + "]";
    }
}

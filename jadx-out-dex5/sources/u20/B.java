package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class B {
    public static final U20.B[] b = new U20.B[0];
    public boolean a;

    public abstract void a(java.io.DataOutputStream dataOutputStream) throws java.io.IOException;

    public U20.B[] b() {
        return b;
    }

    public int c() {
        return super.hashCode();
    }

    public void d(U20.z zVar) {
        this.a = true;
    }

    public final void e(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        if (!this.a) {
            throw new java.lang.IllegalStateException("Entry has not been resolved");
        }
        a(dataOutputStream);
    }

    public abstract boolean equals(java.lang.Object obj);

    public abstract int hashCode();

    public abstract java.lang.String toString();
}

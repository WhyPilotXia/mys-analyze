package A20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements A20.i {
    public final boolean a;
    public final java.util.List<A20.h> b;

    public f(byte[] bArr) throws java.io.IOException {
        this.b = new java.util.ArrayList(A20.k.z(bArr, 0, 21));
        this.a = A20.k.n(bArr, 504);
    }

    public java.util.List<A20.h> a() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }
}

package U50;

/* renamed from: U50.v0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0419v0 extends U50.AbstractC0417u0 {
    public C0419v0(java.io.OutputStream outputStream) {
        super(outputStream);
    }

    public static boolean i(org.eclipse.jgit.transport.C1320c0 c1320c0) {
        return (c1320c0.S0() >>> 1) < 2147483647L;
    }

    @Override // U50.AbstractC0417u0
    public void g() throws java.io.IOException {
        f();
        for (org.eclipse.jgit.transport.C1320c0 c1320c0 : this.c) {
            if (!i(c1320c0)) {
                throw new java.io.IOException(P50.a.d().R8);
            }
            v60.I.k(this.b, 0, (int) c1320c0.S0());
            c1320c0.n(this.b, 4);
            this.a.write(this.b);
        }
        e();
    }
}

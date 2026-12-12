package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G extends U20.AbstractC0360c {
    public static U20.v i;
    public int e;
    public int f;
    public final U20.C0363f g;
    public final U20.C0375s h;

    public G(U20.C0363f c0363f, U20.C0375s c0375s) {
        super(i);
        this.g = c0363f;
        this.h = c0375s;
    }

    public static void l(U20.v vVar) {
        i = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        U20.C0375s c0375s = this.h;
        return c0375s != null ? new U20.B[]{i, this.g, c0375s} : new U20.B[]{i, this.g};
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
        this.g.d(zVar);
        this.e = zVar.i(this.g);
        U20.C0375s c0375s = this.h;
        if (c0375s == null) {
            this.f = 0;
        } else {
            c0375s.d(zVar);
            this.f = zVar.i(this.h);
        }
    }

    @Override // U20.AbstractC0360c
    public int g() {
        return 4;
    }

    @Override // U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e);
        dataOutputStream.writeShort(this.f);
    }

    @Override // U20.B
    public java.lang.String toString() {
        return T20.c.B;
    }
}

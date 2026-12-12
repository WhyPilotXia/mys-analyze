package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H {
    public final int a;
    public final int b;
    public final int c;
    public final U20.C0363f d;
    public int e;
    public int f;
    public int g;
    public int h;

    public H(int i, int i2, int i3, U20.C0363f c0363f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = c0363f;
    }

    public U20.C0363f a() {
        return this.d;
    }

    public void b(java.util.List list) {
        this.e = ((java.lang.Integer) list.get(this.a)).intValue();
        int i = this.a + this.b;
        this.f = ((java.lang.Integer) list.get(i)).intValue();
        this.g = ((java.lang.Integer) list.get(i + this.c)).intValue();
    }

    public void c(U20.z zVar) {
        U20.C0363f c0363f = this.d;
        if (c0363f == null) {
            this.h = 0;
        } else {
            c0363f.d(zVar);
            this.h = zVar.i(this.d);
        }
    }

    public void d(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.e);
        dataOutputStream.writeShort(this.f);
        dataOutputStream.writeShort(this.g);
        dataOutputStream.writeShort(this.h);
    }
}

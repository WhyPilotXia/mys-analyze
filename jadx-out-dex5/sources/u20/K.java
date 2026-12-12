package U20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K extends U20.AbstractC0361d {
    public static U20.v i;
    public final int f;
    public final int[] g;
    public final int[] h;

    public K(int i2, int[] iArr, int[] iArr2) {
        super(i);
        this.f = i2;
        this.g = iArr;
        this.h = iArr2;
    }

    public static void n(U20.v vVar) {
        i = vVar;
    }

    @Override // U20.AbstractC0360c, U20.B
    public U20.B[] b() {
        return new U20.B[]{f()};
    }

    @Override // U20.AbstractC0360c, U20.B
    public void d(U20.z zVar) {
        super.d(zVar);
    }

    @Override // U20.AbstractC0360c, U20.B
    public boolean equals(java.lang.Object obj) {
        return this == obj;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public int g() {
        return (this.f * 4) + 2;
    }

    @Override // U20.AbstractC0361d, U20.AbstractC0360c
    public void k(java.io.DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.f);
        for (int i2 = 0; i2 < this.f; i2++) {
            dataOutputStream.writeShort(this.g[i2]);
            dataOutputStream.writeShort(this.h[i2]);
        }
    }

    @Override // U20.AbstractC0361d
    public int[] l() {
        return this.g;
    }

    @Override // U20.AbstractC0361d, U20.B
    public java.lang.String toString() {
        return "LineNumberTable: " + this.f + " lines";
    }
}

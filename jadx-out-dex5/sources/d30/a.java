package D30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class a {
    public final int a;
    public final int[] b;
    public final int c;
    public final int d;
    public final int e;

    public a(int i, int[] iArr, int i2, int i3, int i4) {
        this.a = i;
        this.b = iArr;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public int a(int i) {
        return this.b[i];
    }

    public abstract void b(b30.j jVar, int[] iArr, int i, int i2) throws Z20.h, java.io.IOException;
}

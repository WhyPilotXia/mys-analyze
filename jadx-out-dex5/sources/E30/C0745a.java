package e30;

/* renamed from: e30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0745a extends java.io.InputStream {
    public final e30.C0746b a;
    public final int b;

    public C0745a(e30.C0746b c0746b, int i) {
        this.a = c0746b;
        this.b = i;
    }

    public int a(int i) throws java.io.IOException {
        int iC = this.a.c(i);
        int i2 = this.b;
        return i < i2 ? iC << (i2 - i) : i > i2 ? iC >> (i - i2) : iC;
    }

    public int[] b(int i, int i2) throws java.io.IOException {
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = a(i);
        }
        return iArr;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        return a(8);
    }
}

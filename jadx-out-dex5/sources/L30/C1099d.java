package l30;

/* renamed from: l30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1099d {
    public final int[] a;
    public int b = 0;
    public int c;
    public int d;

    public C1099d(int[] iArr) {
        this.a = java.util.Arrays.copyOf(iArr, iArr.length);
    }

    public boolean a() {
        return this.b < this.a.length;
    }

    public int b() throws Z20.h {
        if (this.c == 0) {
            int iC = c();
            this.d = iC;
            if (iC < 0) {
                throw new Z20.h("Premature End of File");
            }
            this.c = 8;
            if (iC == 255) {
                int iC2 = c();
                if (iC2 < 0) {
                    throw new Z20.h("Premature End of File");
                }
                if (iC2 != 0) {
                    if (iC2 == 220) {
                        throw new Z20.h("DNL not yet supported");
                    }
                    throw new Z20.h("Invalid marker found in entropy data: 0xFF " + java.lang.Integer.toHexString(iC2));
                }
            }
        }
        int i = this.d;
        int i2 = (i >> 7) & 1;
        this.c--;
        this.d = i << 1;
        return i2;
    }

    public int c() {
        if (!a()) {
            throw new java.lang.IllegalStateException("This stream hasn't any other value, all values were already read.");
        }
        int[] iArr = this.a;
        int i = this.b;
        int i2 = iArr[i];
        this.b = i + 1;
        return i2;
    }
}

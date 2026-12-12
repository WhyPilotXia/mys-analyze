package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public final int[] a;
    public final long[] b;
    public final int[] c;
    public final int d;
    public int e;

    public i(byte[] bArr, int i) {
        int i2 = i - (i % 16);
        int i3 = i2 / 16;
        if (i3 < 1) {
            this.a = new int[0];
            this.d = 0;
            this.b = new long[0];
            this.c = new int[0];
            return;
        }
        int[] iArr = new int[b(i3)];
        this.a = iArr;
        this.d = iArr.length - 1;
        long[] jArr = new long[i3 + 1];
        this.b = jArr;
        this.c = new int[jArr.length];
        a(bArr, i2);
    }

    public static int b(int i) {
        int iNumberOfLeadingZeros = 1 << (31 - java.lang.Integer.numberOfLeadingZeros(i));
        return iNumberOfLeadingZeros < i ? iNumberOfLeadingZeros << 1 : iNumberOfLeadingZeros;
    }

    public final void a(byte[] bArr, int i) {
        int i2 = i - 16;
        int i3 = 0;
        while (true) {
            int i4 = W50.h.i(bArr, i2);
            int i5 = this.d & i4;
            int[] iArr = this.a;
            int i6 = iArr[i5];
            if (i6 == 0 || i3 != i4) {
                int i7 = this.e + 1;
                this.e = i7;
                this.b[i7] = (i4 << 32) | i2;
                this.c[i7] = i6;
                iArr[i5] = i7;
            } else {
                this.b[i6] = (i4 << 32) | i2;
            }
            i2 -= 16;
            if (i2 < 0) {
                return;
            } else {
                i3 = i4;
            }
        }
    }
}

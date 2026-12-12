package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q implements M30.n {
    public final int[] a;

    public q(int[] iArr) {
        this.a = iArr;
    }

    @Override // M30.n
    public int a(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                return -1;
            }
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
    }

    @Override // M30.n
    public int getEntry(int i) {
        return this.a[i];
    }

    @Override // M30.n
    public int length() {
        return this.a.length;
    }
}

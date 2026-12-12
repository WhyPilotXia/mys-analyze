package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {
    public int[] a = new int[64];
    public int b;

    public boolean a(int i) {
        int[] iArr;
        int i2 = this.b;
        if (i2 == 0) {
            this.a[0] = i;
            this.b = 1;
            return true;
        }
        int i3 = 0;
        do {
            int i4 = (i3 + i2) >>> 1;
            iArr = this.a;
            int i5 = iArr[i4];
            if (i < i5) {
                i2 = i4;
            } else {
                if (i == i5) {
                    return false;
                }
                i3 = i4 + 1;
            }
        } while (i3 < i2);
        int i6 = this.b;
        if (i6 == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            java.lang.System.arraycopy(iArr, 0, iArr2, 0, i6);
            this.a = iArr2;
        }
        int i7 = this.b;
        if (i3 < i7) {
            int[] iArr3 = this.a;
            java.lang.System.arraycopy(iArr3, i3, iArr3, i3 + 1, i7 - i3);
        }
        this.a[i3] = i;
        this.b++;
        return true;
    }
}

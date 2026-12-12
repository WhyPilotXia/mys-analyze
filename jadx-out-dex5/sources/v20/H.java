package V20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class H extends V20.AbstractC0428a {
    public H(int i, java.lang.String str) {
        super(i, str);
    }

    public void n(int i, int i2, int[] iArr) {
        if (i2 < 0) {
            throw new java.lang.Error("Trying to rewrite " + this + " but there is no room for 4 bytes");
        }
        int i3 = i2 + 1;
        if (i3 <= iArr.length) {
            iArr[i2] = (65280 & i) >> 8;
            iArr[i3] = i & 255;
            return;
        }
        throw new java.lang.Error("Trying to rewrite " + this + " with an int at position " + i2 + " but this won't fit in the rewrite array");
    }

    public void o(int i, int i2, int[] iArr) {
        if (i2 < 0) {
            throw new java.lang.Error("Trying to rewrite " + this + " but there is no room for 4 bytes");
        }
        int i3 = i2 + 3;
        if (i3 <= iArr.length) {
            iArr[i2] = ((-16777216) & i) >> 24;
            iArr[i2 + 1] = (16711680 & i) >> 16;
            iArr[i2 + 2] = (65280 & i) >> 8;
            iArr[i3] = i & 255;
            return;
        }
        throw new java.lang.Error("Trying to rewrite " + this + " with an int at position " + i2 + " but this won't fit in the rewrite array");
    }

    public void p(int i, int[] iArr) {
        int i2 = 0;
        while (true) {
            if (i2 >= iArr.length - 3) {
                i2 = -1;
                break;
            } else if (iArr[i2] == -1 && iArr[i2 + 1] == -1 && iArr[i2 + 2] == -1 && iArr[i2 + 3] == -1) {
                break;
            } else {
                i2++;
            }
        }
        o(i, i2, iArr);
    }
}

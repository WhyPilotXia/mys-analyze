package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P {
    public final java.lang.String a;
    public final byte[] b;

    public P(java.lang.String str) {
        if (str.length() == 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().E0);
        }
        this.a = str;
        byte[] bArrB = e60.C0805v.b(str);
        this.b = new byte[bArrB.length];
        for (int i = 0; i < bArrB.length; i++) {
            this.b[i] = a(bArrB[i]);
        }
    }

    public static final byte a(byte b) {
        return (byte) v60.e0.k((char) (b & v60.C1740a.b));
    }

    public static final boolean c(byte b, byte b2) {
        return (b == b2 || b == a(b2)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        r3 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b(v60.M m) {
        byte[] bArr = this.b;
        int length = bArr.length;
        byte b = bArr[0];
        byte[] bArr2 = m.a;
        int i = m.b;
        int i2 = m.c - length;
        while (i <= i2) {
            int i3 = 1;
            if (c(b, bArr2[i])) {
                do {
                    i++;
                    if (i > i2) {
                        break;
                    }
                } while (c(b, bArr2[i]));
                if (i > i2) {
                    return -1;
                }
            }
            int i4 = i + 1;
            int i5 = i4;
            while (i3 < length) {
                if (c(this.b[i3], bArr2[i5])) {
                    break;
                }
                i3++;
                i5++;
            }
            return i;
        }
        return -1;
    }

    public java.lang.String d() {
        return this.a;
    }

    public java.lang.String toString() {
        return d();
    }
}

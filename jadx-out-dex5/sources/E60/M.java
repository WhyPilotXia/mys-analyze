package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M extends e60.AbstractC0782b implements java.io.Serializable {
    public static final long h = 1;
    public static final e60.M i;
    public static final java.lang.String j;

    static {
        e60.M m = new e60.M(0, 0, 0, 0, 0);
        i = m;
        j = m.Q();
    }

    public M(int i2, int i3, int i4, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
    }

    public static final e60.M H0(int[] iArr) {
        return I0(iArr, 0);
    }

    public static final e60.M I0(int[] iArr, int i2) {
        return new e60.M(iArr[i2], iArr[i2 + 1], iArr[i2 + 2], iArr[i2 + 3], iArr[i2 + 4]);
    }

    public static e60.M J0(java.lang.String str) {
        if (str.length() == 40) {
            return m0(e60.C0805v.d(str), 0);
        }
        throw new H50.C0256q(str);
    }

    public static final e60.M K0(byte[] bArr, int i2) {
        return m0(bArr, i2);
    }

    public static final boolean L0(@A50.b java.lang.String str) {
        if (str == null || str.length() != 40) {
            return false;
        }
        for (int i2 = 0; i2 < 40; i2++) {
            try {
                v60.O.E((byte) str.charAt(i2));
            } catch (java.lang.ArrayIndexOutOfBoundsException unused) {
                return false;
            }
        }
        return true;
    }

    public static final java.lang.String N0(e60.M m) {
        return m != null ? m.Q() : j;
    }

    public static final e60.M P0() {
        return i;
    }

    public static boolean l0(byte[] bArr, int i2, byte[] bArr2, int i3) {
        return bArr[i2] == bArr2[i3] && bArr[i2 + 1] == bArr2[i3 + 1] && bArr[i2 + 2] == bArr2[i3 + 2] && bArr[i2 + 3] == bArr2[i3 + 3] && bArr[i2 + 4] == bArr2[i3 + 4] && bArr[i2 + 5] == bArr2[i3 + 5] && bArr[i2 + 6] == bArr2[i3 + 6] && bArr[i2 + 7] == bArr2[i3 + 7] && bArr[i2 + 8] == bArr2[i3 + 8] && bArr[i2 + 9] == bArr2[i3 + 9] && bArr[i2 + 10] == bArr2[i3 + 10] && bArr[i2 + 11] == bArr2[i3 + 11] && bArr[i2 + 12] == bArr2[i3 + 12] && bArr[i2 + 13] == bArr2[i3 + 13] && bArr[i2 + 14] == bArr2[i3 + 14] && bArr[i2 + 15] == bArr2[i3 + 15] && bArr[i2 + 16] == bArr2[i3 + 16] && bArr[i2 + 17] == bArr2[i3 + 17] && bArr[i2 + 18] == bArr2[i3 + 18] && bArr[i2 + 19] == bArr2[i3 + 19];
    }

    public static final e60.M m0(byte[] bArr, int i2) {
        try {
            return new e60.M(v60.O.D(bArr, i2), v60.O.D(bArr, i2 + 8), v60.O.D(bArr, i2 + 16), v60.O.D(bArr, i2 + 24), v60.O.D(bArr, i2 + 32));
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            H50.C0256q c0256q = new H50.C0256q(bArr, i2, 40);
            c0256q.initCause(e);
            throw c0256q;
        }
    }

    public static final e60.M v0(byte[] bArr) {
        return w0(bArr, 0);
    }

    public static final e60.M w0(byte[] bArr, int i2) {
        return new e60.M(v60.I.c(bArr, i2), v60.I.c(bArr, i2 + 4), v60.I.c(bArr, i2 + 8), v60.I.c(bArr, i2 + 12), v60.I.c(bArr, i2 + 16));
    }

    public final void M0(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        this.a = objectInputStream.readInt();
        this.b = objectInputStream.readInt();
        this.c = objectInputStream.readInt();
        this.d = objectInputStream.readInt();
        this.e = objectInputStream.readInt();
    }

    public final void O0(java.io.ObjectOutputStream objectOutputStream) throws java.io.IOException {
        objectOutputStream.writeInt(this.a);
        objectOutputStream.writeInt(this.b);
        objectOutputStream.writeInt(this.c);
        objectOutputStream.writeInt(this.d);
        objectOutputStream.writeInt(this.e);
    }

    @Override // e60.AbstractC0782b
    public e60.M a0() {
        return this;
    }

    public M(e60.AbstractC0782b abstractC0782b) {
        this.a = abstractC0782b.a;
        this.b = abstractC0782b.b;
        this.c = abstractC0782b.c;
        this.d = abstractC0782b.d;
        this.e = abstractC0782b.e;
    }
}

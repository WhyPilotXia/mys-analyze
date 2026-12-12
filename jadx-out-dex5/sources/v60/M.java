package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class M implements java.lang.CharSequence {
    public static final v60.M d = new v60.M(null, 0, 0);
    public final byte[] a;
    public final int b;
    public final int c;

    public M(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return (char) (this.a[this.b + i] & v60.C1740a.b);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.c - this.b;
    }

    @Override // java.lang.CharSequence
    public java.lang.CharSequence subSequence(int i, int i2) {
        byte[] bArr = this.a;
        int i3 = this.b;
        return new v60.M(bArr, i + i3, i3 + i2);
    }

    @Override // java.lang.CharSequence
    public java.lang.String toString() {
        int length = length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(charAt(i));
        }
        return sb.toString();
    }
}

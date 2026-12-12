package b30;

/* renamed from: b30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0520b {
    public final byte[] a;

    public C0520b(byte[] bArr) {
        this.a = (byte[]) bArr.clone();
    }

    public boolean a(byte[] bArr) {
        return java.util.Arrays.equals(this.a, bArr);
    }

    public boolean b(byte[] bArr, int i, int i2) {
        if (this.a.length != i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.a[i3] != bArr[i + i3]) {
                return false;
            }
        }
        return true;
    }

    public byte c(int i) {
        return this.a[i];
    }

    public int d() {
        return this.a.length;
    }

    public byte[] e() {
        return (byte[]) this.a.clone();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != null && (obj instanceof b30.C0520b)) {
            return a(((b30.C0520b) obj).a);
        }
        return false;
    }

    public void f(java.io.OutputStream outputStream) throws java.io.IOException {
        for (byte b : this.a) {
            outputStream.write(b);
        }
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(this.a);
    }
}

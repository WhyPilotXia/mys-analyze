package n30;

/* renamed from: n30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1174a {
    public final int a;
    public final byte[] b;
    public final byte[] c;

    public C1174a(int i, byte[] bArr, byte[] bArr2) {
        java.util.Objects.requireNonNull(bArr, "Block name bytes must not be null.");
        this.c = bArr2;
        this.b = bArr;
        this.a = i;
    }

    public byte[] a() {
        return (byte[]) this.c.clone();
    }

    public byte[] b() {
        return (byte[]) this.b.clone();
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.a == 1028;
    }
}

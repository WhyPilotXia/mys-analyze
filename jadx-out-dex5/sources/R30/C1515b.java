package r30;

/* renamed from: r30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1515b extends r30.C1514a {
    public final int l;

    public C1515b(int i, int i2, int i3, byte[] bArr) throws java.io.IOException {
        super(i, i2, i3, bArr);
        this.l = b30.C0522d.o("Gamma", new java.io.ByteArrayInputStream(bArr), "Not a Valid Png File: gAMA Corrupt", j());
    }

    public double r() {
        return 1.0d / (this.l / 100000.0d);
    }
}

package c30;

/* renamed from: c30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0543b extends c30.AbstractC0542a {
    public final byte[] b;

    public C0543b(java.lang.String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    @Override // c30.AbstractC0542a
    public byte[] a() throws java.io.IOException {
        return this.b;
    }

    @Override // c30.AbstractC0542a
    public byte[] c(long j, int i) throws java.io.IOException {
        int i2;
        int i3 = (int) j;
        if (i3 >= 0 && i >= 0 && (i2 = i3 + i) >= 0) {
            byte[] bArr = this.b;
            if (i2 <= bArr.length) {
                byte[] bArr2 = new byte[i];
                java.lang.System.arraycopy(bArr, i3, bArr2, 0, i);
                return bArr2;
            }
        }
        throw new java.io.IOException("Could not read block (block start: " + i3 + ", block length: " + i + ", data length: " + this.b.length + ").");
    }

    @Override // c30.AbstractC0542a
    public java.lang.String d() {
        return this.b.length + " byte array";
    }

    @Override // c30.AbstractC0542a
    public java.io.InputStream f() {
        return new java.io.ByteArrayInputStream(this.b);
    }

    @Override // c30.AbstractC0542a
    public long h() {
        return this.b.length;
    }

    public C0543b(byte[] bArr) {
        this(null, bArr);
    }
}

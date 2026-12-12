package i40;

@Q30.c
/* renamed from: i40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1016d extends i40.AbstractC1013a implements java.lang.Cloneable {

    @java.lang.Deprecated
    public final byte[] d;
    public final byte[] e;
    public final int f;
    public final int g;

    public C1016d(byte[] bArr, i40.C1019g c1019g) {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Source byte array may not be null");
        }
        this.d = bArr;
        this.e = bArr;
        this.f = 0;
        this.g = bArr.length;
        if (c1019g != null) {
            j(c1019g.toString());
        }
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.g;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return false;
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() {
        return new java.io.ByteArrayInputStream(this.e, this.f, this.g);
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return true;
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        outputStream.write(this.e, this.f, this.g);
        outputStream.flush();
    }

    public C1016d(byte[] bArr, int i, int i2, i40.C1019g c1019g) {
        int i3;
        if (bArr != null) {
            if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) >= 0 && i3 <= bArr.length) {
                this.d = bArr;
                this.e = bArr;
                this.f = i;
                this.g = i2;
                if (c1019g != null) {
                    j(c1019g.toString());
                    return;
                }
                return;
            }
            throw new java.lang.IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
        }
        throw new java.lang.IllegalArgumentException("Source byte array may not be null");
    }

    public C1016d(byte[] bArr) {
        this(bArr, null);
    }

    public C1016d(byte[] bArr, int i, int i2) {
        this(bArr, i, i2, null);
    }
}

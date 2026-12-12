package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O0 implements java.io.DataOutput {
    public final java.io.OutputStream a;
    public final byte[] b = new byte[8];

    public O0(java.io.OutputStream outputStream) {
        this.a = outputStream;
    }

    @Override // java.io.DataOutput
    public void write(int i) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeBoolean(boolean z) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeByte(int i) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeBytes(java.lang.String str) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeChar(int i) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeChars(java.lang.String str) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeDouble(double d) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeFloat(float f) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void writeInt(int i) throws java.io.IOException {
        v60.I.k(this.b, 0, i);
        this.a.write(this.b, 0, 4);
    }

    @Override // java.io.DataOutput
    public void writeLong(long j) throws java.io.IOException {
        v60.I.l(this.b, 0, j);
        this.a.write(this.b, 0, 8);
    }

    @Override // java.io.DataOutput
    public void writeShort(int i) throws java.io.IOException {
        v60.I.i(this.b, 0, i);
        this.a.write(this.b, 0, 2);
    }

    @Override // java.io.DataOutput
    public void writeUTF(java.lang.String str) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void write(byte[] bArr) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataOutput
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }
}

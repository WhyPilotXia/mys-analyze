package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N0 implements java.io.DataInput {
    public final java.io.InputStream a;
    public final byte[] b = new byte[8];

    public N0(java.io.InputStream inputStream) {
        this.a = inputStream;
    }

    public long a() throws java.io.IOException {
        readFully(this.b, 0, 4);
        return v60.I.g(this.b, 0);
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public byte readByte() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public char readChar() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public double readDouble() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public float readFloat() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws java.io.IOException {
        readFully(bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public int readInt() throws java.io.IOException {
        readFully(this.b, 0, 4);
        return v60.I.c(this.b, 0);
    }

    @Override // java.io.DataInput
    public java.lang.String readLine() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public long readLong() throws java.io.IOException {
        readFully(this.b, 0, 8);
        return v60.I.d(this.b, 0);
    }

    @Override // java.io.DataInput
    public short readShort() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public java.lang.String readUTF() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws java.io.IOException {
        v60.A.c(this.a, bArr, i, i2);
    }
}

package i40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends i40.AbstractC1013a {
    public byte[] d;
    public java.io.Serializable e;

    public l(java.io.Serializable serializable, boolean z) throws java.io.IOException {
        if (serializable == null) {
            throw new java.lang.IllegalArgumentException("Source object may not be null");
        }
        if (z) {
            m(serializable);
        } else {
            this.e = serializable;
        }
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        if (this.d == null) {
            return -1L;
        }
        return r0.length;
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return this.d == null;
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.lang.IllegalStateException, java.io.IOException {
        if (this.d == null) {
            m(this.e);
        }
        return new java.io.ByteArrayInputStream(this.d);
    }

    @Override // P30.InterfaceC0313m
    public boolean l() {
        return true;
    }

    public final void m(java.io.Serializable serializable) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.ObjectOutputStream objectOutputStream = new java.io.ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(serializable);
        objectOutputStream.flush();
        this.d = byteArrayOutputStream.toByteArray();
    }

    @Override // P30.InterfaceC0313m
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        if (outputStream == null) {
            throw new java.lang.IllegalArgumentException("Output stream may not be null");
        }
        byte[] bArr = this.d;
        if (bArr != null) {
            outputStream.write(bArr);
            outputStream.flush();
        } else {
            java.io.ObjectOutputStream objectOutputStream = new java.io.ObjectOutputStream(outputStream);
            objectOutputStream.writeObject(this.e);
            objectOutputStream.flush();
        }
    }
}

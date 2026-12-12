package i40;

@Q30.c
/* renamed from: i40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1021i extends i40.AbstractC1013a implements java.lang.Cloneable {
    public final java.io.File d;

    @java.lang.Deprecated
    public C1021i(java.io.File file, java.lang.String str) {
        if (file == null) {
            throw new java.lang.IllegalArgumentException("File may not be null");
        }
        this.d = file;
        j(str);
    }

    @Override // P30.InterfaceC0313m
    public long b() {
        return this.d.length();
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        return super.clone();
    }

    @Override // P30.InterfaceC0313m
    public boolean e() {
        return false;
    }

    @Override // P30.InterfaceC0313m
    public java.io.InputStream getContent() throws java.io.IOException {
        return new java.io.FileInputStream(this.d);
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
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.d);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    outputStream.flush();
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (java.lang.Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public C1021i(java.io.File file, i40.C1019g c1019g) {
        if (file != null) {
            this.d = file;
            if (c1019g != null) {
                j(c1019g.toString());
                return;
            }
            return;
        }
        throw new java.lang.IllegalArgumentException("File may not be null");
    }

    public C1021i(java.io.File file) {
        if (file != null) {
            this.d = file;
            return;
        }
        throw new java.lang.IllegalArgumentException("File may not be null");
    }
}

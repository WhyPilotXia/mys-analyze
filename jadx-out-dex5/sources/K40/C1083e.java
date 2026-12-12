package k40;

/* renamed from: k40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1083e extends k40.AbstractC1079a {
    public final java.io.File d;
    public final java.lang.String e;
    public final java.lang.String f;

    public C1083e(java.io.File file, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        super(str2);
        if (file == null) {
            throw new java.lang.IllegalArgumentException("File may not be null");
        }
        this.d = file;
        if (str != null) {
            this.e = str;
        } else {
            this.e = file.getName();
        }
        this.f = str3;
    }

    @Override // k40.InterfaceC1081c
    public java.lang.String a() {
        return this.e;
    }

    @Override // k40.InterfaceC1082d
    public long b() {
        return this.d.length();
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String c() {
        return this.f;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String e() {
        return "binary";
    }

    public java.io.File g() {
        return this.d;
    }

    public java.io.InputStream h() throws java.io.IOException {
        return new java.io.FileInputStream(this.d);
    }

    @java.lang.Deprecated
    public void i(java.io.OutputStream outputStream, int i) throws java.io.IOException {
        writeTo(outputStream);
    }

    @Override // k40.InterfaceC1081c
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

    public C1083e(java.io.File file, java.lang.String str, java.lang.String str2) {
        this(file, null, str, str2);
    }

    public C1083e(java.io.File file, java.lang.String str) {
        this(file, str, null);
    }

    public C1083e(java.io.File file) {
        this(file, "application/octet-stream");
    }
}

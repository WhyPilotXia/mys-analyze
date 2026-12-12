package X20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements X20.c {
    public final java.io.File a;
    public final java.io.OutputStream b;
    public boolean c;

    public a(java.io.File file) throws java.io.FileNotFoundException {
        this.a = file;
        try {
            this.b = java.nio.file.Files.newOutputStream(file.toPath(), new java.nio.file.OpenOption[0]);
        } catch (java.io.FileNotFoundException e) {
            throw e;
        } catch (java.io.IOException e2) {
            throw new java.lang.RuntimeException(e2);
        }
    }

    @Override // X20.c
    public void L0() throws java.io.IOException {
        if (this.c) {
            return;
        }
        this.b.close();
        this.c = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            L0();
        } finally {
            if (this.a.exists() && !this.a.delete()) {
                this.a.deleteOnExit();
            }
        }
    }

    @Override // X20.c
    public java.io.InputStream getInputStream() throws java.io.IOException {
        return java.nio.file.Files.newInputStream(this.a.toPath(), new java.nio.file.OpenOption[0]);
    }

    @Override // X20.c
    public void t2(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.b.write(bArr, i, i2);
    }
}

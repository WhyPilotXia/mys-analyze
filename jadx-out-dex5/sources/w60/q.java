package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q extends java.io.FileInputStream {
    public q(java.io.File file) throws java.io.FileNotFoundException {
        super(file);
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            super.close();
        } catch (java.io.IOException unused) {
        }
    }
}

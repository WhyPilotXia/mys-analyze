package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends S20.E implements W20.a.d {
    @Override // W20.a.d
    public void f(java.io.InputStream inputStream, java.util.jar.JarOutputStream jarOutputStream) throws java.io.IOException {
        if (inputStream == null || jarOutputStream == null) {
            throw new java.lang.IllegalArgumentException("Must specify both input and output streams");
        }
        h(0.0d);
        try {
            new T20.a(inputStream, jarOutputStream).h();
            h(1.0d);
            inputStream.close();
        } catch (S20.G e) {
            throw new java.io.IOException("Failed to unpack Jar:" + java.lang.String.valueOf(e));
        }
    }

    @Override // W20.a.d
    public void g(java.io.File file, java.util.jar.JarOutputStream jarOutputStream) throws java.io.IOException {
        if (file == null || jarOutputStream == null) {
            throw new java.lang.IllegalArgumentException("Must specify both input and output streams");
        }
        int length = (int) file.length();
        if (length <= 0 || length >= 8192) {
            length = 8192;
        }
        f(new java.io.BufferedInputStream(new java.io.FileInputStream(file), length), jarOutputStream);
    }
}

package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h {
    public java.io.InputStream a;
    public java.io.OutputStream b;

    public h(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
        this.a = inputStream;
        this.b = outputStream;
    }

    public abstract int a() throws java.io.IOException;
}

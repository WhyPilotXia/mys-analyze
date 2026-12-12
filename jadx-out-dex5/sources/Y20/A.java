package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A extends java.io.FilterInputStream {
    public static final int a = 8192;
    public static final byte[] b = new byte[8192];

    public A(java.io.InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        if (j < 0) {
            return 0L;
        }
        return read(b, 0, (int) java.lang.Math.min(j, 8192L));
    }
}

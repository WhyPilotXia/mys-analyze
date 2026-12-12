package c30;

/* renamed from: c30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0544c extends c30.AbstractC0542a {
    public final java.io.File b;

    public C0544c(java.io.File file) {
        super(file.getName());
        this.b = file;
    }

    @Override // c30.AbstractC0542a
    public byte[] a() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.InputStream inputStreamF = f();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamF.read(bArr);
                if (i <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStreamF.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // c30.AbstractC0542a
    public byte[] c(long j, int i) throws java.io.IOException {
        java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(this.b, "r");
        if (j >= 0 && i >= 0) {
            long j2 = i + j;
            if (j2 >= 0) {
                try {
                    if (j2 <= randomAccessFile.length()) {
                        byte[] bArrF = b30.C0522d.f(randomAccessFile, j, i, "Could not read value from file");
                        randomAccessFile.close();
                        return bArrF;
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        throw new java.io.IOException("Could not read block (block start: " + j + ", block length: " + i + ", data length: " + randomAccessFile.length() + ").");
    }

    @Override // c30.AbstractC0542a
    public java.lang.String d() {
        return "File: '" + this.b.getAbsolutePath() + "'";
    }

    @Override // c30.AbstractC0542a
    public java.io.InputStream f() throws java.io.IOException {
        return new java.io.BufferedInputStream(new java.io.FileInputStream(this.b));
    }

    @Override // c30.AbstractC0542a
    public long h() {
        return this.b.length();
    }
}

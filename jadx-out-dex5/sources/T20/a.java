package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public java.io.InputStream a;
    public final java.util.jar.JarOutputStream b;
    public boolean c;
    public int d = 1;
    public java.io.FileOutputStream e;
    public boolean f;
    public boolean g;
    public java.lang.String h;
    public java.lang.String i;

    public a(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        this.h = str;
        this.i = str2;
        this.a = new java.io.FileInputStream(str);
        this.b = new java.util.jar.JarOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(str2)));
    }

    public final boolean a(java.io.InputStream inputStream) throws java.io.IOException {
        inputStream.mark(1);
        int i = inputStream.read();
        inputStream.reset();
        return i != -1;
    }

    public void b(boolean z) {
        this.f = true;
        this.g = z;
    }

    public void c(java.lang.String str) throws java.io.FileNotFoundException {
        this.e = new java.io.FileOutputStream(str);
    }

    public void d(java.lang.String str, boolean z) throws java.io.FileNotFoundException {
        this.e = new java.io.FileOutputStream(str, z);
    }

    public void e(boolean z) {
        if (z) {
            this.d = 0;
        } else if (this.d == 0) {
            this.d = 0;
        }
    }

    public void f(boolean z) {
        this.c = z;
    }

    public void g(boolean z) {
        if (z) {
            this.d = 2;
        } else if (this.d == 2) {
            this.d = 1;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:84|3|(2:5|(1:7)(2:8|9))|12|(1:14)(1:15)|16|(1:18)|93|19|(4:22|(2:24|95)(1:96)|25|20)|94|26|(9:28|(2:29|(4:31|(2:34|32)|97|35)(0))|53|82|54|55|(2:91|57)|58|(3:60|(1:62)|(1:102)(2:65|66))(1:67))(2:36|(10:39|(1:41)(1:42)|43|(1:45)|46|(1:48)|49|(3:98|51|101)(1:100)|99|37))|87|53|82|54|55|(0)|58|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|84|3|(2:5|(1:7)(2:8|9))|12|(1:14)(1:15)|16|(1:18)|93|19|(4:22|(2:24|95)(1:96)|25|20)|94|26|(9:28|(2:29|(4:31|(2:34|32)|97|35)(0))|53|82|54|55|(2:91|57)|58|(3:60|(1:62)|(1:102)(2:65|66))(1:67))(2:36|(10:39|(1:41)(1:42)|43|(1:45)|46|(1:48)|49|(3:98|51|101)(1:100)|99|37))|87|53|82|54|55|(0)|58|(0)(0)|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h() throws S20.G, java.io.IOException {
        java.io.FileOutputStream fileOutputStream;
        this.b.setComment("PACK200");
        try {
            if (!this.a.markSupported()) {
                java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(this.a);
                this.a = bufferedInputStream;
                if (!bufferedInputStream.markSupported()) {
                    throw new java.lang.IllegalStateException();
                }
            }
            this.a.mark(2);
            if (((this.a.read() & 255) | ((this.a.read() & 255) << 8)) == 35615) {
                this.a.reset();
                this.a = new java.io.BufferedInputStream(new java.util.zip.GZIPInputStream(this.a));
            } else {
                this.a.reset();
            }
            this.a.mark(4);
            int[] iArr = {P30.A.f, 254, 208, 13};
            int[] iArr2 = new int[4];
            for (int i = 0; i < 4; i++) {
                iArr2[i] = this.a.read();
            }
            boolean z = false;
            for (int i2 = 0; i2 < 4; i2++) {
                if (iArr2[i2] != iArr[i2]) {
                    z = true;
                }
            }
            this.a.reset();
            if (z) {
                java.util.jar.JarInputStream jarInputStream = new java.util.jar.JarInputStream(this.a);
                while (true) {
                    java.util.jar.JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
                    if (nextJarEntry != null) {
                        this.b.putNextEntry(nextJarEntry);
                        byte[] bArr = new byte[16384];
                        for (int i3 = jarInputStream.read(bArr); i3 != -1; i3 = jarInputStream.read(bArr)) {
                            this.b.write(bArr, 0, i3);
                        }
                        this.b.closeEntry();
                    }
                }
                this.a.close();
                this.b.close();
                fileOutputStream = this.e;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (java.lang.Exception unused) {
                    }
                }
                if (this.c) {
                    return;
                }
                if (!(this.h != null ? new java.io.File(this.h).delete() : false)) {
                    throw new S20.G("Failed to delete the input file.");
                }
                return;
            }
            int i4 = 0;
            while (a(this.a)) {
                i4++;
                T20.q qVar = new T20.q();
                qVar.m(this.d);
                java.io.OutputStream outputStream = this.e;
                if (outputStream == null) {
                    outputStream = java.lang.System.out;
                }
                qVar.n(outputStream);
                qVar.o(false);
                if (i4 == 1) {
                    qVar.i(2, "Unpacking from " + this.h + " to " + this.i);
                }
                qVar.i(2, "Reading segment " + i4);
                if (this.f) {
                    qVar.j(this.g);
                }
                qVar.p(this.a, this.b);
                this.b.flush();
                java.io.InputStream inputStream = this.a;
                if (inputStream instanceof java.io.FileInputStream) {
                    this.h = ((java.io.FileInputStream) inputStream).getFD().toString();
                }
            }
            this.a.close();
            this.b.close();
            fileOutputStream = this.e;
            if (fileOutputStream != null) {
            }
            if (this.c) {
            }
        } finally {
        }
    }

    public a(java.io.InputStream inputStream, java.util.jar.JarOutputStream jarOutputStream) throws java.io.IOException {
        this.a = inputStream;
        this.b = jarOutputStream;
    }
}

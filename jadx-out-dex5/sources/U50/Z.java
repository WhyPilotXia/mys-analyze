package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z implements e60.Q {
    public final java.io.File a;
    public e60.N<U50.Z.a> b;

    public static class a extends e60.N.b {
        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    public Z(java.io.File file) {
        this.a = file;
    }

    public final e60.N<U50.Z.a> a() {
        e60.N<U50.Z.a> n = new e60.N<>();
        java.lang.Throwable th = null;
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.a);
            try {
                java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(fileInputStream, java.nio.charset.StandardCharsets.UTF_8);
                try {
                    java.io.BufferedReader bufferedReader = new java.io.BufferedReader(inputStreamReader);
                    try {
                        e60.I i = new e60.I();
                        while (true) {
                            java.lang.String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            i.K0(line);
                            if (!n.o(i)) {
                                n.c(new U50.Z.a(i));
                            }
                        }
                        inputStreamReader.close();
                        fileInputStream.close();
                        return n;
                    } finally {
                        bufferedReader.close();
                    }
                } catch (java.lang.Throwable th2) {
                    if (0 == 0) {
                        th = th2;
                    } else if (null != th2) {
                        th.addSuppressed(th2);
                    }
                    inputStreamReader.close();
                    throw th;
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    th = th3;
                } else if (null != th3) {
                    th.addSuppressed(th3);
                }
                fileInputStream.close();
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null == th4) {
                throw null;
            }
            try {
                th.addSuppressed(th4);
                throw null;
            } catch (java.io.IOException unused) {
            }
        }
    }

    @Override // e60.Q
    public boolean o(e60.AbstractC0782b abstractC0782b) {
        if (this.b == null) {
            this.b = a();
        }
        return this.b.o(abstractC0782b);
    }
}

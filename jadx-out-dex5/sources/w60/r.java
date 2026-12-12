package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends java.lang.Thread {
    public static final int e = 1024;
    public final java.io.InputStream a;
    public final java.io.OutputStream b;
    public volatile boolean c;
    public final java.lang.Object d;

    public r(java.io.InputStream inputStream, java.io.OutputStream outputStream) {
        setName(java.lang.String.valueOf(java.lang.Thread.currentThread().getName()) + "-StreamCopy");
        this.a = inputStream;
        this.b = outputStream;
        this.d = new java.lang.Object();
    }

    public void c() throws java.lang.InterruptedException {
        while (true) {
            join(250L);
            if (!isAlive()) {
                return;
            }
            this.c = true;
            interrupt();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws java.io.IOException {
        int i;
        try {
            byte[] bArr = new byte[1024];
            boolean z = false;
            while (true) {
                if (z) {
                    try {
                        synchronized (this.d) {
                            try {
                                boolean zInterrupted = java.lang.Thread.interrupted();
                                this.b.flush();
                                if (zInterrupted) {
                                    interrupt();
                                }
                            } finally {
                            }
                        }
                        z = false;
                        if (!this.c) {
                            try {
                                i = this.a.read(bArr);
                            } catch (java.io.InterruptedIOException unused) {
                                z = true;
                            }
                            if (i >= 0) {
                                synchronized (this.d) {
                                    try {
                                        boolean zInterrupted2 = java.lang.Thread.interrupted();
                                        this.b.write(bArr, 0, i);
                                        if (zInterrupted2) {
                                            interrupt();
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    } catch (java.io.IOException unused2) {
                    }
                } else if (!this.c) {
                }
                try {
                    this.a.close();
                } catch (java.io.IOException unused3) {
                }
                try {
                    this.b.close();
                    return;
                } catch (java.io.IOException unused4) {
                    return;
                }
            }
        } catch (java.lang.Throwable th) {
            try {
                this.a.close();
            } catch (java.io.IOException unused5) {
            }
            try {
                this.b.close();
                throw th;
            } catch (java.io.IOException unused6) {
                throw th;
            }
        }
    }
}

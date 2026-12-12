package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class h {
    public final w60.h.a a;
    public final w60.h.b b;
    public final w60.h.c c;

    public static final class a implements java.lang.Runnable {
        public java.lang.Thread a = java.lang.Thread.currentThread();
        public long b;
        public boolean c;

        public static long d() {
            return java.lang.System.currentTimeMillis();
        }

        public synchronized void a(int i) {
            if (this.c) {
                throw new java.lang.IllegalStateException(P50.a.d().Vb);
            }
            this.a = java.lang.Thread.currentThread();
            this.b = d() + i;
            notifyAll();
        }

        public synchronized void c() {
            try {
                if (0 == this.b) {
                    java.lang.Thread.interrupted();
                } else {
                    this.b = 0L;
                }
                notifyAll();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }

        public synchronized void e() {
            if (!this.c) {
                this.b = 0L;
                this.c = true;
                notifyAll();
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            while (!this.c && this.a.isAlive()) {
                try {
                    try {
                        long j = this.b;
                        if (0 < j) {
                            long jD = j - d();
                            if (jD <= 0) {
                                this.b = 0L;
                                this.a.interrupt();
                            } else {
                                wait(jD);
                            }
                        } else {
                            wait(1000L);
                        }
                    } catch (java.lang.InterruptedException unused) {
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class b extends java.lang.Thread {
        public b(java.lang.String str, w60.h.a aVar) {
            super(aVar);
            setName(str);
            setDaemon(true);
        }
    }

    public static final class c {
        public final w60.h.a a;

        public c(w60.h.a aVar) {
            this.a = aVar;
        }

        public void finalize() throws java.lang.Throwable {
            this.a.e();
        }
    }

    public h() {
        this("JGit-InterruptTimer");
    }

    public void a(int i) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().u6, java.lang.Integer.valueOf(i)));
        }
        java.lang.Thread.interrupted();
        this.a.a(i);
    }

    public void b() {
        this.a.c();
    }

    public void c() throws java.lang.InterruptedException {
        this.a.e();
        try {
            this.b.join();
        } catch (java.lang.InterruptedException unused) {
        }
    }

    public h(java.lang.String str) {
        w60.h.a aVar = new w60.h.a();
        this.a = aVar;
        this.c = new w60.h.c(aVar);
        w60.h.b bVar = new w60.h.b(str, aVar);
        this.b = bVar;
        bVar.start();
    }
}

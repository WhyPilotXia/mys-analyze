package org.libpag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class d extends android.os.Handler {

    public static final class a implements java.lang.Runnable {
        private final org.libpag.d.b a;
        private boolean b;
        private boolean c = false;

        public a(org.libpag.d.b bVar) {
            this.a = bVar;
        }

        public boolean a(android.os.Handler handler, long j) {
            if (!handler.post(this)) {
                return false;
            }
            synchronized (this) {
                if (j > 0) {
                    long jUptimeMillis = android.os.SystemClock.uptimeMillis() + j;
                    while (!this.b) {
                        long jUptimeMillis2 = jUptimeMillis - android.os.SystemClock.uptimeMillis();
                        if (jUptimeMillis2 <= 0) {
                            this.c = true;
                            return false;
                        }
                        try {
                            wait(jUptimeMillis2);
                        } catch (java.lang.InterruptedException unused) {
                        }
                    }
                } else {
                    while (!this.b) {
                        try {
                            wait();
                        } catch (java.lang.InterruptedException unused2) {
                        }
                    }
                }
                return true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
                synchronized (this) {
                    this.b = true;
                    notifyAll();
                    this.a.a(this.c);
                }
            } catch (java.lang.Throwable th) {
                synchronized (this) {
                    this.b = true;
                    notifyAll();
                    this.a.a(this.c);
                    throw th;
                }
            }
        }
    }

    public interface b extends java.lang.Runnable {
        void a(boolean z);
    }

    public d(android.os.Looper looper) {
        super(looper);
    }

    public final boolean a(org.libpag.d.b bVar, long j) {
        if (bVar == null) {
            throw new java.lang.IllegalArgumentException("runnable must not be null");
        }
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("timeout must be non-negative");
        }
        if (android.os.Looper.myLooper() != getLooper()) {
            return new org.libpag.d.a(bVar).a(this, j);
        }
        bVar.run();
        return true;
    }
}

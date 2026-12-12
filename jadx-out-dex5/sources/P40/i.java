package p40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public final java.util.concurrent.locks.Condition a;
    public final p40.C1430g b;
    public java.lang.Thread c;
    public boolean d;

    public i(java.util.concurrent.locks.Condition condition, p40.C1430g c1430g) {
        if (condition == null) {
            throw new java.lang.IllegalArgumentException("Condition must not be null.");
        }
        this.a = condition;
        this.b = c1430g;
    }

    public boolean a(java.util.Date date) throws java.lang.InterruptedException {
        boolean zAwaitUntil;
        if (this.c != null) {
            throw new java.lang.IllegalStateException("A thread is already waiting on this object.\ncaller: " + java.lang.Thread.currentThread() + "\nwaiter: " + this.c);
        }
        if (this.d) {
            throw new java.lang.InterruptedException("Operation interrupted");
        }
        this.c = java.lang.Thread.currentThread();
        try {
            if (date != null) {
                zAwaitUntil = this.a.awaitUntil(date);
            } else {
                this.a.await();
                zAwaitUntil = true;
            }
            if (this.d) {
                throw new java.lang.InterruptedException("Operation interrupted");
            }
            this.c = null;
            return zAwaitUntil;
        } catch (java.lang.Throwable th) {
            this.c = null;
            throw th;
        }
    }

    public final java.util.concurrent.locks.Condition b() {
        return this.a;
    }

    public final p40.C1430g c() {
        return this.b;
    }

    public final java.lang.Thread d() {
        return this.c;
    }

    public void e() {
        this.d = true;
        this.a.signalAll();
    }

    public void f() {
        if (this.c == null) {
            throw new java.lang.IllegalStateException("Nobody waiting on this object.");
        }
        this.a.signalAll();
    }
}

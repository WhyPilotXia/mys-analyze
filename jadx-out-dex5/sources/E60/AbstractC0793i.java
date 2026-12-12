package e60;

/* renamed from: e60.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0793i implements e60.Y {
    public long b;
    public java.util.concurrent.TimeUnit c = java.util.concurrent.TimeUnit.MILLISECONDS;
    public e60.AbstractC0793i.a d;

    /* renamed from: e60.i$a */
    public static class a implements java.lang.Runnable {
        public final java.lang.String a;
        public final int b;
        public volatile boolean c = true;
        public java.util.concurrent.Future<?> d;
        public boolean e;
        public int f;
        public int g;

        public a(java.lang.String str, int i) {
            this.a = str;
            this.b = i;
        }

        public void a(long j, java.util.concurrent.TimeUnit timeUnit) {
            this.c = false;
            this.d = f60.C0938a.b().schedule(this, j, timeUnit);
        }

        public void b(e60.AbstractC0793i abstractC0793i) {
            if (this.e) {
                int i = this.b;
                if (i == 0) {
                    abstractC0793i.d(this.a, this.f);
                } else {
                    int i2 = this.f;
                    abstractC0793i.e(this.a, i2, i, (i2 * 100) / i);
                }
            }
            java.util.concurrent.Future<?> future = this.d;
            if (future != null) {
                future.cancel(false);
            }
        }

        public final void c() {
            this.c = false;
            this.d = f60.C0938a.b().schedule(this, 1L, java.util.concurrent.TimeUnit.SECONDS);
        }

        public void d(e60.AbstractC0793i abstractC0793i, int i) {
            int i2 = this.f + i;
            this.f = i2;
            int i3 = this.b;
            if (i3 == 0) {
                if (this.c) {
                    abstractC0793i.f(this.a, this.f);
                    this.e = true;
                    c();
                    return;
                }
                return;
            }
            int i4 = (i2 * 100) / i3;
            if (this.c) {
                abstractC0793i.g(this.a, this.f, this.b, i4);
                this.e = true;
                c();
                this.g = i4;
                return;
            }
            if (i4 != this.g) {
                abstractC0793i.g(this.a, this.f, this.b, i4);
                this.e = true;
                this.g = i4;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c = true;
        }
    }

    @Override // e60.Y
    public void a(int i) {
    }

    @Override // e60.Y
    public void b(java.lang.String str, int i) {
        c();
        e60.AbstractC0793i.a aVar = new e60.AbstractC0793i.a(str, i);
        this.d = aVar;
        long j = this.b;
        if (j != 0) {
            aVar.a(j, this.c);
        }
    }

    @Override // e60.Y
    public void c() {
        e60.AbstractC0793i.a aVar = this.d;
        if (aVar != null) {
            aVar.b(this);
            this.d = null;
        }
    }

    public abstract void d(java.lang.String str, int i);

    public abstract void e(java.lang.String str, int i, int i2, int i3);

    public abstract void f(java.lang.String str, int i);

    public abstract void g(java.lang.String str, int i, int i2, int i3);

    public void h(long j, java.util.concurrent.TimeUnit timeUnit) {
        this.b = j;
        this.c = timeUnit;
    }

    @Override // e60.Y
    public boolean isCancelled() {
        return false;
    }

    @Override // e60.Y
    public void update(int i) {
        e60.AbstractC0793i.a aVar = this.d;
        if (aVar != null) {
            aVar.d(this, i);
        }
    }
}

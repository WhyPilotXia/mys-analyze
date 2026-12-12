package f50;

@Lw.m
/* renamed from: f50.t, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0924t {
    public static final /* synthetic */ boolean b = false;

    @javax.annotation.concurrent.GuardedBy("this")
    public java.util.ArrayList<java.lang.ref.WeakReference<f50.C0924t.a>> a = new java.util.ArrayList<>();

    /* renamed from: f50.t$a */
    public interface a {
        void cancel();
    }

    /* renamed from: f50.t$b */
    public class b<T> implements f50.C0924t.a, org.chromium.base.Callback<T> {

        @javax.annotation.concurrent.GuardedBy("CallbackController.this")
        public org.chromium.base.Callback<T> a;

        @Override // f50.C0924t.a
        public void cancel() {
            this.a = null;
        }

        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public void d(T result) {
            synchronized (f50.C0924t.this) {
                try {
                    org.chromium.base.Callback<T> callback = this.a;
                    if (callback != null) {
                        callback.d(result);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        public b(org.chromium.base.Callback<T> callback) {
            this.a = callback;
        }
    }

    /* renamed from: f50.t$c */
    public class c implements f50.C0924t.a, java.lang.Runnable {

        @javax.annotation.concurrent.GuardedBy("CallbackController.this")
        public java.lang.Runnable a;

        @Override // f50.C0924t.a
        public void cancel() {
            this.a = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (f50.C0924t.this) {
                try {
                    java.lang.Runnable runnable = this.a;
                    if (runnable != null) {
                        runnable.run();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        public c(java.lang.Runnable runnable) {
            this.a = runnable;
        }
    }

    @Lw.q({"mCancelables"})
    @javax.annotation.concurrent.GuardedBy("this")
    public final void a(f50.C0924t.a cancelable) {
        java.util.ArrayList<java.lang.ref.WeakReference<f50.C0924t.a>> arrayList = this.a;
        arrayList.add(new java.lang.ref.WeakReference<>(cancelable));
        if (arrayList.size() % 1024 == 0) {
            f50.C0862B.c(arrayList);
        }
    }

    @javax.annotation.concurrent.GuardedBy("this")
    @Lw.g({"mCancelables"})
    public final void b() {
    }

    public synchronized void c() {
        try {
            b();
            java.util.Iterator it = f50.C0862B.c(this.a).iterator();
            while (it.hasNext()) {
                ((f50.C0924t.a) it.next()).cancel();
            }
            this.a = null;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized java.lang.Runnable d(java.lang.Runnable runnable) {
        f50.C0924t.c cVar;
        b();
        cVar = new f50.C0924t.c(runnable);
        a(cVar);
        return cVar;
    }

    public synchronized <T> org.chromium.base.Callback<T> e(org.chromium.base.Callback<T> callback) {
        f50.C0924t.b bVar;
        b();
        bVar = new f50.C0924t.b(callback);
        a(bVar);
        return bVar;
    }
}

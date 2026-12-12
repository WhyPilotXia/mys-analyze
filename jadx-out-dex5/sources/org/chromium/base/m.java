package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m {
    public final org.chromium.base.ThreadUtils.a a;
    public final g50.C0969a b;
    public android.os.Handler c;
    public java.util.HashMap<f50.c1<?>, java.lang.ref.WeakReference<? extends f50.a1>> d;

    public m() {
        this(new android.os.Handler(i()));
    }

    public static android.os.Looper i() {
        android.os.Looper looperMyLooper = android.os.Looper.myLooper();
        if (looperMyLooper != null) {
            return looperMyLooper;
        }
        throw new java.lang.IllegalStateException();
    }

    @Lw.g({"mUnownedUserDataMap", "mHandler"})
    public final void b() {
        this.a.b();
        this.b.a();
        Kw.b.b(this.d);
        Kw.b.b(this.c);
    }

    public void c() {
        this.a.b();
        if (f()) {
            return;
        }
        java.util.Iterator it = new java.util.HashSet(this.d.keySet()).iterator();
        while (it.hasNext()) {
            ((f50.c1) it.next()).d(this);
        }
        this.d = null;
        this.c = null;
        this.b.destroy();
    }

    public <T extends f50.a1> T d(f50.c1<T> key) {
        b();
        java.lang.ref.WeakReference<? extends f50.a1> weakReference = this.d.get(key);
        if (weakReference == null) {
            return null;
        }
        f50.a1 a1Var = weakReference.get();
        if (a1Var != null) {
            return key.f().cast(a1Var);
        }
        key.d(this);
        return null;
    }

    @i.n0(otherwise = 5)
    public int e() {
        b();
        return this.d.size();
    }

    @Lw.h(result = false, value = {"mUnownedUserDataMap", "mHandler"})
    public boolean f() {
        if (this.b.b()) {
            return true;
        }
        Kw.b.b(this.d);
        Kw.b.b(this.c);
        return false;
    }

    public final /* synthetic */ void g(f50.a1 a1Var) {
        a1Var.e(this);
    }

    public <T extends f50.a1> void h(f50.c1<T> key) {
        final f50.a1 a1Var;
        b();
        java.lang.ref.WeakReference<? extends f50.a1> weakReferenceRemove = this.d.remove(key);
        if (weakReferenceRemove == null || (a1Var = weakReferenceRemove.get()) == null || !a1Var.d()) {
            return;
        }
        this.c.post(new java.lang.Runnable() { // from class: f50.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(a1Var);
            }
        });
    }

    public <T extends f50.a1> void j(f50.c1<T> key, T newValue) {
        b();
        if (this.d.containsKey(key) && !newValue.equals(d(key))) {
            key.d(this);
        }
        this.d.put(key, new java.lang.ref.WeakReference<>(newValue));
    }

    @i.n0
    public m(android.os.Handler handler) {
        this.a = new org.chromium.base.ThreadUtils.a();
        this.b = new g50.C0969a();
        this.d = new java.util.HashMap<>();
        this.c = handler;
    }
}

package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class n {
    public final org.chromium.base.ThreadUtils.a a = new org.chromium.base.ThreadUtils.a();
    public java.util.HashMap<java.lang.Class<? extends f50.d1>, f50.d1> b = new java.util.HashMap<>();

    @Lw.g({"mUserDataMap"})
    public final void a() {
        this.a.b();
        if (this.b == null) {
            throw new java.lang.IllegalStateException("Operation is not allowed after destroy().");
        }
    }

    public void b() {
        a();
        java.util.HashMap<java.lang.Class<? extends f50.d1>, f50.d1> map = this.b;
        this.b = null;
        java.util.Iterator<f50.d1> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    public <T extends f50.d1> T c(java.lang.Class<T> key) {
        a();
        if (key != null) {
            return key.cast(this.b.get(key));
        }
        throw new java.lang.IllegalArgumentException();
    }

    public <T extends f50.d1> T d(java.lang.Class<T> key) {
        a();
        if (key == null) {
            throw new java.lang.IllegalArgumentException();
        }
        f50.d1 d1VarRemove = this.b.remove(key);
        if (d1VarRemove != null) {
            return key.cast(d1VarRemove);
        }
        throw new java.lang.IllegalStateException("UserData for the key is not present.");
    }

    public <T extends f50.d1> T e(java.lang.Class<T> key, T object) {
        a();
        if (key == null || object == null) {
            throw new java.lang.IllegalArgumentException();
        }
        this.b.put(key, object);
        return (T) Kw.b.b(c(key));
    }
}

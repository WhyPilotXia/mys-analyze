package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements T60.g {
    public final org.slf4j.helpers.u a = new org.slf4j.helpers.u();
    public final java.lang.InheritableThreadLocal<java.util.Map<java.lang.String, java.lang.String>> b = new org.slf4j.helpers.b.a();

    public class a extends java.lang.InheritableThreadLocal<java.util.Map<java.lang.String, java.lang.String>> {
        public a() {
        }

        @Override // java.lang.InheritableThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Map<java.lang.String, java.lang.String> childValue(java.util.Map<java.lang.String, java.lang.String> map) {
            if (map == null) {
                return null;
            }
            return new java.util.HashMap(map);
        }
    }

    @Override // T60.g
    public java.lang.String a(java.lang.String str) {
        return this.a.c(str);
    }

    @Override // T60.g
    public void b(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("key cannot be null");
        }
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map == null) {
            map = new java.util.HashMap<>();
            this.b.set(map);
        }
        map.put(str, str2);
    }

    @Override // T60.g
    public void c(java.lang.String str, java.lang.String str2) {
        this.a.d(str, str2);
    }

    @Override // T60.g
    public void clear() {
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map != null) {
            map.clear();
            this.b.remove();
        }
    }

    @Override // T60.g
    public java.util.Map<java.lang.String, java.lang.String> d() {
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map != null) {
            return new java.util.HashMap(map);
        }
        return null;
    }

    @Override // T60.g
    public void e(java.util.Map<java.lang.String, java.lang.String> map) {
        this.b.set(map != null ? new java.util.HashMap(map) : null);
    }

    @Override // T60.g
    public java.util.Deque<java.lang.String> f(java.lang.String str) {
        return this.a.b(str);
    }

    @Override // T60.g
    public void g(java.lang.String str) {
        this.a.a(str);
    }

    @Override // T60.g
    public java.lang.String get(java.lang.String str) {
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    public java.util.Set<java.lang.String> h() {
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map != null) {
            return map.keySet();
        }
        return null;
    }

    @Override // T60.g
    public void remove(java.lang.String str) {
        java.util.Map<java.lang.String, java.lang.String> map = this.b.get();
        if (map != null) {
            map.remove(str);
        }
    }
}

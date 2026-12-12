package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s implements R60.a {
    public volatile boolean a = false;
    public final java.util.Map<java.lang.String, org.slf4j.helpers.r> b = new java.util.concurrent.ConcurrentHashMap();
    public final java.util.concurrent.LinkedBlockingQueue<S60.g> c = new java.util.concurrent.LinkedBlockingQueue<>();

    @Override // R60.a
    public synchronized R60.c a(java.lang.String str) {
        org.slf4j.helpers.r rVar;
        rVar = this.b.get(str);
        if (rVar == null) {
            rVar = new org.slf4j.helpers.r(str, this.c, this.a);
            this.b.put(str, rVar);
        }
        return rVar;
    }

    public void b() {
        this.b.clear();
        this.c.clear();
    }

    public java.util.concurrent.LinkedBlockingQueue<S60.g> c() {
        return this.c;
    }

    public java.util.List<java.lang.String> d() {
        return new java.util.ArrayList(this.b.keySet());
    }

    public java.util.List<org.slf4j.helpers.r> e() {
        return new java.util.ArrayList(this.b.values());
    }

    public void f() {
        this.a = true;
    }
}

package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements R60.b {
    public final java.util.concurrent.ConcurrentMap<java.lang.String, R60.h> a = new java.util.concurrent.ConcurrentHashMap();

    @Override // R60.b
    public R60.h a(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Marker name cannot be null");
        }
        R60.h hVar = this.a.get(str);
        if (hVar != null) {
            return hVar;
        }
        org.slf4j.helpers.c cVar = new org.slf4j.helpers.c(str);
        R60.h hVarPutIfAbsent = this.a.putIfAbsent(str, cVar);
        return hVarPutIfAbsent != null ? hVarPutIfAbsent : cVar;
    }

    @Override // R60.b
    public boolean b(java.lang.String str) {
        return (str == null || this.a.remove(str) == null) ? false : true;
    }

    @Override // R60.b
    public R60.h c(java.lang.String str) {
        return new org.slf4j.helpers.c(str);
    }

    @Override // R60.b
    public boolean d(java.lang.String str) {
        if (str == null) {
            return false;
        }
        return this.a.containsKey(str);
    }
}

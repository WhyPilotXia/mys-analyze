package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u {
    public final java.lang.ThreadLocal<java.util.Map<java.lang.String, java.util.Deque<java.lang.String>>> a = new java.lang.ThreadLocal<>();

    public void a(java.lang.String str) {
        java.util.Map<java.lang.String, java.util.Deque<java.lang.String>> map;
        java.util.Deque<java.lang.String> deque;
        if (str == null || (map = this.a.get()) == null || (deque = map.get(str)) == null) {
            return;
        }
        deque.clear();
    }

    public java.util.Deque<java.lang.String> b(java.lang.String str) {
        java.util.Map<java.lang.String, java.util.Deque<java.lang.String>> map;
        java.util.Deque<java.lang.String> deque;
        if (str == null || (map = this.a.get()) == null || (deque = map.get(str)) == null) {
            return null;
        }
        return new java.util.ArrayDeque(deque);
    }

    public java.lang.String c(java.lang.String str) {
        java.util.Map<java.lang.String, java.util.Deque<java.lang.String>> map;
        java.util.Deque<java.lang.String> deque;
        if (str == null || (map = this.a.get()) == null || (deque = map.get(str)) == null) {
            return null;
        }
        return deque.pop();
    }

    public void d(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            return;
        }
        java.util.Map<java.lang.String, java.util.Deque<java.lang.String>> map = this.a.get();
        if (map == null) {
            map = new java.util.HashMap<>();
            this.a.set(map);
        }
        java.util.Deque<java.lang.String> arrayDeque = map.get(str);
        if (arrayDeque == null) {
            arrayDeque = new java.util.ArrayDeque<>();
        }
        arrayDeque.push(str2);
        map.put(str, arrayDeque);
    }
}

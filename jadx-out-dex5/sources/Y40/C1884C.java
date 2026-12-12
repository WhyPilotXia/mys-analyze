package y40;

@Q30.d
/* renamed from: y40.C, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1884C<T> {

    @Q30.a("this")
    public final java.util.Map<java.lang.String, T> a = new java.util.HashMap();

    public synchronized java.util.Map<java.lang.String, T> a() {
        return this.a;
    }

    public synchronized T b(java.lang.String str) {
        T t;
        try {
            if (str == null) {
                throw new java.lang.IllegalArgumentException("Request URI may not be null");
            }
            int iIndexOf = str.indexOf("?");
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf);
            }
            t = this.a.get(str);
            if (t == null) {
                java.lang.String str2 = null;
                for (java.lang.String str3 : this.a.keySet()) {
                    if (c(str3, str) && (str2 == null || str2.length() < str3.length() || (str2.length() == str3.length() && str3.endsWith(R60.h.X1)))) {
                        t = this.a.get(str3);
                        str2 = str3;
                    }
                }
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return t;
    }

    public boolean c(java.lang.String str, java.lang.String str2) {
        if (str.equals(R60.h.X1)) {
            return true;
        }
        if (str.endsWith(R60.h.X1) && str2.startsWith(str.substring(0, str.length() - 1))) {
            return true;
        }
        return str.startsWith(R60.h.X1) && str2.endsWith(str.substring(1, str.length()));
    }

    public synchronized void d(java.lang.String str, T t) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("URI request pattern may not be null");
        }
        this.a.put(str, t);
    }

    @java.lang.Deprecated
    public synchronized void e(java.util.Map<java.lang.String, T> map) {
        if (map == null) {
            throw new java.lang.IllegalArgumentException("Map of handlers may not be null");
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public synchronized void f(java.util.Map<java.lang.String, T> map) {
        if (map == null) {
            throw new java.lang.IllegalArgumentException("Map of handlers may not be null");
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public synchronized void g(java.lang.String str) {
        if (str == null) {
            return;
        }
        this.a.remove(str);
    }
}

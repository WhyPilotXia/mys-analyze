package l40;

@Q30.b
/* renamed from: l40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1106e implements P30.u {
    public static final java.lang.String[] a = {"GET"};
    public static final java.lang.String[] b = {"POST", "PUT"};
    public static final java.lang.String[] c = {"HEAD", V30.f.h, V30.b.h, V30.k.h, "CONNECT"};

    public static boolean c(java.lang.String[] strArr, java.lang.String str) {
        for (java.lang.String str2 : strArr) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // P30.u
    public P30.t a(java.lang.String str, java.lang.String str2) throws P30.D {
        if (c(a, str)) {
            return new v40.C1660i(str, str2);
        }
        if (c(b, str)) {
            return new v40.C1659h(str, str2);
        }
        if (c(c, str)) {
            return new v40.C1660i(str, str2);
        }
        throw new P30.D(str + " method not supported");
    }

    @Override // P30.u
    public P30.t b(P30.K k) throws P30.D {
        if (k == null) {
            throw new java.lang.IllegalArgumentException("Request line may not be null");
        }
        java.lang.String method = k.getMethod();
        if (c(a, method)) {
            return new v40.C1660i(k);
        }
        if (c(b, method)) {
            return new v40.C1659h(k);
        }
        if (c(c, method)) {
            return new v40.C1660i(k);
        }
        throw new P30.D(method + " method not supported");
    }
}

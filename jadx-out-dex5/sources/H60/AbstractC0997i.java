package h60;

/* renamed from: h60.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0997i {
    public static final h60.AbstractC0997i a;
    public static final h60.AbstractC0997i b;
    public static final h60.AbstractC1006r c;
    public static final h60.AbstractC1006r d;
    public static final h60.AbstractC1006r e;
    public static final java.util.HashMap<java.lang.String, h60.AbstractC0997i> f;

    static {
        h60.C1002n c1002n = new h60.C1002n("ours", 0);
        a = c1002n;
        h60.C1002n c1002n2 = new h60.C1002n("theirs", 1);
        b = c1002n2;
        h60.C1005q c1005q = new h60.C1005q();
        c = c1005q;
        h60.C1004p c1004p = new h60.C1004p();
        d = c1004p;
        h60.C1003o c1003o = new h60.C1003o();
        e = c1003o;
        f = new java.util.HashMap<>();
        g(c1002n);
        g(c1002n2);
        g(c1005q);
        g(c1004p);
        g(c1003o);
    }

    public static synchronized h60.AbstractC0997i a(java.lang.String str) {
        return f.get(str);
    }

    public static synchronized h60.AbstractC0997i[] b() {
        h60.AbstractC0997i[] abstractC0997iArr;
        java.util.HashMap<java.lang.String, h60.AbstractC0997i> map = f;
        abstractC0997iArr = new h60.AbstractC0997i[map.size()];
        map.values().toArray(abstractC0997iArr);
        return abstractC0997iArr;
    }

    public static void g(h60.AbstractC0997i abstractC0997i) {
        h(abstractC0997i.c(), abstractC0997i);
    }

    public static synchronized void h(java.lang.String str, h60.AbstractC0997i abstractC0997i) {
        java.util.HashMap<java.lang.String, h60.AbstractC0997i> map = f;
        if (map.containsKey(str)) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().e7, str));
        }
        map.put(str, abstractC0997i);
    }

    public abstract java.lang.String c();

    public abstract h60.AbstractC0998j d(e60.T t, e60.r rVar);

    public abstract h60.AbstractC0998j e(e60.n0 n0Var);

    public abstract h60.AbstractC0998j f(e60.n0 n0Var, boolean z);
}

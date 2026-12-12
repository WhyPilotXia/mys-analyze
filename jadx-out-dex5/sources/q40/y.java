package q40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y implements g40.InterfaceC0961c {
    public final g40.InterfaceC0961c a;
    public java.util.Set<java.lang.String> b;
    public java.util.Set<java.lang.String> c;

    public y(g40.InterfaceC0961c interfaceC0961c) {
        this.a = interfaceC0961c;
    }

    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        this.a.a(interfaceC0960b, c0963e);
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (d(interfaceC0960b)) {
            return false;
        }
        return this.a.b(interfaceC0960b, c0963e);
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        this.a.c(nVar, str);
    }

    public final boolean d(g40.InterfaceC0960b interfaceC0960b) {
        java.lang.String strI = interfaceC0960b.i();
        if (strI.startsWith(".")) {
            strI = strI.substring(1);
        }
        java.lang.String strA = Y30.e.a(strI);
        java.util.Set<java.lang.String> set = this.b;
        if ((set != null && set.contains(strA)) || this.c == null) {
            return false;
        }
        while (!this.c.contains(strA)) {
            if (strA.startsWith("*.")) {
                strA = strA.substring(2);
            }
            int iIndexOf = strA.indexOf(46);
            if (iIndexOf != -1) {
                strA = R60.h.X1 + strA.substring(iIndexOf);
                if (strA.length() <= 0) {
                }
            }
            return false;
        }
        return true;
    }

    public void e(java.util.Collection<java.lang.String> collection) {
        this.b = new java.util.HashSet(collection);
    }

    public void f(java.util.Collection<java.lang.String> collection) {
        this.c = new java.util.HashSet(collection);
    }
}

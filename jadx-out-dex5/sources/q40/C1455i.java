package q40;

@Q30.b
/* renamed from: q40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1455i implements g40.InterfaceC0961c {
    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (b(interfaceC0960b, c0963e)) {
            return;
        }
        throw new g40.C0965g("Illegal path attribute \"" + interfaceC0960b.getPath() + "\". Path of origin: \"" + c0963e.b() + q20.g.g);
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.lang.String strB = c0963e.b();
        java.lang.String path = interfaceC0960b.getPath();
        if (path == null) {
            path = K50.c.r;
        }
        if (path.length() > 1 && path.endsWith(K50.c.r)) {
            path = path.substring(0, path.length() - 1);
        }
        boolean zStartsWith = strB.startsWith(path);
        if (!zStartsWith || strB.length() == path.length() || path.endsWith(K50.c.r)) {
            return zStartsWith;
        }
        return strB.charAt(path.length()) == '/';
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null || str.trim().length() == 0) {
            str = K50.c.r;
        }
        nVar.A(str);
    }
}

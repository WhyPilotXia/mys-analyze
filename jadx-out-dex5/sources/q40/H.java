package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H implements g40.InterfaceC0961c {
    public static int[] d(java.lang.String str) throws g40.k, java.lang.NumberFormatException {
        java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                int i2 = java.lang.Integer.parseInt(stringTokenizer.nextToken().trim());
                iArr[i] = i2;
                if (i2 < 0) {
                    throw new g40.k("Invalid Port attribute.");
                }
                i++;
            } catch (java.lang.NumberFormatException e) {
                throw new g40.k("Invalid Port attribute: " + e.getMessage());
            }
        }
        return iArr;
    }

    public static boolean e(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    @Override // g40.InterfaceC0961c
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        int iC = c0963e.c();
        if ((interfaceC0960b instanceof g40.InterfaceC0959a) && ((g40.InterfaceC0959a) interfaceC0960b).g(g40.InterfaceC0959a.d4) && !e(iC, interfaceC0960b.getPorts())) {
            throw new g40.C0965g("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
        }
    }

    @Override // g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        int iC = c0963e.c();
        if ((interfaceC0960b instanceof g40.InterfaceC0959a) && ((g40.InterfaceC0959a) interfaceC0960b).g(g40.InterfaceC0959a.d4)) {
            return interfaceC0960b.getPorts() != null && e(iC, interfaceC0960b.getPorts());
        }
        return true;
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (nVar instanceof g40.m) {
            g40.m mVar = (g40.m) nVar;
            if (str == null || str.trim().length() <= 0) {
                return;
            }
            mVar.l(d(str));
        }
    }
}

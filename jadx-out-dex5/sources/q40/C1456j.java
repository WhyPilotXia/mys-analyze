package q40;

@Q30.b
/* renamed from: q40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1456j extends q40.AbstractC1447a {
    @Override // q40.AbstractC1447a, g40.InterfaceC0961c
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e != null) {
            return !interfaceC0960b.h() || c0963e.d();
        }
        throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        nVar.v(true);
    }
}

package y40;

@Q30.d
/* renamed from: y40.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1896l implements y40.InterfaceC1897m {
    public final y40.C1884C<y40.InterfaceC1895k> a = new y40.C1884C<>();

    public java.util.Map<java.lang.String, y40.InterfaceC1895k> a() {
        return this.a.a();
    }

    public void b(java.lang.String str, y40.InterfaceC1895k interfaceC1895k) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("URI request pattern may not be null");
        }
        if (interfaceC1895k == null) {
            throw new java.lang.IllegalArgumentException("Request handler may not be null");
        }
        this.a.d(str, interfaceC1895k);
    }

    public void c(java.util.Map<java.lang.String, y40.InterfaceC1895k> map) {
        this.a.f(map);
    }

    public void d(java.lang.String str) {
        this.a.g(str);
    }

    @Override // y40.InterfaceC1897m
    public y40.InterfaceC1895k lookup(java.lang.String str) {
        return this.a.b(str);
    }
}

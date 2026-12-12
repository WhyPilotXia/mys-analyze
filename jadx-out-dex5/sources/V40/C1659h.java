package v40;

@Q30.c
/* renamed from: v40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1659h extends v40.C1660i implements P30.InterfaceC0314n {
    public P30.InterfaceC0313m f;

    public C1659h(java.lang.String str, java.lang.String str2) {
        super(str, str2);
    }

    @Override // P30.InterfaceC0314n
    public void b(P30.InterfaceC0313m interfaceC0313m) {
        this.f = interfaceC0313m;
    }

    @Override // P30.InterfaceC0314n
    public P30.InterfaceC0313m c() {
        return this.f;
    }

    @Override // P30.InterfaceC0314n
    public boolean e() {
        P30.InterfaceC0306f interfaceC0306fB = B("Expect");
        return interfaceC0306fB != null && y40.C1889e.o.equalsIgnoreCase(interfaceC0306fB.getValue());
    }

    public C1659h(java.lang.String str, java.lang.String str2, P30.I i) {
        super(str, str2, i);
    }

    public C1659h(P30.K k) {
        super(k);
    }
}

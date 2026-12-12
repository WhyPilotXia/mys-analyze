package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c extends V30.j implements P30.InterfaceC0314n {
    public P30.InterfaceC0313m h;

    @Override // P30.InterfaceC0314n
    public void b(P30.InterfaceC0313m interfaceC0313m) {
        this.h = interfaceC0313m;
    }

    @Override // P30.InterfaceC0314n
    public P30.InterfaceC0313m c() {
        return this.h;
    }

    @Override // V30.j
    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        V30.c cVar = (V30.c) super.clone();
        P30.InterfaceC0313m interfaceC0313m = this.h;
        if (interfaceC0313m != null) {
            cVar.h = (P30.InterfaceC0313m) Y30.a.a(interfaceC0313m);
        }
        return cVar;
    }

    @Override // P30.InterfaceC0314n
    public boolean e() {
        P30.InterfaceC0306f interfaceC0306fB = B("Expect");
        return interfaceC0306fB != null && y40.C1889e.o.equalsIgnoreCase(interfaceC0306fB.getValue());
    }
}

package t40;

@Q30.d
/* renamed from: t40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1593c extends x40.e<P30.q, P30.InterfaceC0310j> {
    public C1593c(java.lang.String str, P30.q qVar, P30.InterfaceC0310j interfaceC0310j) {
        super(str, qVar, interfaceC0310j);
    }

    @Override // x40.e
    public void a() {
        try {
            b().close();
        } catch (java.io.IOException unused) {
        }
    }

    @Override // x40.e
    public boolean j() {
        return !b().isOpen();
    }
}

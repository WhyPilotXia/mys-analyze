package t40;

@Q30.d
/* renamed from: t40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1592b extends x40.AbstractC1861a<P30.q, P30.InterfaceC0310j, t40.C1593c> {
    public static java.util.concurrent.atomic.AtomicLong k = new java.util.concurrent.atomic.AtomicLong();

    public C1592b(x40.InterfaceC1862b<P30.q, P30.InterfaceC0310j> interfaceC1862b) {
        super(interfaceC1862b, 2, 20);
    }

    @Override // x40.AbstractC1861a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public t40.C1593c n(P30.q qVar, P30.InterfaceC0310j interfaceC0310j) {
        return new t40.C1593c(java.lang.Long.toString(k.getAndIncrement()), qVar, interfaceC0310j);
    }

    public C1592b(w40.i iVar) {
        super(new t40.C1591a(iVar), 2, 20);
    }
}

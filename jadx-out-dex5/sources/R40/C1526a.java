package r40;

@Q30.b
/* renamed from: r40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1526a implements i40.InterfaceC1017e {
    public final i40.InterfaceC1017e c;

    public C1526a(i40.InterfaceC1017e interfaceC1017e) {
        this.c = interfaceC1017e;
    }

    @Override // i40.InterfaceC1017e
    public long a(P30.s sVar) throws P30.C0315o {
        long jA = this.c.a(sVar);
        if (jA != -1) {
            return jA;
        }
        throw new P30.H("Identity transfer encoding cannot be used");
    }
}

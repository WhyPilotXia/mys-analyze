package q40;

@Q30.b
/* renamed from: q40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1453g extends q40.AbstractC1447a {
    public final java.lang.String[] a;

    public C1453g(java.lang.String[] strArr) {
        if (strArr == null) {
            throw new java.lang.IllegalArgumentException("Array of date patterns may not be null");
        }
        this.a = strArr;
    }

    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null) {
            throw new g40.k("Missing value for expires attribute");
        }
        try {
            nVar.w(q40.r.e(str, this.a));
        } catch (q40.q unused) {
            throw new g40.k("Unable to parse expires attribute: " + str);
        }
    }
}

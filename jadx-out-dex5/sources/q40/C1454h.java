package q40;

@Q30.b
/* renamed from: q40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1454h extends q40.AbstractC1447a {
    @Override // g40.InterfaceC0961c
    public void c(g40.n nVar, java.lang.String str) throws g40.k, java.lang.NumberFormatException {
        if (nVar == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (str == null) {
            throw new g40.k("Missing value for max-age attribute");
        }
        try {
            int i = java.lang.Integer.parseInt(str);
            if (i >= 0) {
                nVar.w(new java.util.Date(java.lang.System.currentTimeMillis() + (i * 1000)));
                return;
            }
            throw new g40.k("Negative max-age attribute: " + str);
        } catch (java.lang.NumberFormatException unused) {
            throw new g40.k("Invalid max-age attribute: " + str);
        }
    }
}

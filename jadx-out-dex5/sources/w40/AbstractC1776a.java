package w40;

/* renamed from: w40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1776a implements w40.i, w40.j {
    @Override // w40.i
    public w40.i b(java.lang.String str, int i) {
        e(str, new java.lang.Integer(i));
        return this;
    }

    @Override // w40.i
    public w40.i c(java.lang.String str, double d) {
        e(str, new java.lang.Double(d));
        return this;
    }

    @Override // w40.i
    public boolean d(java.lang.String str) {
        return j(str, false);
    }

    @Override // w40.j
    public java.util.Set<java.lang.String> f() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // w40.i
    public w40.i g(java.lang.String str, long j) {
        e(str, new java.lang.Long(j));
        return this;
    }

    @Override // w40.i
    public long h(java.lang.String str, long j) {
        java.lang.Object objA = a(str);
        return objA == null ? j : ((java.lang.Long) objA).longValue();
    }

    @Override // w40.i
    public w40.i i(java.lang.String str, boolean z) {
        e(str, z ? java.lang.Boolean.TRUE : java.lang.Boolean.FALSE);
        return this;
    }

    @Override // w40.i
    public boolean j(java.lang.String str, boolean z) {
        java.lang.Object objA = a(str);
        return objA == null ? z : ((java.lang.Boolean) objA).booleanValue();
    }

    @Override // w40.i
    public int k(java.lang.String str, int i) {
        java.lang.Object objA = a(str);
        return objA == null ? i : ((java.lang.Integer) objA).intValue();
    }

    @Override // w40.i
    public boolean l(java.lang.String str) {
        return !j(str, false);
    }

    @Override // w40.i
    public double n(java.lang.String str, double d) {
        java.lang.Object objA = a(str);
        return objA == null ? d : ((java.lang.Double) objA).doubleValue();
    }
}

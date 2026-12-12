package w40;

/* renamed from: w40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1780e extends w40.AbstractC1776a {
    public final w40.i a;
    public final w40.i b;

    public C1780e(w40.i iVar, w40.i iVar2) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.a = iVar;
        this.b = iVar2;
    }

    @Override // w40.i
    public java.lang.Object a(java.lang.String str) {
        w40.i iVar;
        java.lang.Object objA = this.a.a(str);
        return (objA != null || (iVar = this.b) == null) ? objA : iVar.a(str);
    }

    @Override // w40.i
    @java.lang.Deprecated
    public w40.i copy() {
        return new w40.C1780e(this.a.copy(), this.b);
    }

    @Override // w40.i
    public w40.i e(java.lang.String str, java.lang.Object obj) {
        return this.a.e(str, obj);
    }

    @Override // w40.AbstractC1776a, w40.j
    public java.util.Set<java.lang.String> f() {
        java.util.HashSet hashSet = new java.util.HashSet(r(this.b));
        hashSet.addAll(r(this.a));
        return hashSet;
    }

    @Override // w40.i
    public boolean m(java.lang.String str) {
        return this.a.m(str);
    }

    public java.util.Set<java.lang.String> o() {
        return new java.util.HashSet(r(this.b));
    }

    @java.lang.Deprecated
    public w40.i p() {
        return this.b;
    }

    public java.util.Set<java.lang.String> q() {
        return new java.util.HashSet(r(this.a));
    }

    public final java.util.Set<java.lang.String> r(w40.i iVar) {
        if (iVar instanceof w40.j) {
            return ((w40.j) iVar).f();
        }
        throw new java.lang.UnsupportedOperationException("HttpParams instance does not implement HttpParamsNames");
    }
}

package n40;

@Q30.c
/* renamed from: n40.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1202k extends w40.AbstractC1776a {
    public final w40.i a;
    public final w40.i b;
    public final w40.i c;
    public final w40.i d;

    public C1202k(w40.i iVar, w40.i iVar2, w40.i iVar3, w40.i iVar4) {
        this.a = iVar;
        this.b = iVar2;
        this.c = iVar3;
        this.d = iVar4;
    }

    @Override // w40.i
    public java.lang.Object a(java.lang.String str) {
        w40.i iVar;
        w40.i iVar2;
        w40.i iVar3;
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Parameter name must not be null.");
        }
        w40.i iVar4 = this.d;
        java.lang.Object objA = iVar4 != null ? iVar4.a(str) : null;
        if (objA == null && (iVar3 = this.c) != null) {
            objA = iVar3.a(str);
        }
        if (objA == null && (iVar2 = this.b) != null) {
            objA = iVar2.a(str);
        }
        return (objA != null || (iVar = this.a) == null) ? objA : iVar.a(str);
    }

    @Override // w40.i
    public w40.i copy() {
        return this;
    }

    @Override // w40.i
    public w40.i e(java.lang.String str, java.lang.Object obj) throws java.lang.UnsupportedOperationException {
        throw new java.lang.UnsupportedOperationException("Setting parameters in a stack is not supported.");
    }

    @Override // w40.i
    public boolean m(java.lang.String str) {
        throw new java.lang.UnsupportedOperationException("Removing parameters in a stack is not supported.");
    }

    public final w40.i o() {
        return this.a;
    }

    public final w40.i p() {
        return this.b;
    }

    public final w40.i q() {
        return this.d;
    }

    public final w40.i r() {
        return this.c;
    }

    public C1202k(n40.C1202k c1202k) {
        this(c1202k.o(), c1202k.p(), c1202k.r(), c1202k.q());
    }

    public C1202k(n40.C1202k c1202k, w40.i iVar, w40.i iVar2, w40.i iVar3, w40.i iVar4) {
        this(iVar == null ? c1202k.o() : iVar, iVar2 == null ? c1202k.p() : iVar2, iVar3 == null ? c1202k.r() : iVar3, iVar4 == null ? c1202k.q() : iVar4);
    }
}

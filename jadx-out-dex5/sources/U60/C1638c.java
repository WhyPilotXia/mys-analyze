package u60;

/* renamed from: u60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1638c extends u60.l {
    public final int c;
    public final int d;
    public final boolean e;
    public final java.util.Set<java.lang.String> f;
    public final java.util.LinkedList<java.lang.String> g;
    public final java.util.LinkedList<java.lang.String> h;

    public C1638c(int i, int i2) {
        this(i, i2, true);
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return this;
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) throws java.io.IOException {
        G50.j jVarL;
        int iF0 = c1601g.F0();
        int iO0 = c1601g.o0(this.d);
        t60.AbstractC1603i abstractC1603iI = i(c1601g);
        java.lang.String strM0 = c1601g.m0();
        G50.k kVar = (G50.k) c1601g.v0(this.c, G50.k.class);
        if (kVar != null && (jVarL = kVar.L()) != null) {
            if (jVarL.v()) {
                return false;
            }
            if (jVarL.s() != 0) {
                return true;
            }
        }
        if (!c1601g.a1()) {
            if (e60.AbstractC0773A.j.d(iO0) && (!this.e || !abstractC1603iI.v0())) {
                f(strM0);
                this.g.addFirst(strM0);
            }
            int i = 0;
            while (true) {
                if (i >= iF0) {
                    break;
                }
                int iO02 = c1601g.o0(i);
                if (i != this.d && iO02 != 0 && e60.AbstractC0773A.j.d(iO02)) {
                    this.g.clear();
                    break;
                }
                i++;
            }
        }
        if (iO0 == 0) {
            return true;
        }
        int iO03 = c1601g.o0(this.c);
        if (iO03 != 0) {
            if (c1601g.e1()) {
                return true;
            }
            for (int i2 = 0; i2 < iF0; i2++) {
                if (i2 != this.c && i2 != this.d && (c1601g.o0(i2) != iO03 || !c1601g.I0(i2, this.c))) {
                    return true;
                }
            }
            return abstractC1603iI.z0(kVar == null ? null : kVar.L(), true, c1601g.a0());
        }
        if (!this.e || !abstractC1603iI.v0()) {
            return true;
        }
        this.f.add(abstractC1603iI.q());
        int i3 = 0;
        while (i3 < iF0 && (i3 == this.c || i3 == this.d || c1601g.o0(i3) == 0)) {
            i3++;
        }
        return i3 != iF0;
    }

    @Override // u60.l
    public boolean e() {
        return true;
    }

    public final void f(java.lang.String str) {
        java.lang.String strRemoveFirst = null;
        while (!this.g.isEmpty()) {
            if (str.startsWith(java.lang.String.valueOf(this.g.getFirst()) + '/')) {
                break;
            } else {
                strRemoveFirst = this.g.removeFirst();
            }
        }
        if (strRemoveFirst != null) {
            while (!this.h.isEmpty()) {
                if (!this.h.getLast().startsWith(strRemoveFirst + '/')) {
                    break;
                } else {
                    this.h.removeLast();
                }
            }
            this.h.addLast(strRemoveFirst);
        }
    }

    public java.util.Set<java.lang.String> g() {
        return this.f;
    }

    public java.util.List<java.lang.String> h() {
        java.util.LinkedList linkedList = new java.util.LinkedList(this.h);
        if (!this.g.isEmpty()) {
            java.lang.String last = this.g.getLast();
            while (!linkedList.isEmpty() && ((java.lang.String) linkedList.getLast()).startsWith(last)) {
                linkedList.removeLast();
            }
            linkedList.addLast(last);
        }
        return linkedList;
    }

    public final t60.AbstractC1603i i(t60.C1601g c1601g) {
        return (t60.AbstractC1603i) c1601g.v0(this.d, t60.AbstractC1603i.class);
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "INDEX_DIFF_FILTER";
    }

    public C1638c(int i, int i2, boolean z) {
        this.f = new java.util.HashSet();
        this.g = new java.util.LinkedList<>();
        this.h = new java.util.LinkedList<>();
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}

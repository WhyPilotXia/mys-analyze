package h60;

/* renamed from: h60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0990b {
    public static final F50.g b = new F50.g(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public final F50.b a;

    public C0990b() {
        this(new F50.l());
    }

    public static boolean a(F50.g gVar) {
        return gVar == b;
    }

    public static F50.g c(java.util.Iterator<F50.g> it) {
        return it.hasNext() ? it.next() : b;
    }

    public <S extends F50.t> h60.C0996h<S> b(F50.u<S> uVar, S s, S s2, S s3) {
        F50.g gVar;
        java.util.Iterator<F50.g> it;
        F50.g gVar2;
        int i;
        int i2;
        F50.u<S> uVar2 = uVar;
        java.util.ArrayList arrayList = new java.util.ArrayList(3);
        arrayList.add(s);
        arrayList.add(s2);
        arrayList.add(s3);
        h60.C0996h<S> c0996h = new h60.C0996h<>(arrayList);
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        if (s2.a() == 0) {
            if (s3.a() == 0 || this.a.d(uVar2, s, s3).isEmpty()) {
                c0996h.c(1, 0, 0, h60.C0991c.a.NO_CONFLICT);
            } else {
                c0996h.c(1, 0, 0, h60.C0991c.a.FIRST_CONFLICTING_RANGE);
                c0996h.c(2, 0, s3.a(), h60.C0991c.a.NEXT_CONFLICTING_RANGE);
            }
            return c0996h;
        }
        if (s3.a() == 0) {
            if (this.a.d(uVar2, s, s2).isEmpty()) {
                c0996h.c(2, 0, 0, h60.C0991c.a.NO_CONFLICT);
            } else {
                c0996h.c(1, 0, s2.a(), h60.C0991c.a.FIRST_CONFLICTING_RANGE);
                c0996h.c(2, 0, 0, h60.C0991c.a.NEXT_CONFLICTING_RANGE);
            }
            return c0996h;
        }
        java.util.Iterator<F50.g> it2 = this.a.d(uVar2, s, s2).iterator();
        java.util.Iterator<F50.g> it3 = this.a.d(uVar2, s, s3).iterator();
        F50.g gVarC = c(it2);
        F50.g gVarC2 = c(it3);
        int iG = 0;
        while (true) {
            if (a(gVarC2) && a(gVarC)) {
                break;
            }
            if (gVarC.g() < gVarC2.e()) {
                if (iG != gVarC.e()) {
                    c0996h.c(i5, iG, gVarC.e(), h60.C0991c.a.NO_CONFLICT);
                }
                c0996h.c(i4, gVarC.f(), gVarC.h(), h60.C0991c.a.NO_CONFLICT);
                iG = gVarC.g();
                gVarC = c(it2);
            } else if (gVarC2.g() < gVarC.e()) {
                if (iG != gVarC2.e()) {
                    c0996h.c(i5, iG, gVarC2.e(), h60.C0991c.a.NO_CONFLICT);
                }
                c0996h.c(i3, gVarC2.f(), gVarC2.h(), h60.C0991c.a.NO_CONFLICT);
                iG = gVarC2.g();
                gVarC2 = c(it3);
            } else {
                if (gVarC.e() != iG && gVarC2.e() != iG) {
                    c0996h.c(i5, iG, java.lang.Math.min(gVarC.e(), gVarC2.e()), h60.C0991c.a.NO_CONFLICT);
                }
                int iF = gVarC.f();
                int iF2 = gVarC2.f();
                if (gVarC.e() < gVarC2.e()) {
                    iF2 -= gVarC2.e() - gVarC.e();
                } else {
                    iF -= gVarC.e() - gVarC2.e();
                }
                F50.g gVarC3 = c(it2);
                F50.g gVar3 = gVarC2;
                F50.g gVarC4 = c(it3);
                while (true) {
                    if (gVarC.g() < gVarC4.e()) {
                        if (gVar3.g() < gVarC3.e()) {
                            break;
                        }
                        gVarC = gVarC3;
                        gVarC3 = c(it2);
                    } else {
                        gVar3 = gVarC4;
                        gVarC4 = c(it3);
                    }
                }
                int iH = gVarC.h();
                int iH2 = gVar3.h();
                if (gVarC.g() < gVar3.g()) {
                    iH += gVar3.g() - gVarC.g();
                } else {
                    iH2 += gVarC.g() - gVar3.g();
                }
                int i6 = iH - iF;
                int i7 = i6 - (iH2 - iF2);
                if (i7 > 0) {
                    i6 -= i7;
                }
                java.util.Iterator<F50.g> it4 = it2;
                int i8 = 0;
                while (true) {
                    gVar = gVarC3;
                    if (i8 >= i6) {
                        it = it3;
                        break;
                    }
                    it = it3;
                    if (!uVar2.a(s2, iF + i8, s3, iF2 + i8)) {
                        break;
                    }
                    i8++;
                    gVarC3 = gVar;
                    it3 = it;
                }
                int i9 = i6 - i8;
                int i10 = 0;
                while (true) {
                    if (i10 >= i9) {
                        gVar2 = gVarC4;
                        break;
                    }
                    gVar2 = gVarC4;
                    if (!uVar2.a(s2, (iH - i10) - 1, s3, (iH2 - i10) - 1)) {
                        break;
                    }
                    i10++;
                    gVarC4 = gVar2;
                }
                int i11 = i9 - i10;
                if (i8 > 0) {
                    i = 1;
                    c0996h.c(1, iF, iF + i8, h60.C0991c.a.NO_CONFLICT);
                } else {
                    i = 1;
                }
                if (i11 > 0 || i7 != 0) {
                    c0996h.c(i, iF + i8, iH - i10, h60.C0991c.a.FIRST_CONFLICTING_RANGE);
                    i2 = 2;
                    c0996h.c(2, iF2 + i8, iH2 - i10, h60.C0991c.a.NEXT_CONFLICTING_RANGE);
                } else {
                    i2 = 2;
                }
                if (i10 > 0) {
                    c0996h.c(i, iH - i10, iH, h60.C0991c.a.NO_CONFLICT);
                }
                iG = java.lang.Math.max(gVarC.g(), gVar3.g());
                i4 = i;
                i3 = i2;
                it2 = it4;
                gVarC = gVar;
                it3 = it;
                gVarC2 = gVar2;
                i5 = 0;
                uVar2 = uVar;
            }
        }
        if (iG < s.a()) {
            c0996h.c(i5, iG, s.a(), h60.C0991c.a.NO_CONFLICT);
        }
        return c0996h;
    }

    public C0990b(F50.b bVar) {
        this.a = bVar;
    }
}

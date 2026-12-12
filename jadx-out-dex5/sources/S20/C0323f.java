package S20;

/* renamed from: S20.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0323f extends S20.AbstractC0322e {
    public static final int K = 197;
    public static final int L = 42;
    public static final int M = 196;
    public static final int N = 185;
    public static final int O = 170;
    public static final int P = 132;
    public static final int Q = 171;
    public static final int R = 255;
    public java.util.List A;
    public java.util.List B;
    public java.lang.String C;
    public java.lang.String D;
    public java.lang.String E;
    public final S20.A F;
    public final java.util.Map G;
    public int H;
    public int I;
    public final S20.A J;
    public final S20.x f;
    public final S20.N g;
    public final S20.A h;
    public final S20.A i;
    public final S20.A j;
    public final S20.A k;
    public final S20.A l;
    public final S20.A m;
    public final java.util.List n;
    public final java.util.List o;
    public final java.util.List p;
    public final java.util.List q;
    public final java.util.List r;
    public final java.util.List s;
    public final java.util.List t;
    public final java.util.List u;
    public final java.util.List v;
    public final java.util.List w;
    public java.util.List x;
    public final java.util.List y;
    public java.util.List z;

    public C0323f(S20.x xVar, S20.N n, int i) {
        super(i, n.m());
        this.h = new S20.A();
        this.i = new S20.A();
        this.j = new S20.A();
        this.k = new S20.A();
        this.l = new S20.A();
        this.m = new S20.A();
        this.n = new java.util.ArrayList();
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        this.q = new java.util.ArrayList();
        this.r = new java.util.ArrayList();
        this.s = new java.util.ArrayList();
        this.t = new java.util.ArrayList();
        this.u = new java.util.ArrayList();
        this.v = new java.util.ArrayList();
        this.w = new java.util.ArrayList();
        this.x = new java.util.ArrayList();
        this.y = new java.util.ArrayList();
        this.z = new java.util.ArrayList();
        this.A = new java.util.ArrayList();
        this.B = new java.util.ArrayList();
        this.F = new S20.A();
        this.G = new java.util.HashMap();
        this.J = new S20.A();
        this.f = xVar;
        this.g = n;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A(int i, int i2) {
        if (i == 16) {
            this.h.b(i);
            this.k.b(i2 & 255);
            this.H += 2;
        } else if (i == 17) {
            this.h.b(i);
            this.l.b(i2);
            this.H += 3;
        } else if (i == 188) {
        }
        v();
    }

    public void B(int i, org.objectweb.asm.Label label) {
        this.h.b(i);
        this.n.add(label);
        this.J.b(this.H);
        this.H += 3;
        v();
    }

    public void C(org.objectweb.asm.Label label) {
        this.G.put(label, java.lang.Integer.valueOf(this.H));
    }

    public void D(java.lang.Object obj) {
        S20.AbstractC0325h abstractC0325hH = this.f.H(obj);
        if (this.g.n() || (abstractC0325hH instanceof S20.C0329l) || (abstractC0325hH instanceof S20.C0326i)) {
            this.H += 3;
            if (abstractC0325hH instanceof S20.C0328k) {
                this.h.b(237);
                this.o.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.C0327j) {
                this.h.b(238);
                this.p.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.C0329l) {
                this.h.b(20);
                this.q.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.C0326i) {
                this.h.b(239);
                this.r.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.p) {
                this.h.b(19);
                this.s.add(abstractC0325hH);
            } else {
                if (!(abstractC0325hH instanceof S20.C0324g)) {
                    throw new java.lang.RuntimeException("Constant should not be null");
                }
                this.h.b(236);
                this.t.add(abstractC0325hH);
            }
        } else {
            this.H += 2;
            if (abstractC0325hH instanceof S20.C0328k) {
                this.h.b(v20.C1643b.j);
                this.o.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.C0327j) {
                this.h.b(235);
                this.p.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.p) {
                this.h.b(18);
                this.s.add(abstractC0325hH);
            } else if (abstractC0325hH instanceof S20.C0324g) {
                this.h.b(233);
                this.t.add(abstractC0325hH);
            }
        }
        v();
    }

    public void E(org.objectweb.asm.Label label, int[] iArr, org.objectweb.asm.Label[] labelArr) {
        this.h.b(Q);
        this.n.add(label);
        this.J.b(this.H);
        this.i.b(iArr.length);
        for (int i = 0; i < labelArr.length; i++) {
            this.j.b(iArr[i]);
            this.n.add(labelArr[i]);
            this.J.b(this.H);
        }
        int i2 = this.H;
        this.H = i2 + ((i2 + 1) % 4 != 0 ? 4 - ((i2 + 1) % 4) : 0) + 9 + (iArr.length * 8);
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void F(int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        int i2 = this.H;
        this.H = i2 + 3;
        switch (i) {
            case 182:
            case 183:
            case 184:
                if (this.h.l() > 0) {
                    S20.A a = this.h;
                    boolean z = true;
                    if (a.e(a.l() - 1) == 42) {
                        S20.A a2 = this.h;
                        a2.k(a2.l() - 1);
                        i += 7;
                    } else {
                        z = false;
                    }
                    if (str.equals(this.C)) {
                        i += 24;
                        if (str2.equals(T20.r.q) && i == 207) {
                            this.B.add(this.f.D(str, str2, str3));
                            i = 230;
                        } else {
                            this.z.add(this.f.D(str, str2, str3));
                        }
                    } else if (str.equals(this.D)) {
                        i += 38;
                        if (str2.equals(T20.r.q) && i == 221) {
                            this.B.add(this.f.D(str, str2, str3));
                            i = 231;
                        } else {
                            this.A.add(this.f.D(str, str2, str3));
                        }
                    } else {
                        if (z) {
                            i -= 7;
                            this.h.b(42);
                        }
                        if (str2.equals(T20.r.q) && i == 183 && str.equals(this.E)) {
                            this.B.add(this.f.D(str, str2, str3));
                            i = 232;
                        } else {
                            this.v.add(this.f.D(str, str2, str3));
                        }
                    }
                    this.h.b(i);
                    break;
                }
                break;
            case N /* 185 */:
                this.H = i2 + 5;
                this.w.add(this.f.B(str, str2, str3));
                this.h.b(N);
                break;
        }
        v();
    }

    public void G(java.lang.String str, int i) {
        this.H += 4;
        v();
        this.h.b(K);
        this.t.add(this.f.x(str));
        this.k.b(i & 255);
    }

    public void H(int i, int i2, org.objectweb.asm.Label label, org.objectweb.asm.Label[] labelArr) {
        this.h.b(O);
        this.n.add(label);
        this.J.b(this.H);
        this.j.b(i);
        this.i.b(labelArr.length);
        for (org.objectweb.asm.Label label2 : labelArr) {
            this.n.add(label2);
            this.J.b(this.H);
        }
        int i3 = this.H;
        this.H = i3 + (i3 % 4 != 0 ? 4 - (i3 % 4) : 0) + 12 + (labelArr.length * 4);
        v();
    }

    public void I(int i, java.lang.String str) {
        this.H += 3;
        v();
        this.h.b(i);
        this.t.add(this.f.x(str));
        if (i == 187) {
            this.E = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void J(int i, int i2) {
        if (i2 > 255) {
            this.H += 4;
            this.h.b(196);
            this.h.b(i);
            this.m.b(i2);
        } else if (i2 > 3 || i == 169) {
            this.H += 2;
            this.h.b(i);
            this.m.b(i2);
        } else {
            this.H++;
            switch (i) {
                case 21:
                    this.h.b(i + 5 + i2);
                    break;
                case 22:
                    this.h.b(i + 8 + i2);
                    break;
                case 23:
                    this.h.b(i + 11 + i2);
                    break;
                case 24:
                    this.h.b(i + 14 + i2);
                    break;
                case 25:
                    this.h.b(i + 17 + i2);
                    break;
                default:
                    switch (i) {
                    }
            }
        }
        v();
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing byte code bands...");
        int[] iArrM = this.h.m();
        S20.C0320c c0320c = S20.u.d;
        byte[] bArrE = e("bcCodes", iArrM, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from bcCodes[" + this.h.l() + "]");
        int[] iArrM2 = this.i.m();
        S20.C0320c c0320c2 = S20.u.j;
        byte[] bArrE2 = e("bcCaseCount", iArrM2, c0320c2);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from bcCaseCount[" + this.i.l() + "]");
        int[] iArrM3 = this.j.m();
        S20.C0320c c0320c3 = S20.u.f;
        byte[] bArrE3 = e("bcCaseValue", iArrM3, c0320c3);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from bcCaseValue[" + this.j.l() + "]");
        byte[] bArrE4 = e("bcByte", this.k.m(), c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from bcByte[" + this.k.l() + "]");
        byte[] bArrE5 = e("bcShort", this.l.m(), c0320c3);
        outputStream.write(bArrE5);
        S20.K.h("Wrote " + bArrE5.length + " bytes from bcShort[" + this.l.l() + "]");
        byte[] bArrE6 = e("bcLocal", this.m.m(), c0320c2);
        outputStream.write(bArrE6);
        S20.K.h("Wrote " + bArrE6.length + " bytes from bcLocal[" + this.m.l() + "]");
        byte[] bArrE7 = e("bcLabel", l(this.n), S20.u.c);
        outputStream.write(bArrE7);
        S20.K.h("Wrote " + bArrE7.length + " bytes from bcLabel[" + this.n.size() + "]");
        byte[] bArrE8 = e("bcIntref", c(this.o), c0320c3);
        outputStream.write(bArrE8);
        S20.K.h("Wrote " + bArrE8.length + " bytes from bcIntref[" + this.o.size() + "]");
        byte[] bArrE9 = e("bcFloatRef", c(this.p), c0320c3);
        outputStream.write(bArrE9);
        S20.K.h("Wrote " + bArrE9.length + " bytes from bcFloatRef[" + this.p.size() + "]");
        byte[] bArrE10 = e("bcLongRef", c(this.q), c0320c3);
        outputStream.write(bArrE10);
        S20.K.h("Wrote " + bArrE10.length + " bytes from bcLongRef[" + this.q.size() + "]");
        byte[] bArrE11 = e("bcDoubleRef", c(this.r), c0320c3);
        outputStream.write(bArrE11);
        S20.K.h("Wrote " + bArrE11.length + " bytes from bcDoubleRef[" + this.r.size() + "]");
        byte[] bArrE12 = e("bcStringRef", c(this.s), c0320c3);
        outputStream.write(bArrE12);
        S20.K.h("Wrote " + bArrE12.length + " bytes from bcStringRef[" + this.s.size() + "]");
        byte[] bArrE13 = e("bcClassRef", d(this.t), c0320c2);
        outputStream.write(bArrE13);
        S20.K.h("Wrote " + bArrE13.length + " bytes from bcClassRef[" + this.t.size() + "]");
        byte[] bArrE14 = e("bcFieldRef", c(this.u), c0320c3);
        outputStream.write(bArrE14);
        S20.K.h("Wrote " + bArrE14.length + " bytes from bcFieldRef[" + this.u.size() + "]");
        byte[] bArrE15 = e("bcMethodRef", c(this.v), c0320c2);
        outputStream.write(bArrE15);
        S20.K.h("Wrote " + bArrE15.length + " bytes from bcMethodRef[" + this.v.size() + "]");
        byte[] bArrE16 = e("bcIMethodRef", c(this.w), c0320c3);
        outputStream.write(bArrE16);
        S20.K.h("Wrote " + bArrE16.length + " bytes from bcIMethodRef[" + this.w.size() + "]");
        byte[] bArrE17 = e("bcThisField", l(this.x), c0320c2);
        outputStream.write(bArrE17);
        S20.K.h("Wrote " + bArrE17.length + " bytes from bcThisField[" + this.x.size() + "]");
        byte[] bArrE18 = e("bcSuperField", l(this.y), c0320c2);
        outputStream.write(bArrE18);
        S20.K.h("Wrote " + bArrE18.length + " bytes from bcSuperField[" + this.y.size() + "]");
        byte[] bArrE19 = e("bcThisMethod", l(this.z), c0320c2);
        outputStream.write(bArrE19);
        S20.K.h("Wrote " + bArrE19.length + " bytes from bcThisMethod[" + this.z.size() + "]");
        byte[] bArrE20 = e("bcSuperMethod", l(this.A), c0320c2);
        outputStream.write(bArrE20);
        S20.K.h("Wrote " + bArrE20.length + " bytes from bcSuperMethod[" + this.A.size() + "]");
        byte[] bArrE21 = e("bcInitRef", l(this.B), c0320c2);
        outputStream.write(bArrE21);
        S20.K.h("Wrote " + bArrE21.length + " bytes from bcInitRef[" + this.B.size() + "]");
    }

    public void r() {
        this.x = s(this.x);
        this.z = s(this.z);
        this.A = s(this.A);
        this.B = t(this.B);
    }

    public final java.util.List s(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(java.lang.Integer.valueOf(((S20.C0330m) list.get(i)).j()));
        }
        return arrayList;
    }

    public final java.util.List t(java.util.List list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(java.lang.Integer.valueOf(((S20.C0330m) list.get(i)).n()));
        }
        return arrayList;
    }

    public void u(java.lang.String str, java.lang.String str2) {
        this.C = str;
        this.D = str2;
    }

    public final void v() {
        if (this.F.j()) {
            this.F.b(0);
        }
        this.I++;
        for (int iL = this.F.l(); iL < this.H; iL++) {
            this.F.b(-1);
        }
        this.F.b(this.I);
    }

    public void w() {
        for (int i = 0; i < this.F.l(); i++) {
            if (this.F.e(i) == -1) {
                this.F.k(i);
                S20.A a = this.F;
                int i2 = this.I + 1;
                this.I = i2;
                a.a(i, i2);
            }
        }
        int i3 = this.I;
        if (i3 != 0) {
            if (i3 + 1 != this.F.l()) {
                throw new java.lang.RuntimeException("Mistake made with renumbering");
            }
            for (int size = this.n.size() - 1; size >= 0; size--) {
                java.lang.Object obj = this.n.get(size);
                if (obj instanceof java.lang.Integer) {
                    break;
                }
                if (obj instanceof org.objectweb.asm.Label) {
                    this.n.remove(size);
                    this.n.add(size, java.lang.Integer.valueOf(this.F.e(((java.lang.Integer) this.G.get(obj)).intValue()) - this.F.e(this.J.e(size))));
                }
            }
            this.h.b(255);
            this.g.i().M(this.F, this.G);
            this.F.d();
            this.G.clear();
            this.H = 0;
            this.I = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void x(int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        boolean z;
        this.H += 3;
        v();
        if (this.h.l() > 0) {
            S20.A a = this.h;
            z = true;
            if (a.e(a.l() - 1) == 42) {
                S20.A a2 = this.h;
                a2.k(a2.l() - 1);
            } else {
                z = false;
            }
        }
        S20.C0330m c0330mZ = this.f.z(str, str2, str3);
        if (z) {
            i += 7;
        }
        if (str.equals(this.C)) {
            i += 24;
            this.x.add(c0330mZ);
        } else {
            if (z) {
                i -= 7;
                this.h.b(42);
            }
            this.u.add(c0330mZ);
        }
        this.h.b(i);
    }

    public void y(int i, int i2) {
        if (i > 255 || i2 > 255) {
            this.H += 6;
            this.h.b(196);
            this.h.b(132);
            this.m.b(i);
            this.l.b(i2);
        } else {
            this.H += 3;
            this.h.b(132);
            this.m.b(i);
            this.k.b(i2 & 255);
        }
        v();
    }

    public void z(int i) {
        if (i >= 202) {
            throw new java.lang.RuntimeException("Non-standard bytecode instructions not supported");
        }
        this.h.b(i);
        this.H++;
        v();
    }
}

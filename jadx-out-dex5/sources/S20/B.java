package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B extends S20.AbstractC0322e {
    public static final int B = 0;
    public static final int C = 1;
    public static final int D = 2;
    public final int A;
    public final java.lang.String f;
    public int g;
    public S20.A h;
    public S20.A i;
    public java.util.List j;
    public S20.A k;
    public java.util.List l;
    public java.util.List m;
    public java.util.List n;
    public java.util.List o;
    public java.util.List p;
    public java.util.List q;
    public java.util.List r;
    public java.util.List s;
    public java.util.List t;
    public java.util.List u;
    public S20.A v;
    public java.util.List w;
    public S20.A x;
    public java.util.List y;
    public final S20.x z;

    public B(java.lang.String str, int i, S20.x xVar, S20.O o, int i2) {
        super(i2, o);
        this.g = 0;
        this.h = new S20.A();
        this.i = new S20.A();
        this.j = new java.util.ArrayList();
        this.k = new S20.A();
        this.l = new java.util.ArrayList();
        this.m = new java.util.ArrayList();
        this.n = new java.util.ArrayList();
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        this.q = new java.util.ArrayList();
        this.r = new java.util.ArrayList();
        this.s = new java.util.ArrayList();
        this.t = new java.util.ArrayList();
        this.u = new java.util.ArrayList();
        this.v = new S20.A();
        this.w = new java.util.ArrayList();
        this.x = new S20.A();
        this.y = new java.util.ArrayList();
        this.f = str;
        this.z = xVar;
        this.A = i;
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing metadata band group...");
        if (t()) {
            int i = this.A;
            java.lang.String str = i == 0 ? "Class" : i == 1 ? "Field" : "Method";
            if (!this.f.equals("AD")) {
                if (this.f.indexOf(80) != -1) {
                    byte[] bArrE = e(str + "_" + this.f + " param_NB", this.h.m(), S20.u.d);
                    outputStream.write(bArrE);
                    S20.K.h("Wrote " + bArrE.length + " bytes from " + str + "_" + this.f + " anno_N[" + this.h.l() + "]");
                }
                java.lang.String str2 = str + "_" + this.f + " anno_N";
                int[] iArrM = this.i.m();
                S20.C0320c c0320c = S20.u.j;
                byte[] bArrE2 = e(str2, iArrM, c0320c);
                outputStream.write(bArrE2);
                S20.K.h("Wrote " + bArrE2.length + " bytes from " + str + "_" + this.f + " anno_N[" + this.i.l() + "]");
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(str);
                sb.append("_");
                sb.append(this.f);
                sb.append(" type_RS");
                byte[] bArrE3 = e(sb.toString(), c(this.j), c0320c);
                outputStream.write(bArrE3);
                S20.K.h("Wrote " + bArrE3.length + " bytes from " + str + "_" + this.f + " type_RS[" + this.j.size() + "]");
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append(str);
                sb2.append("_");
                sb2.append(this.f);
                sb2.append(" pair_N");
                byte[] bArrE4 = e(sb2.toString(), this.k.m(), c0320c);
                outputStream.write(bArrE4);
                S20.K.h("Wrote " + bArrE4.length + " bytes from " + str + "_" + this.f + " pair_N[" + this.k.l() + "]");
                java.lang.StringBuilder sb3 = new java.lang.StringBuilder();
                sb3.append(str);
                sb3.append("_");
                sb3.append(this.f);
                sb3.append(" name_RU");
                byte[] bArrE5 = e(sb3.toString(), c(this.l), c0320c);
                outputStream.write(bArrE5);
                S20.K.h("Wrote " + bArrE5.length + " bytes from " + str + "_" + this.f + " name_RU[" + this.l.size() + "]");
            }
            byte[] bArrE6 = e(str + "_" + this.f + " T", z(this.m), S20.u.d);
            outputStream.write(bArrE6);
            S20.K.h("Wrote " + bArrE6.length + " bytes from " + str + "_" + this.f + " T[" + this.m.size() + "]");
            java.lang.StringBuilder sb4 = new java.lang.StringBuilder();
            sb4.append(str);
            sb4.append("_");
            sb4.append(this.f);
            sb4.append(" caseI_KI");
            java.lang.String string = sb4.toString();
            int[] iArrC = c(this.n);
            S20.C0320c c0320c2 = S20.u.j;
            byte[] bArrE7 = e(string, iArrC, c0320c2);
            outputStream.write(bArrE7);
            S20.K.h("Wrote " + bArrE7.length + " bytes from " + str + "_" + this.f + " caseI_KI[" + this.n.size() + "]");
            java.lang.StringBuilder sb5 = new java.lang.StringBuilder();
            sb5.append(str);
            sb5.append("_");
            sb5.append(this.f);
            sb5.append(" caseD_KD");
            byte[] bArrE8 = e(sb5.toString(), c(this.o), c0320c2);
            outputStream.write(bArrE8);
            S20.K.h("Wrote " + bArrE8.length + " bytes from " + str + "_" + this.f + " caseD_KD[" + this.o.size() + "]");
            java.lang.StringBuilder sb6 = new java.lang.StringBuilder();
            sb6.append(str);
            sb6.append("_");
            sb6.append(this.f);
            sb6.append(" caseF_KF");
            byte[] bArrE9 = e(sb6.toString(), c(this.p), c0320c2);
            outputStream.write(bArrE9);
            S20.K.h("Wrote " + bArrE9.length + " bytes from " + str + "_" + this.f + " caseF_KF[" + this.p.size() + "]");
            java.lang.StringBuilder sb7 = new java.lang.StringBuilder();
            sb7.append(str);
            sb7.append("_");
            sb7.append(this.f);
            sb7.append(" caseJ_KJ");
            byte[] bArrE10 = e(sb7.toString(), c(this.q), c0320c2);
            outputStream.write(bArrE10);
            S20.K.h("Wrote " + bArrE10.length + " bytes from " + str + "_" + this.f + " caseJ_KJ[" + this.q.size() + "]");
            java.lang.StringBuilder sb8 = new java.lang.StringBuilder();
            sb8.append(str);
            sb8.append("_");
            sb8.append(this.f);
            sb8.append(" casec_RS");
            byte[] bArrE11 = e(sb8.toString(), c(this.r), c0320c2);
            outputStream.write(bArrE11);
            S20.K.h("Wrote " + bArrE11.length + " bytes from " + str + "_" + this.f + " casec_RS[" + this.r.size() + "]");
            java.lang.StringBuilder sb9 = new java.lang.StringBuilder();
            sb9.append(str);
            sb9.append("_");
            sb9.append(this.f);
            sb9.append(" caseet_RS");
            byte[] bArrE12 = e(sb9.toString(), c(this.s), c0320c2);
            outputStream.write(bArrE12);
            S20.K.h("Wrote " + bArrE12.length + " bytes from " + str + "_" + this.f + " caseet_RS[" + this.s.size() + "]");
            java.lang.StringBuilder sb10 = new java.lang.StringBuilder();
            sb10.append(str);
            sb10.append("_");
            sb10.append(this.f);
            sb10.append(" caseec_RU");
            byte[] bArrE13 = e(sb10.toString(), c(this.t), c0320c2);
            outputStream.write(bArrE13);
            S20.K.h("Wrote " + bArrE13.length + " bytes from " + str + "_" + this.f + " caseec_RU[" + this.t.size() + "]");
            java.lang.StringBuilder sb11 = new java.lang.StringBuilder();
            sb11.append(str);
            sb11.append("_");
            sb11.append(this.f);
            sb11.append(" cases_RU");
            byte[] bArrE14 = e(sb11.toString(), c(this.u), c0320c2);
            outputStream.write(bArrE14);
            S20.K.h("Wrote " + bArrE14.length + " bytes from " + str + "_" + this.f + " cases_RU[" + this.u.size() + "]");
            java.lang.StringBuilder sb12 = new java.lang.StringBuilder();
            sb12.append(str);
            sb12.append("_");
            sb12.append(this.f);
            sb12.append(" casearray_N");
            byte[] bArrE15 = e(sb12.toString(), this.v.m(), c0320c2);
            outputStream.write(bArrE15);
            S20.K.h("Wrote " + bArrE15.length + " bytes from " + str + "_" + this.f + " casearray_N[" + this.v.l() + "]");
            java.lang.StringBuilder sb13 = new java.lang.StringBuilder();
            sb13.append(str);
            sb13.append("_");
            sb13.append(this.f);
            sb13.append(" nesttype_RS");
            byte[] bArrE16 = e(sb13.toString(), c(this.w), c0320c2);
            outputStream.write(bArrE16);
            S20.K.h("Wrote " + bArrE16.length + " bytes from " + str + "_" + this.f + " nesttype_RS[" + this.w.size() + "]");
            java.lang.StringBuilder sb14 = new java.lang.StringBuilder();
            sb14.append(str);
            sb14.append("_");
            sb14.append(this.f);
            sb14.append(" nestpair_N");
            byte[] bArrE17 = e(sb14.toString(), this.x.m(), c0320c2);
            outputStream.write(bArrE17);
            S20.K.h("Wrote " + bArrE17.length + " bytes from " + str + "_" + this.f + " nestpair_N[" + this.x.l() + "]");
            java.lang.StringBuilder sb15 = new java.lang.StringBuilder();
            sb15.append(str);
            sb15.append("_");
            sb15.append(this.f);
            sb15.append(" nestname_RU");
            byte[] bArrE18 = e(sb15.toString(), c(this.y), c0320c2);
            outputStream.write(bArrE18);
            S20.K.h("Wrote " + bArrE18.length + " bytes from " + str + "_" + this.f + " nestname_RU[" + this.y.size() + "]");
        }
    }

    public void r(java.lang.String str, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7) {
        this.j.add(this.z.F(str));
        this.k.b(list.size());
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            this.l.add(this.z.G((java.lang.String) it.next()));
        }
        java.util.Iterator it2 = list3.iterator();
        java.util.Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            java.lang.String str2 = (java.lang.String) it3.next();
            this.m.add(str2);
            if (str2.equals("B") || str2.equals("C") || str2.equals("I") || str2.equals("S") || str2.equals("Z")) {
                this.n.add(this.z.H((java.lang.Integer) it2.next()));
            } else if (str2.equals("D")) {
                this.o.add(this.z.H((java.lang.Double) it2.next()));
            } else if (str2.equals("F")) {
                this.p.add(this.z.H((java.lang.Float) it2.next()));
            } else if (str2.equals("J")) {
                this.q.add(this.z.H((java.lang.Long) it2.next()));
            } else if (str2.equals("c")) {
                this.r.add(this.z.F((java.lang.String) it2.next()));
            } else if (str2.equals("e")) {
                java.lang.String str3 = (java.lang.String) it2.next();
                java.lang.String str4 = (java.lang.String) it2.next();
                this.s.add(this.z.F(str3));
                this.t.add(this.z.G(str4));
            } else if (str2.equals(org.chromium.net.AbstractC1305s.a)) {
                this.u.add(this.z.G((java.lang.String) it2.next()));
            }
        }
        java.util.Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            int iIntValue = ((java.lang.Integer) it4.next()).intValue();
            this.v.b(iIntValue);
            this.g += iIntValue;
        }
        java.util.Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            this.w.add(this.z.F((java.lang.String) it5.next()));
        }
        java.util.Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            this.y.add(this.z.G((java.lang.String) it6.next()));
        }
        java.util.Iterator it7 = list7.iterator();
        while (it7.hasNext()) {
            java.lang.Integer num = (java.lang.Integer) it7.next();
            this.x.b(num.intValue());
            this.g += num.intValue();
        }
    }

    public void s(int i, int[] iArr, S20.A a, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7, java.util.List list8) {
        this.h.b(i);
        for (int i2 : iArr) {
            this.i.b(i2);
        }
        this.k.c(a);
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            this.j.add(this.z.F((java.lang.String) it.next()));
        }
        java.util.Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.l.add(this.z.G((java.lang.String) it2.next()));
        }
        java.util.Iterator it3 = list4.iterator();
        java.util.Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            java.lang.String str = (java.lang.String) it4.next();
            this.m.add(str);
            if (str.equals("B") || str.equals("C") || str.equals("I") || str.equals("S") || str.equals("Z")) {
                this.n.add(this.z.H((java.lang.Integer) it3.next()));
            } else if (str.equals("D")) {
                this.o.add(this.z.H((java.lang.Double) it3.next()));
            } else if (str.equals("F")) {
                this.p.add(this.z.H((java.lang.Float) it3.next()));
            } else if (str.equals("J")) {
                this.q.add(this.z.H((java.lang.Long) it3.next()));
            } else if (str.equals("c")) {
                this.r.add(this.z.F((java.lang.String) it3.next()));
            } else if (str.equals("e")) {
                java.lang.String str2 = (java.lang.String) it3.next();
                java.lang.String str3 = (java.lang.String) it3.next();
                this.s.add(this.z.F(str2));
                this.t.add(this.z.G(str3));
            } else if (str.equals(org.chromium.net.AbstractC1305s.a)) {
                this.u.add(this.z.G((java.lang.String) it3.next()));
            }
        }
        java.util.Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((java.lang.Integer) it5.next()).intValue();
            this.v.b(iIntValue);
            this.g += iIntValue;
        }
        java.util.Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            this.w.add(this.z.F((java.lang.String) it6.next()));
        }
        java.util.Iterator it7 = list7.iterator();
        while (it7.hasNext()) {
            this.y.add(this.z.G((java.lang.String) it7.next()));
        }
        java.util.Iterator it8 = list8.iterator();
        while (it8.hasNext()) {
            java.lang.Integer num = (java.lang.Integer) it8.next();
            this.x.b(num.intValue());
            this.g += num.intValue();
        }
    }

    public boolean t() {
        return this.j.size() > 0;
    }

    public void u() {
        this.i.i(r0.l() - 1);
    }

    public void v() {
        this.i.b(1);
    }

    public int w() {
        return this.g;
    }

    public void x() {
        int iK = this.i.k(r0.l() - 1);
        for (int i = 0; i < iK; i++) {
            this.j.remove(r3.size() - 1);
            int iK2 = this.k.k(r3.l() - 1);
            for (int i2 = 0; i2 < iK2; i2++) {
                y();
            }
        }
    }

    public final void y() {
        java.lang.String str = (java.lang.String) this.m.remove(r0.size() - 1);
        if (str.equals("B") || str.equals("C") || str.equals("I") || str.equals("S") || str.equals("Z")) {
            this.n.remove(r0.size() - 1);
            return;
        }
        if (str.equals("D")) {
            this.o.remove(r0.size() - 1);
            return;
        }
        if (str.equals("F")) {
            this.p.remove(r0.size() - 1);
            return;
        }
        if (str.equals("J")) {
            this.q.remove(r0.size() - 1);
            return;
        }
        if (str.equals("C")) {
            this.r.remove(r0.size() - 1);
            return;
        }
        if (str.equals("e")) {
            this.s.remove(r0.size() - 1);
            this.t.remove(this.s.size() - 1);
            return;
        }
        if (str.equals(org.chromium.net.AbstractC1305s.a)) {
            this.u.remove(r0.size() - 1);
            return;
        }
        int i = 0;
        if (str.equals("[")) {
            int iK = this.v.k(r0.l() - 1);
            this.g -= iK;
            while (i < iK) {
                y();
                i++;
            }
            return;
        }
        if (str.equals("@")) {
            this.w.remove(r0.size() - 1);
            int iK2 = this.x.k(r0.l() - 1);
            this.g -= iK2;
            while (i < iK2) {
                y();
                i++;
            }
        }
    }

    public final int[] z(java.util.List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = ((java.lang.String) list.get(i)).charAt(0);
        }
        return iArr;
    }
}

package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class x extends S20.AbstractC0322e {
    public final S20.N A;
    public final java.util.Set f;
    public final java.util.Set g;
    public final java.util.Set h;
    public final java.util.Set i;
    public final java.util.Set j;
    public final java.util.Set k;
    public final java.util.Set l;
    public final java.util.Set m;
    public final java.util.Set n;
    public final java.util.Set o;
    public final java.util.Set p;
    public final java.util.Set q;
    public final java.util.Set r;
    public final java.util.Map s;
    public final java.util.Map t;
    public final java.util.Map u;
    public final java.util.Map v;
    public final java.util.Map w;
    public final java.util.Map x;
    public final java.util.Map y;
    public final java.util.Map z;

    public x(S20.N n, int i) {
        super(i, n.m());
        java.util.HashSet hashSet = new java.util.HashSet();
        this.f = hashSet;
        this.g = new java.util.TreeSet();
        this.h = new java.util.TreeSet();
        this.i = new java.util.TreeSet();
        this.j = new java.util.TreeSet();
        this.k = new java.util.TreeSet();
        this.l = new java.util.TreeSet();
        this.m = new java.util.TreeSet();
        this.n = new java.util.TreeSet();
        this.o = new java.util.TreeSet();
        this.p = new java.util.TreeSet();
        this.q = new java.util.TreeSet();
        this.r = new java.util.TreeSet();
        this.s = new java.util.HashMap();
        this.t = new java.util.HashMap();
        this.u = new java.util.HashMap();
        this.v = new java.util.HashMap();
        this.w = new java.util.HashMap();
        this.x = new java.util.HashMap();
        this.y = new java.util.HashMap();
        this.z = new java.util.HashMap();
        this.A = n;
        hashSet.add(T20.c.w);
        hashSet.add(T20.c.J);
        hashSet.add(T20.c.H);
        hashSet.add(T20.c.K);
        hashSet.add(T20.c.I);
        hashSet.add(T20.c.y);
        hashSet.add(T20.c.E);
        hashSet.add(T20.c.F);
        hashSet.add(T20.c.G);
        hashSet.add(T20.c.z);
        hashSet.add(T20.c.A);
        hashSet.add(T20.c.B);
        hashSet.add(T20.c.C);
        hashSet.add(T20.c.D);
        hashSet.add(T20.c.L);
        hashSet.add(T20.c.M);
    }

    public S20.C0330m A(S20.C0324g c0324g, java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = c0324g.toString() + ":" + str + ":" + str2;
        S20.C0330m c0330m = (S20.C0330m) this.y.get(str3);
        if (c0330m != null) {
            return c0330m;
        }
        S20.C0330m c0330m2 = new S20.C0330m(c0324g, E(str, str2));
        this.r.add(c0330m2);
        this.y.put(str3, c0330m2);
        return c0330m2;
    }

    public S20.C0330m B(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return A(x(str), str2, str3);
    }

    public S20.C0330m C(S20.C0324g c0324g, java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = c0324g.toString() + ":" + str + ":" + str2;
        S20.C0330m c0330m = (S20.C0330m) this.w.get(str3);
        if (c0330m != null) {
            return c0330m;
        }
        S20.C0330m c0330m2 = new S20.C0330m(c0324g, E(str, str2));
        this.q.add(c0330m2);
        this.w.put(str3, c0330m2);
        return c0330m2;
    }

    public S20.C0330m D(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return C(x(str), str2, str3);
    }

    public S20.C0331n E(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = str + ":" + str2;
        S20.C0331n c0331n = (S20.C0331n) this.t.get(str3);
        if (c0331n != null) {
            return c0331n;
        }
        S20.C0331n c0331n2 = new S20.C0331n(G(str), F(str2));
        this.t.put(str3, c0331n2);
        this.o.add(c0331n2);
        return c0331n2;
    }

    public S20.C0332o F(java.lang.String str) {
        S20.q qVarG;
        S20.C0324g c0324g;
        if (str == null) {
            return null;
        }
        S20.C0332o c0332o = (S20.C0332o) this.v.get(str);
        if (c0332o != null) {
            return c0332o;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (str.length() <= 1 || str.indexOf(76) == -1) {
            qVarG = G(str);
        } else {
            java.util.ArrayList<java.lang.String> arrayList2 = new java.util.ArrayList();
            char[] charArray = str.toCharArray();
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
            int i = 0;
            while (i < charArray.length) {
                stringBuffer.append(charArray[i]);
                if (charArray[i] == 'L') {
                    java.lang.StringBuffer stringBuffer2 = new java.lang.StringBuffer();
                    int i2 = i + 1;
                    while (true) {
                        if (i2 < charArray.length) {
                            char c = charArray[i2];
                            if (!java.lang.Character.isLetter(c) && !java.lang.Character.isDigit(c) && c != '/' && c != '$' && c != '_') {
                                arrayList2.add(stringBuffer2.toString());
                                i = i2 - 1;
                                break;
                            }
                            stringBuffer2.append(c);
                            i2++;
                        }
                    }
                }
                i++;
            }
            I(str);
            for (java.lang.String str2 : arrayList2) {
                if (str2 != null) {
                    java.lang.String strReplace = str2.replace('.', '/');
                    c0324g = (S20.C0324g) this.u.get(strReplace);
                    if (c0324g == null) {
                        S20.C0324g c0324g2 = new S20.C0324g(G(strReplace));
                        this.m.add(c0324g2);
                        this.u.put(strReplace, c0324g2);
                        c0324g = c0324g2;
                    }
                } else {
                    c0324g = null;
                }
                arrayList.add(c0324g);
            }
            qVarG = G(stringBuffer.toString());
        }
        S20.C0332o c0332o2 = new S20.C0332o(str, qVarG, arrayList);
        this.n.add(c0332o2);
        this.v.put(str, c0332o2);
        return c0332o2;
    }

    public S20.q G(java.lang.String str) {
        if (str == null) {
            return null;
        }
        S20.q qVar = (S20.q) this.s.get(str);
        if (qVar != null) {
            return qVar;
        }
        S20.q qVar2 = new S20.q(str);
        this.g.add(qVar2);
        this.s.put(str, qVar2);
        return qVar2;
    }

    public S20.AbstractC0325h H(java.lang.Object obj) {
        S20.AbstractC0325h abstractC0325hX = (S20.AbstractC0325h) this.z.get(obj);
        if (abstractC0325hX == null) {
            if (obj instanceof java.lang.Integer) {
                abstractC0325hX = new S20.C0328k(((java.lang.Integer) obj).intValue());
                this.h.add(abstractC0325hX);
            } else if (obj instanceof java.lang.Long) {
                abstractC0325hX = new S20.C0329l(((java.lang.Long) obj).longValue());
                this.j.add(abstractC0325hX);
            } else if (obj instanceof java.lang.Float) {
                abstractC0325hX = new S20.C0327j(((java.lang.Float) obj).floatValue());
                this.i.add(abstractC0325hX);
            } else if (obj instanceof java.lang.Double) {
                abstractC0325hX = new S20.C0326i(((java.lang.Double) obj).doubleValue());
                this.k.add(abstractC0325hX);
            } else if (obj instanceof java.lang.String) {
                abstractC0325hX = new S20.p(G((java.lang.String) obj));
                this.l.add(abstractC0325hX);
            } else if (obj instanceof org.objectweb.asm.Type) {
                java.lang.String className = ((org.objectweb.asm.Type) obj).getClassName();
                if (className.endsWith("[]")) {
                    java.lang.String str = "[L" + className.substring(0, className.length() - 2);
                    while (str.endsWith("[]")) {
                        str = "[" + str.substring(0, str.length() - 2);
                    }
                    className = str + ";";
                }
                abstractC0325hX = x(className);
            }
            this.z.put(obj, abstractC0325hX);
        }
        return abstractC0325hX;
    }

    public final void I(java.lang.String str) {
        S20.q qVar = (S20.q) this.s.get(str);
        if (qVar == null || this.u.get(str) != null) {
            return;
        }
        this.s.remove(str);
        this.g.remove(qVar);
    }

    public final void J() {
        for (S20.C0332o c0332o : this.n) {
            java.lang.String strF = c0332o.f();
            if (!strF.equals(c0332o.e().c())) {
                I(strF);
            }
        }
    }

    public final void K(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.m.size() + " Class entries...");
        int size = this.m.size();
        int[] iArr = new int[size];
        java.util.Iterator it = this.m.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((S20.C0324g) it.next()).c();
            i++;
        }
        byte[] bArrE = e("cpClass", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cpClass[" + size + "]");
    }

    public final void L(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.o.size() + " Descriptor entries...");
        int size = this.o.size();
        int[] iArr = new int[size];
        int size2 = this.o.size();
        int[] iArr2 = new int[size2];
        int i = 0;
        for (S20.C0331n c0331n : this.o) {
            iArr[i] = c0331n.c();
            iArr2[i] = c0331n.d();
            i++;
        }
        byte[] bArrE = e("cp_Descr_Name", iArr, S20.u.f);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cp_Descr_Name[" + size + "]");
        byte[] bArrE2 = e("cp_Descr_Type", iArr2, S20.u.i);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from cp_Descr_Type[" + size2 + "]");
    }

    public final void M(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.k.size() + " Double entries...");
        int size = this.k.size();
        int[] iArr = new int[size];
        int size2 = this.k.size();
        int[] iArr2 = new int[size2];
        java.util.Iterator it = this.k.iterator();
        int i = 0;
        while (it.hasNext()) {
            long jDoubleToLongBits = java.lang.Double.doubleToLongBits(((S20.C0326i) it.next()).c());
            iArr[i] = (int) (jDoubleToLongBits >> 32);
            iArr2[i] = (int) jDoubleToLongBits;
            i++;
        }
        byte[] bArrE = e("cp_Double_hi", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cp_Double_hi[" + size + "]");
        byte[] bArrE2 = e("cp_Double_lo", iArr2, S20.u.f);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from cp_Double_lo[" + size2 + "]");
    }

    public final void N(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.i.size() + " Float entries...");
        int size = this.i.size();
        int[] iArr = new int[size];
        java.util.Iterator it = this.i.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = java.lang.Float.floatToIntBits(((S20.C0327j) it.next()).c());
            i++;
        }
        byte[] bArrE = e("cp_Float", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cp_Float[" + size + "]");
    }

    public final void O(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.h.size() + " Integer entries...");
        int size = this.h.size();
        int[] iArr = new int[size];
        java.util.Iterator it = this.h.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((S20.C0328k) it.next()).c();
            i++;
        }
        byte[] bArrE = e("cp_Int", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cp_Int[" + size + "]");
    }

    public final void P(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.j.size() + " Long entries...");
        int size = this.j.size();
        int[] iArr = new int[size];
        int size2 = this.j.size();
        int[] iArr2 = new int[size2];
        java.util.Iterator it = this.j.iterator();
        int i = 0;
        while (it.hasNext()) {
            long jC = ((S20.C0329l) it.next()).c();
            iArr[i] = (int) (jC >> 32);
            iArr2[i] = (int) jC;
            i++;
        }
        byte[] bArrE = e("cp_Long_hi", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cp_Long_hi[" + size + "]");
        byte[] bArrE2 = e("cp_Long_lo", iArr2, S20.u.f);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from cp_Long_lo[" + size2 + "]");
    }

    public final void Q(java.util.Set set, java.io.OutputStream outputStream, java.lang.String str) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + set.size() + " Method and Field entries...");
        int size = set.size();
        int[] iArr = new int[size];
        int size2 = set.size();
        int[] iArr2 = new int[size2];
        java.util.Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            S20.C0330m c0330m = (S20.C0330m) it.next();
            iArr[i] = c0330m.c();
            iArr2[i] = c0330m.f();
            i++;
        }
        byte[] bArrE = e(str + "_class", iArr, S20.u.f);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from " + str + "_class[" + size + "]");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append("_desc");
        byte[] bArrE2 = e(sb.toString(), iArr2, S20.u.i);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from " + str + "_desc[" + size2 + "]");
    }

    public final void R(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.n.size() + " Signature entries...");
        int size = this.n.size();
        int[] iArr = new int[size];
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        for (S20.C0332o c0332o : this.n) {
            arrayList.addAll(c0332o.c());
            iArr[i] = c0332o.d();
            i++;
        }
        int size2 = arrayList.size();
        int[] iArr2 = new int[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            iArr2[i2] = ((S20.C0324g) arrayList.get(i2)).a();
        }
        byte[] bArrE = e("cpSignatureForm", iArr, S20.u.f);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cpSignatureForm[" + size + "]");
        byte[] bArrE2 = e("cpSignatureClasses", iArr2, S20.u.i);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from cpSignatureClasses[" + size2 + "]");
    }

    public final void S(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.l.size() + " String entries...");
        int size = this.l.size();
        int[] iArr = new int[size];
        java.util.Iterator it = this.l.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((S20.p) it.next()).c();
            i++;
        }
        byte[] bArrE = e("cpString", iArr, S20.u.i);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cpString[" + size + "]");
    }

    public final void T(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing " + this.g.size() + " UTF8 entries...");
        int i = 2;
        int size = this.g.size() - 2;
        int[] iArr = new int[size];
        int size2 = this.g.size() - 1;
        int[] iArr2 = new int[size2];
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        java.lang.Object[] array = this.g.toArray();
        java.lang.String strC = ((S20.q) array[1]).c();
        int i2 = 0;
        iArr2[0] = strC.length();
        t(arrayList, strC.toCharArray());
        while (i < array.length) {
            int i3 = i - 1;
            char[] charArray = ((S20.q) array[i3]).c().toCharArray();
            java.lang.String strC2 = ((S20.q) array[i]).c();
            char[] charArray2 = strC2.toCharArray();
            int i4 = size2;
            java.lang.Object[] objArr = array;
            int i5 = i2;
            while (i2 < charArray.length) {
                char[] cArr = charArray;
                if (charArray[i2] != charArray2[i2]) {
                    break;
                }
                i5++;
                i2++;
                charArray = cArr;
            }
            iArr[i - 2] = i5;
            char[] charArray3 = strC2.substring(i5).toCharArray();
            if (charArray3.length > 1000) {
                iArr2[i3] = 0;
                arrayList2.add(java.lang.Integer.valueOf(charArray3.length));
                t(arrayList3, charArray3);
            } else {
                iArr2[i3] = charArray3.length;
                t(arrayList, charArray3);
            }
            i++;
            array = objArr;
            size2 = i4;
            i2 = 0;
        }
        int i6 = size2;
        int size3 = arrayList.size();
        int[] iArr3 = new int[size3];
        int size4 = arrayList2.size();
        int[] iArr4 = new int[size4];
        int size5 = arrayList2.size();
        int[][] iArr5 = new int[size5][];
        for (int i7 = 0; i7 < size3; i7++) {
            iArr3[i7] = ((java.lang.Character) arrayList.get(i7)).charValue();
        }
        int i8 = 0;
        while (i8 < size4) {
            int iIntValue = ((java.lang.Integer) arrayList2.get(i8)).intValue();
            iArr4[i8] = iIntValue;
            iArr5[i8] = new int[iIntValue];
            int i9 = 0;
            while (i9 < iIntValue) {
                iArr5[i8][i9] = ((java.lang.Character) arrayList3.remove(0)).charValue();
                i9++;
                arrayList2 = arrayList2;
            }
            i8++;
            arrayList2 = arrayList2;
        }
        S20.C0320c c0320c = S20.u.f;
        byte[] bArrE = e("cpUtf8Prefix", iArr, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from cpUtf8Prefix[" + size + "]");
        byte[] bArrE2 = e("cpUtf8Suffix", iArr2, S20.u.j);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from cpUtf8Suffix[" + i6 + "]");
        byte[] bArrE3 = e("cpUtf8Chars", iArr3, S20.u.e);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from cpUtf8Chars[" + size3 + "]");
        byte[] bArrE4 = e("cpUtf8BigSuffix", iArr4, c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from cpUtf8BigSuffix[" + size4 + "]");
        for (int i10 = 0; i10 < size5; i10++) {
            byte[] bArrE5 = e("cpUtf8BigChars " + i10, iArr5[i10], S20.u.f);
            outputStream.write(bArrE5);
            S20.K.h("Wrote " + bArrE5.length + " bytes from cpUtf8BigChars" + i10 + "[" + iArr5[i10].length + "]");
        }
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing constant pool bands...");
        T(outputStream);
        O(outputStream);
        N(outputStream);
        P(outputStream);
        M(outputStream);
        S(outputStream);
        K(outputStream);
        R(outputStream);
        L(outputStream);
        Q(this.p, outputStream, "cp_Field");
        Q(this.q, outputStream, "cp_Method");
        Q(this.r, outputStream, "cp_Imethod");
    }

    public void r(java.lang.String str) {
        x(str);
    }

    public void s(java.lang.String str) {
        G(str);
    }

    public final void t(java.util.List list, char[] cArr) {
        for (char c : cArr) {
            list.add(java.lang.Character.valueOf(c));
        }
    }

    public final void u() {
        java.util.Set[] setArr = {this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r};
        for (int i = 0; i < 12; i++) {
            java.util.Iterator it = setArr[i].iterator();
            int i2 = 0;
            while (it.hasNext()) {
                ((S20.w) it.next()).b(i2);
                i2++;
            }
        }
        java.util.HashMap map = new java.util.HashMap();
        for (S20.C0330m c0330m : this.p) {
            S20.C0324g c0324gD = c0330m.d();
            java.lang.Integer num = (java.lang.Integer) map.get(c0324gD);
            if (num == null) {
                map.put(c0324gD, 1);
                c0330m.o(0);
            } else {
                int iIntValue = num.intValue();
                c0330m.o(iIntValue);
                map.put(c0324gD, java.lang.Integer.valueOf(iIntValue + 1));
            }
        }
        map.clear();
        java.util.HashMap map2 = new java.util.HashMap();
        for (S20.C0330m c0330m2 : this.q) {
            S20.C0324g c0324gD2 = c0330m2.d();
            java.lang.Integer num2 = (java.lang.Integer) map.get(c0324gD2);
            if (num2 == null) {
                map.put(c0324gD2, 1);
                c0330m2.o(0);
            } else {
                int iIntValue2 = num2.intValue();
                c0330m2.o(iIntValue2);
                map.put(c0324gD2, java.lang.Integer.valueOf(iIntValue2 + 1));
            }
            if (c0330m2.e().getName().equals(T20.r.q)) {
                java.lang.Integer num3 = (java.lang.Integer) map2.get(c0324gD2);
                if (num3 == null) {
                    map2.put(c0324gD2, 1);
                    c0330m2.p(0);
                } else {
                    int iIntValue3 = num3.intValue();
                    c0330m2.p(iIntValue3);
                    map2.put(c0324gD2, java.lang.Integer.valueOf(iIntValue3 + 1));
                }
            }
        }
    }

    public boolean v(java.lang.String str) {
        return ((S20.C0324g) this.u.get(str)) != null;
    }

    public void w() {
        s("");
        J();
        u();
        this.a.R(this.g.size());
        this.a.M(this.h.size());
        this.a.K(this.i.size());
        this.a.N(this.j.size());
        this.a.I(this.k.size());
        this.a.Q(this.l.size());
        this.a.G(this.m.size());
        this.a.P(this.n.size());
        this.a.H(this.o.size());
        this.a.J(this.p.size());
        this.a.O(this.q.size());
        this.a.L(this.r.size());
    }

    public S20.C0324g x(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.lang.String strReplace = str.replace('.', '/');
        S20.C0324g c0324g = (S20.C0324g) this.u.get(strReplace);
        if (c0324g == null) {
            S20.C0324g c0324g2 = new S20.C0324g(G(strReplace));
            this.m.add(c0324g2);
            this.u.put(strReplace, c0324g2);
            c0324g = c0324g2;
        }
        if (c0324g.d()) {
            this.A.i().L(c0324g);
        }
        return c0324g;
    }

    public S20.C0330m y(S20.C0324g c0324g, java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = c0324g.toString() + ":" + str + ":" + str2;
        S20.C0330m c0330m = (S20.C0330m) this.x.get(str3);
        if (c0330m != null) {
            return c0330m;
        }
        S20.C0330m c0330m2 = new S20.C0330m(c0324g, E(str, str2));
        this.p.add(c0330m2);
        this.x.put(str3, c0330m2);
        return c0330m2;
    }

    public S20.C0330m z(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        return y(x(str), str2, str3);
    }
}

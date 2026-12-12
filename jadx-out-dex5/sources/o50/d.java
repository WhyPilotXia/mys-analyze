package O50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends O50.a {
    public static final O50.h g = new O50.h(false);
    public static final O50.h h = new O50.h(true);
    public static volatile /* synthetic */ int[] i;
    public final java.util.List<N50.b> d;
    public final char e;
    public final boolean f;

    public d(java.lang.String str, java.lang.Character ch, boolean z) throws H50.r {
        super(str, z);
        char cG = O50.e.g(ch);
        this.e = cG;
        this.f = str.indexOf(cG) == 0;
        if (h(str)) {
            this.d = null;
        } else {
            this.d = e(O50.e.o(str, cG), ch, z);
        }
    }

    public static /* synthetic */ int[] d() {
        int[] iArr = i;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[O50.e.a.valuesCustom().length];
        try {
            iArr2[O50.e.a.COMPLEX.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[O50.e.a.LEADING_ASTERISK_ONLY.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[O50.e.a.NONE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[O50.e.a.TRAILING_ASTERISK_ONLY.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        i = iArr2;
        return iArr2;
    }

    public static java.util.List<N50.b> e(java.util.List<java.lang.String> list, java.lang.Character ch, boolean z) throws H50.r {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        int i2 = 0;
        while (i2 < list.size()) {
            N50.b bVarF = f(list.get(i2), ch, z, i2 == list.size() - 1);
            if (i2 > 0) {
                N50.b bVar = (N50.b) arrayList.get(arrayList.size() - 1);
                if (i(bVarF) && i(bVar)) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
            arrayList.add(bVarF);
            i2++;
        }
        return arrayList;
    }

    public static N50.b f(java.lang.String str, java.lang.Character ch, boolean z, boolean z2) throws H50.r {
        if (O50.h.d.equals(str) || O50.h.e.equals(str)) {
            return (z && z2) ? h : g;
        }
        int i2 = d()[O50.e.b(str).ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? new O50.c(str, ch, z, true) : new O50.g(str, ch, z) : new O50.f(str, ch, z) : new O50.b(str, ch, z);
    }

    public static N50.b g(java.lang.String str, java.lang.Character ch, boolean z) throws H50.r {
        java.lang.String strM = m(str);
        int iIndexOf = strM.indexOf(O50.e.g(ch), 1);
        return (iIndexOf <= 0 || iIndexOf >= strM.length() - 1) ? f(strM, ch, z, true) : new O50.d(strM, ch, z);
    }

    public static boolean i(N50.b bVar) {
        return bVar == g || bVar == h;
    }

    public static java.lang.String m(java.lang.String str) {
        while (str.length() > 0 && str.charAt(str.length() - 1) == ' ') {
            if (str.length() > 1 && str.charAt(str.length() - 2) == '\\') {
                return java.lang.String.valueOf(str.substring(0, str.length() - 2)) + org.eclipse.jgit.transport.M.c;
            }
            str = str.substring(0, str.length() - 1);
        }
        return str;
    }

    @Override // N50.b
    public boolean a(java.lang.String str, int i2, int i3) {
        throw new java.lang.UnsupportedOperationException("Path matcher works only on entire paths");
    }

    @Override // N50.b
    public boolean b(java.lang.String str, boolean z, boolean z2) {
        return this.d == null ? l(str, z, z2) : j(str, 0, str.length(), z, z2);
    }

    public final boolean h(java.lang.String str) {
        return !O50.e.j(str) && str.indexOf(92) < 0 && O50.e.d(str, this.e, true) > 0;
    }

    public final boolean j(java.lang.String str, int i2, int i3, boolean z, boolean z2) {
        int i4 = i2;
        boolean zK = false;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (true) {
            int iIndexOf = str.indexOf(this.e, i4);
            if (iIndexOf == -1) {
                boolean zK2 = i4 < i3 ? k(i5, str, i4, i3, z, z2) : zK && !i(this.d.get(i5));
                if (zK2) {
                    if (i5 < this.d.size() - 1 && i(this.d.get(i5))) {
                        i5++;
                        zK2 = k(i5, str, i4, i3, z, z2);
                    } else if (this.b && !z) {
                        return false;
                    }
                }
                return zK2 && i5 + 1 == this.d.size();
            }
            int i8 = i6 < 0 ? iIndexOf : i6;
            if (iIndexOf - i4 > 0) {
                zK = k(i5, str, i4, iIndexOf, z, z2);
                if (zK) {
                    boolean zI = i(this.d.get(i5));
                    if (zI) {
                        iIndexOf = i4 - 1;
                        i8 = -1;
                        i7 = i5;
                    }
                    i5++;
                    if (i5 != this.d.size()) {
                        i6 = i8;
                        i8 = iIndexOf;
                        i4 = i8 + 1;
                    } else {
                        if (!z2) {
                            return true;
                        }
                        if (iIndexOf == i3 - 1) {
                            return !this.b || z;
                        }
                        if (zI) {
                            return true;
                        }
                        if (i7 < 0) {
                            return false;
                        }
                    }
                } else if (i7 == -1) {
                    return false;
                }
                i5 = i7 + 1;
                i6 = -1;
                i4 = i8 + 1;
            } else {
                i4 = iIndexOf + 1;
                i6 = i8;
            }
        }
    }

    public final boolean k(int i2, java.lang.String str, int i3, int i4, boolean z, boolean z2) {
        N50.b bVar = this.d.get(i2);
        boolean zA = bVar.a(str, i3, i4);
        return (zA && z2 && i2 >= this.d.size() - 1 && (bVar instanceof O50.a)) ? z || !((O50.a) bVar).b : zA;
    }

    public final boolean l(java.lang.String str, boolean z, boolean z2) {
        boolean z3 = str.indexOf(this.e) == 0;
        if (this.f && !z3) {
            str = java.lang.String.valueOf(this.e) + str;
        }
        if (!this.f && z3) {
            str = str.substring(1);
        }
        if (str.equals(this.c)) {
            return !this.b || z;
        }
        java.lang.String str2 = java.lang.String.valueOf(this.c) + this.e;
        return z2 ? str.equals(str2) && (!this.b || z) : str.startsWith(str2);
    }
}

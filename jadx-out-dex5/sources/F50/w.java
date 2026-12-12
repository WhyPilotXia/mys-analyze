package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w {
    public static final int h = 28;
    public static final int i = 268435455;
    public static final int j = 56;
    public F50.a.b a;
    public java.util.List<F50.e> b;
    public java.util.List<F50.e> c;
    public long[] d;
    public int e = 60;
    public boolean f;
    public java.util.List<F50.e> g;

    public w(F50.a.b bVar, java.util.List<F50.e> list, java.util.List<F50.e> list2) {
        this.a = bVar;
        this.b = list;
        this.c = list2;
    }

    public static java.util.List<F50.e> b(java.util.List<F50.e> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (F50.e eVar : list) {
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    public static java.util.List<F50.e> c(java.util.List<F50.e> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (F50.e eVar : list) {
            if (eVar.f == F50.e.a.DELETE) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    public static int e(int i2) {
        return 268435455 - i2;
    }

    public static int f(long j2) {
        return e(((int) j2) & 268435455);
    }

    public static long g(int i2, int i3, int i4) {
        return (h(i3) << 28) | (i2 << 56) | h(i4);
    }

    public static long h(int i2) {
        return 268435455 - i2;
    }

    public static boolean m(e60.AbstractC0773A abstractC0773A) {
        return (abstractC0773A.f() & 61440) == 32768;
    }

    public static int o(java.lang.String str, java.lang.String str2) {
        int i2;
        int i3;
        int iLastIndexOf = str.lastIndexOf(47);
        int i4 = iLastIndexOf + 1;
        int iLastIndexOf2 = str2.lastIndexOf(47);
        int i5 = iLastIndexOf2 + 1;
        int iMin = java.lang.Math.min(i4, i5);
        int iMax = java.lang.Math.max(i4, i5);
        int i6 = 0;
        if (iMax == 0) {
            i2 = 100;
            i3 = 100;
        } else {
            int i7 = 0;
            while (i7 < iMin && str.charAt(i7) == str2.charAt(i7)) {
                i7++;
            }
            int i8 = (i7 * 100) / iMax;
            if (i8 == 100) {
                i2 = 100;
            } else {
                int i9 = 0;
                while (i9 < iMin && str.charAt(iLastIndexOf - i9) == str2.charAt(iLastIndexOf2 - i9)) {
                    i9++;
                }
                i2 = (i9 * 100) / iMax;
            }
            i3 = i8;
        }
        int iMin2 = java.lang.Math.min(str.length() - i4, str2.length() - i5);
        int iMax2 = java.lang.Math.max(str.length() - i4, str2.length() - i5);
        while (i6 < iMin2 && str.charAt((str.length() - 1) - i6) == str2.charAt((str2.length() - 1) - i6)) {
            i6++;
        }
        return (((i3 + i2) * 25) + (((i6 * 100) / iMax2) * 50)) / 100;
    }

    public static int p(long j2) {
        return (int) (j2 >>> 56);
    }

    public static int s(long j2) {
        return e(((int) (j2 >>> 28)) & 268435455);
    }

    public final int a(e60.Y y) throws java.io.IOException {
        this.d = new long[this.b.size() * this.c.size()];
        long[] jArr = new long[this.b.size()];
        long[] jArr2 = new long[this.c.size()];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        java.util.BitSet bitSet = null;
        while (i3 < this.b.size()) {
            F50.e eVar = this.b.get(i3);
            if (m(eVar.d)) {
                F50.v vVarL = null;
                for (int i5 = i2; i5 < this.c.size(); i5++) {
                    if (y.isCancelled()) {
                        throw new H50.C0242c(P50.a.d().ba);
                    }
                    F50.e eVar2 = this.c.get(i5);
                    if (!m(eVar2.e)) {
                        y.update(1);
                    } else if (!F50.s.z(eVar.d, eVar2.e)) {
                        y.update(1);
                    } else if (bitSet == null || !bitSet.get(i5)) {
                        long jR = jArr[i3];
                        if (jR == 0) {
                            jR = r(F50.e.b.OLD, eVar) + 1;
                            jArr[i3] = jR;
                        }
                        long j2 = jR;
                        long jR2 = jArr2[i5];
                        if (jR2 == 0) {
                            jR2 = r(F50.e.b.NEW, eVar2) + 1;
                            jArr2[i5] = jR2;
                        }
                        long j3 = jR2;
                        if ((java.lang.Math.min(j2, j3) * 100) / java.lang.Math.max(j2, j3) < this.e) {
                            y.update(1);
                        } else {
                            if (vVarL == null) {
                                try {
                                    vVarL = l(F50.e.b.OLD, eVar);
                                } catch (F50.v.a unused) {
                                    this.f = true;
                                }
                            }
                            try {
                                int iS = ((vVarL.s(l(F50.e.b.NEW, eVar2), 10000) * 99) + (o(eVar.a, eVar2.b) * 100)) / 10000;
                                if (iS < this.e) {
                                    y.update(1);
                                } else {
                                    this.d[i4] = g(iS, i3, i5);
                                    y.update(1);
                                    i4++;
                                }
                            } catch (F50.v.a unused2) {
                                if (bitSet == null) {
                                    bitSet = new java.util.BitSet(this.c.size());
                                }
                                bitSet.set(i5);
                                this.f = true;
                                y.update(1);
                            }
                        }
                    } else {
                        y.update(1);
                    }
                }
            } else {
                y.update(this.c.size());
            }
            i3++;
            i2 = 0;
        }
        java.util.Arrays.sort(this.d, i2, i4);
        return i4;
    }

    public void d(e60.Y y) throws java.io.IOException {
        F50.e.a aVar;
        if (y == null) {
            y = e60.J.b;
        }
        y.b(P50.a.d().fa, this.b.size() * 2 * this.c.size());
        int iA = a(y);
        this.g = new java.util.ArrayList(java.lang.Math.min(iA, this.c.size()));
        while (true) {
            iA--;
            if (iA < 0) {
                this.b = c(this.b);
                this.c = b(this.c);
                y.c();
                return;
            }
            if (y.isCancelled()) {
                throw new H50.C0242c(P50.a.d().ba);
            }
            long j2 = this.d[iA];
            int iS = s(j2);
            int iF = f(j2);
            F50.e eVar = this.b.get(iS);
            F50.e eVar2 = this.c.get(iF);
            if (eVar2 == null) {
                y.update(1);
            } else {
                if (eVar.f == F50.e.a.DELETE) {
                    aVar = F50.e.a.RENAME;
                    eVar.f = aVar;
                } else {
                    aVar = F50.e.a.COPY;
                }
                this.g.add(F50.e.t(aVar, eVar, eVar2, p(j2)));
                this.c.set(iF, null);
                y.update(1);
            }
        }
    }

    public java.util.List<F50.e> i() {
        return this.c;
    }

    public java.util.List<F50.e> j() {
        return this.b;
    }

    public java.util.List<F50.e> k() {
        return this.g;
    }

    public final F50.v l(F50.e.b bVar, F50.e eVar) throws F50.v.a, java.io.IOException {
        F50.v vVar = new F50.v();
        vVar.k(this.a.b(bVar, eVar));
        vVar.v();
        return vVar;
    }

    public boolean n() {
        return this.f;
    }

    public void q(int i2) {
        this.e = i2;
    }

    public final long r(F50.e.b bVar, F50.e eVar) throws java.io.IOException {
        return this.a.c(bVar, eVar);
    }
}

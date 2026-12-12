package S20;

/* renamed from: S20.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0322e {
    public static final int[] e = {0, 0, 1000, 500, 100, 100, 100, 100, 100, 0};
    public final S20.O a;
    public final int b;
    public long[] c;
    public long[] d;

    /* renamed from: S20.e$a */
    public class a {
        public int a = 0;
        public int b = 0;
        public int[] c;
        public byte[] d;
        public S20.u e;

        public a() {
        }

        public static /* synthetic */ int i(S20.AbstractC0322e.a aVar) {
            int i = aVar.a;
            aVar.a = i + 1;
            return i;
        }
    }

    /* renamed from: S20.e$b */
    public class b {
        public final int[] a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f = 0;
        public int g = 0;
        public double h = 0.0d;
        public double i = 0.0d;
        public java.util.Map j;

        public b(int[] iArr) {
            this.b = Integer.MAX_VALUE;
            this.c = Integer.MIN_VALUE;
            this.a = iArr;
            for (int i = 0; i < iArr.length; i++) {
                int i2 = iArr[i];
                if (i2 < this.b) {
                    this.b = i2;
                }
                if (i2 > this.c) {
                    this.c = i2;
                }
                if (i != 0) {
                    int i3 = i2 - iArr[i - 1];
                    if (i3 < this.d) {
                        this.d = i3;
                    }
                    if (i3 > this.e) {
                        this.e = i3;
                    }
                    if (i3 >= 0) {
                        this.f++;
                    }
                    this.h += java.lang.Math.abs(i3) / (iArr.length - 1);
                    if (java.lang.Math.abs(i3) < 256) {
                        this.g++;
                    }
                } else {
                    int i4 = iArr[0];
                    this.d = i4;
                    this.e = i4;
                }
                this.i += java.lang.Math.abs(iArr[i]) / iArr.length;
                if (S20.AbstractC0322e.this.b > 3) {
                    if (this.j == null) {
                        this.j = new java.util.HashMap();
                    }
                    java.lang.Integer numValueOf = java.lang.Integer.valueOf(iArr[i]);
                    java.lang.Integer num = (java.lang.Integer) this.j.get(numValueOf);
                    this.j.put(numValueOf, num == null ? 1 : java.lang.Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        public boolean f() {
            return this.b < 0;
        }

        public boolean g() {
            return ((float) this.f) / ((float) this.a.length) > 0.95f;
        }

        public boolean h() {
            return ((float) this.g) / ((float) this.a.length) > 0.7f;
        }

        public int i() {
            java.util.Map map = this.j;
            return map == null ? this.a.length : map.size();
        }

        public boolean j() {
            return this.h * 3.1d < this.i;
        }
    }

    public AbstractC0322e(int i, S20.O o) {
        this.b = i;
        this.a = o;
    }

    public static /* synthetic */ int m(java.util.Map map, java.lang.Object obj, java.lang.Object obj2) {
        return ((java.lang.Integer) map.get(obj2)).compareTo((java.lang.Integer) map.get(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final S20.AbstractC0322e.a b(java.lang.String str, int[] iArr, S20.C0320c c0320c) throws S20.G {
        S20.AbstractC0322e.a aVar = new S20.AbstractC0322e.a();
        if (this.c == null) {
            this.c = new long[116];
            this.d = new long[116];
            int i = 1;
            while (true) {
                long[] jArr = this.c;
                if (i >= jArr.length) {
                    break;
                }
                jArr[i] = S20.v.a(i).r();
                this.d[i] = S20.v.a(i).s();
                i++;
            }
        }
        S20.AbstractC0322e.b bVar = new S20.AbstractC0322e.b(iArr);
        byte[] bArrG = c0320c.g(iArr);
        aVar.d = bArrG;
        if (bArrG.length <= (iArr.length + 23) - (this.b * 2)) {
            return aVar;
        }
        if (!bVar.f()) {
            long j = bVar.c;
            S20.C0320c c0320c2 = S20.u.d;
            if (j <= c0320c2.r()) {
                aVar.d = c0320c2.g(iArr);
                aVar.e = c0320c2;
                return aVar;
            }
        }
        if (this.b > 3 && !str.equals("POPULATION")) {
            int i2 = bVar.i();
            float length = i2 / iArr.length;
            if (i2 >= 100) {
                double d = length;
                if (d < 0.02d || (this.b > 6 && d < 0.04d)) {
                    j(str, iArr, c0320c, bVar, aVar);
                    if (p(aVar)) {
                        return aVar;
                    }
                }
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (bVar.g() && bVar.h()) {
            arrayList.add(S20.r.g);
        }
        if (bVar.j()) {
            if (bVar.g()) {
                arrayList.add(S20.r.f);
                arrayList.add(S20.r.h);
                arrayList.add(S20.r.i);
                arrayList.add(S20.r.j);
                arrayList.add(S20.r.a);
                arrayList.add(S20.r.c);
                arrayList.add(S20.r.d);
                arrayList.add(S20.r.e);
                arrayList.add(S20.r.b);
            } else {
                arrayList.add(S20.r.k);
                arrayList.add(S20.r.m);
                arrayList.add(S20.r.l);
                arrayList.add(S20.r.n);
                arrayList.add(S20.r.o);
                arrayList.add(S20.r.q);
                arrayList.add(S20.r.r);
            }
        } else if (bVar.f()) {
            arrayList.add(S20.r.q);
            arrayList.add(S20.r.r);
            arrayList.add(S20.r.k);
            arrayList.add(S20.r.l);
            arrayList.add(S20.r.m);
            arrayList.add(S20.r.n);
            arrayList.add(S20.r.o);
        } else {
            arrayList.add(S20.r.a);
            arrayList.add(S20.r.c);
            arrayList.add(S20.r.d);
            arrayList.add(S20.r.e);
            arrayList.add(S20.r.b);
            arrayList.add(S20.r.f);
            arrayList.add(S20.r.h);
            arrayList.add(S20.r.i);
            arrayList.add(S20.r.j);
        }
        if (str.equalsIgnoreCase("cpint")) {
            java.lang.System.out.print("");
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q(str, iArr, c0320c, bVar, aVar, bArrG, (S20.C0320c[]) it.next());
            if (p(aVar)) {
                break;
            }
        }
        return aVar;
    }

    public int[] c(java.util.List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            int iA = ((S20.w) list.get(i)).a();
            iArr[i] = iA;
            if (iA < 0) {
                throw new java.lang.RuntimeException("Index should be > 0");
            }
        }
        return iArr;
    }

    public int[] d(java.util.List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            S20.w wVar = (S20.w) list.get(i);
            iArr[i] = wVar == null ? 0 : wVar.a() + 1;
            if (wVar != null && wVar.a() < 0) {
                throw new java.lang.RuntimeException("Index should be > 0");
            }
        }
        return iArr;
    }

    public byte[] e(java.lang.String str, int[] iArr, S20.C0320c c0320c) throws S20.G {
        byte[] bArrG;
        int i = this.b;
        if (i <= 1 || iArr.length < e[i]) {
            bArrG = null;
        } else {
            S20.AbstractC0322e.a aVarB = b(str, iArr, c0320c);
            S20.u uVar = aVarB.e;
            bArrG = aVarB.d;
            if (uVar != null) {
                if (uVar instanceof S20.C0320c) {
                    int[] iArrC = S20.v.c(uVar, c0320c);
                    int i2 = iArrC[0];
                    if (iArrC.length > 1) {
                        for (int i3 = 1; i3 < iArrC.length; i3++) {
                            this.a.s(iArrC[i3]);
                        }
                    }
                    byte[] bArrG2 = c0320c.g(new int[]{c0320c.q() ? (-1) - i2 : i2 + c0320c.n()});
                    byte[] bArr = new byte[bArrG2.length + bArrG.length];
                    java.lang.System.arraycopy(bArrG2, 0, bArr, 0, bArrG2.length);
                    java.lang.System.arraycopy(bArrG, 0, bArr, bArrG2.length, bArrG.length);
                    return bArr;
                }
                if (uVar instanceof S20.L) {
                    for (int i4 : aVarB.c) {
                        this.a.s(i4);
                    }
                    return bArrG;
                }
                boolean z = uVar instanceof S20.M;
            }
        }
        if (iArr.length <= 0) {
            return new byte[0];
        }
        if (bArrG == null) {
            bArrG = c0320c.g(iArr);
        }
        int i5 = iArr[0];
        if (c0320c.l() != 1) {
            if (c0320c.q() && i5 >= -256 && i5 <= -1) {
                byte[] bArrG3 = c0320c.g(new int[]{(-1) - S20.v.d(c0320c)});
                byte[] bArr2 = new byte[bArrG3.length + bArrG.length];
                java.lang.System.arraycopy(bArrG3, 0, bArr2, 0, bArrG3.length);
                java.lang.System.arraycopy(bArrG, 0, bArr2, bArrG3.length, bArrG.length);
                return bArr2;
            }
            if (!c0320c.q() && i5 >= c0320c.n() && i5 <= c0320c.n() + 255) {
                byte[] bArrG4 = c0320c.g(new int[]{S20.v.d(c0320c) + c0320c.n()});
                byte[] bArr3 = new byte[bArrG4.length + bArrG.length];
                java.lang.System.arraycopy(bArrG4, 0, bArr3, 0, bArrG4.length);
                java.lang.System.arraycopy(bArrG, 0, bArr3, bArrG4.length, bArrG.length);
                return bArr3;
            }
        }
        return bArrG;
    }

    public byte[] f(java.lang.String str, long[] jArr, S20.C0320c c0320c, S20.C0320c c0320c2, boolean z) throws S20.G {
        if (!z) {
            int[] iArr = new int[jArr.length];
            for (int i = 0; i < jArr.length; i++) {
                iArr[i] = (int) jArr[i];
            }
            return e(str, iArr, c0320c);
        }
        int[] iArr2 = new int[jArr.length];
        int[] iArr3 = new int[jArr.length];
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long j = jArr[i2];
            iArr2[i2] = (int) (j >> 32);
            iArr3[i2] = (int) j;
        }
        byte[] bArrE = e(str, iArr2, c0320c2);
        byte[] bArrE2 = e(str, iArr3, c0320c);
        byte[] bArr = new byte[bArrE.length + bArrE2.length];
        java.lang.System.arraycopy(bArrE, 0, bArr, 0, bArrE.length);
        java.lang.System.arraycopy(bArrE2, 0, bArr, bArrE.length + 1, bArrE2.length);
        return bArr;
    }

    public byte[] g(java.lang.String str, long[][] jArr, S20.C0320c c0320c, S20.C0320c c0320c2, boolean z) throws S20.G {
        return f(str, k(jArr), c0320c, c0320c2, z);
    }

    public byte[] h(int i, S20.C0320c c0320c) throws S20.G {
        return c0320c.e(i);
    }

    public byte[] i(int[] iArr, S20.C0320c c0320c) throws S20.G {
        return c0320c.g(iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(java.lang.String str, int[] iArr, S20.C0320c c0320c, S20.AbstractC0322e.b bVar, S20.AbstractC0322e.a aVar) throws S20.G {
        S20.u uVar;
        byte[] bArrG;
        int iN;
        int i;
        aVar.a += 3;
        final java.util.Map map = bVar.j;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Integer num : map.keySet()) {
            if (((java.lang.Integer) map.get(num)).intValue() > 2 || map.size() < 256) {
                arrayList.add(num);
            }
        }
        if (map.size() > 255) {
            java.util.Collections.sort(arrayList, new java.util.Comparator() { // from class: S20.d
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return S20.AbstractC0322e.m(map, obj, obj2);
                }
            });
        }
        S20.A a2 = new S20.A();
        java.util.HashMap map2 = new java.util.HashMap();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            map2.put((java.lang.Integer) arrayList.get(i2), java.lang.Integer.valueOf(i2));
        }
        int[] iArr2 = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            java.lang.Integer num2 = (java.lang.Integer) map2.get(java.lang.Integer.valueOf(iArr[i3]));
            if (num2 == null) {
                iArr2[i3] = 0;
                a2.b(iArr[i3]);
            } else {
                iArr2[i3] = num2.intValue() + 1;
            }
        }
        arrayList.add(arrayList.get(arrayList.size() - 1));
        int[] iArrL = l(arrayList);
        int[] iArrM = a2.m();
        S20.AbstractC0322e.a aVarB = b("POPULATION", iArrL, c0320c);
        S20.AbstractC0322e.a aVarB2 = b("POPULATION", iArrM, c0320c);
        int size = arrayList.size() - 1;
        if (size >= 256) {
            S20.AbstractC0322e.a aVarB3 = b("POPULATION", iArr2, c0320c);
            uVar = aVarB3.e;
            bArrG = aVarB3.d;
            if (uVar == null) {
                uVar = c0320c;
            }
            S20.C0320c c0320c2 = (S20.C0320c) uVar;
            iN = c0320c2.n();
            int iM = c0320c2.m();
            int iO = c0320c2.o();
            int iL = c0320c2.l();
            boolean zP = c0320c2.p();
            if (iO == 0 && !zP && (iL <= 1 || new S20.C0320c(iL - 1, iM).r() < size)) {
                switch (iN) {
                    case 4:
                        i = 1;
                        break;
                    case 8:
                        i = 2;
                        break;
                    case 16:
                        i = 3;
                        break;
                    case 32:
                        i = 4;
                        break;
                    case 64:
                        i = 5;
                        break;
                    case 128:
                        i = 6;
                        break;
                    case 192:
                        i = 7;
                        break;
                    case 224:
                        i = 8;
                        break;
                    case 240:
                        i = 9;
                        break;
                    case N20.h.l /* 248 */:
                        i = 10;
                        break;
                    case N20.h.m /* 252 */:
                        i = 11;
                        break;
                }
            } else {
                i = 0;
            }
        } else {
            bArrG = S20.u.d.g(iArr2);
            iN = 0;
            uVar = null;
            i = 1;
        }
        byte[] bArr = aVarB.d;
        byte[] bArr2 = aVarB2.d;
        S20.u uVar2 = aVarB.e;
        S20.u uVar3 = aVarB2.e;
        int i4 = (uVar2 == null ? 1 : 0) + 141 + (i * 4) + (uVar3 == null ? 2 : 0);
        S20.A a3 = new S20.A(3);
        if (uVar2 != null) {
            for (int i5 : S20.v.c(uVar2, null)) {
                a3.b(i5);
            }
        }
        if (i == 0) {
            for (int i6 : S20.v.c(uVar, null)) {
                a3.b(i6);
            }
        }
        if (uVar3 != null) {
            for (int i7 : S20.v.c(uVar3, null)) {
                a3.b(i7);
            }
        }
        int[] iArrM2 = a3.m();
        byte[] bArrG2 = S20.u.j.g(iArrM2);
        byte[] bArrG3 = c0320c.g(new int[]{c0320c.q() ? (-1) - i4 : c0320c.n() + i4});
        int length = bArrG3.length + bArr.length + bArrG.length + bArr2.length;
        if (bArrG2.length + length < aVar.d.length) {
            aVar.b += aVar.d.length - (bArrG2.length + length);
            byte[] bArr3 = new byte[length];
            java.lang.System.arraycopy(bArrG3, 0, bArr3, 0, bArrG3.length);
            java.lang.System.arraycopy(bArr, 0, bArr3, bArrG3.length, bArr.length);
            java.lang.System.arraycopy(bArrG, 0, bArr3, bArrG3.length + bArr.length, bArrG.length);
            java.lang.System.arraycopy(bArr2, 0, bArr3, bArrG3.length + bArr.length + bArrG.length, bArr2.length);
            aVar.d = bArr3;
            aVar.c = iArrM2;
            if (iN != 0) {
                aVar.e = new S20.L(uVar2, iN, uVar3);
            } else {
                aVar.e = new S20.L(uVar2, uVar, uVar3);
            }
        }
    }

    public final long[] k(long[][] jArr) {
        int length = 0;
        for (long[] jArr2 : jArr) {
            length += jArr2.length;
        }
        long[] jArr3 = new long[length];
        int i = 0;
        for (long[] jArr4 : jArr) {
            int i2 = 0;
            while (true) {
                if (i2 < jArr4.length) {
                    jArr3[i] = jArr4[i2];
                    i++;
                    i2++;
                }
            }
        }
        return jArr3;
    }

    public int[] l(java.util.List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = ((java.lang.Integer) list.get(i)).intValue();
        }
        return iArr;
    }

    public long[] n(java.util.List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = ((java.lang.Long) list.get(i)).longValue();
        }
        return jArr;
    }

    public abstract void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException;

    public final boolean p(S20.AbstractC0322e.a aVar) {
        return this.b > 6 ? aVar.a >= this.b * 2 : aVar.a >= this.b;
    }

    public final void q(java.lang.String str, int[] iArr, S20.C0320c c0320c, S20.AbstractC0322e.b bVar, S20.AbstractC0322e.a aVar, byte[] bArr, S20.C0320c[] c0320cArr) throws S20.G {
        for (S20.C0320c c0320c2 : c0320cArr) {
            if (c0320c2.equals(c0320c)) {
                return;
            }
            if (c0320c2.p()) {
                if (c0320c2.r() >= bVar.e && c0320c2.s() <= bVar.d && c0320c2.r() >= bVar.c && c0320c2.s() <= bVar.b) {
                    byte[] bArrG = c0320c2.g(iArr);
                    S20.AbstractC0322e.a.i(aVar);
                    int length = (bArr.length - bArrG.length) - c0320c.g(S20.v.c(c0320c2, null)).length;
                    if (length > aVar.b) {
                        aVar.e = c0320c2;
                        aVar.d = bArrG;
                        aVar.b = length;
                    }
                }
            } else if (c0320c2.r() >= bVar.c && c0320c2.s() <= bVar.b) {
                byte[] bArrG2 = c0320c2.g(iArr);
                S20.AbstractC0322e.a.i(aVar);
                int length2 = (bArr.length - bArrG2.length) - c0320c.g(S20.v.c(c0320c2, null)).length;
                if (length2 > aVar.b) {
                    aVar.e = c0320c2;
                    aVar.d = bArrG2;
                    aVar.b = length2;
                }
            }
            if (p(aVar)) {
                return;
            }
        }
    }
}

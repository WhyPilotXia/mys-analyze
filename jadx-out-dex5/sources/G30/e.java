package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends G30.b {
    public static final java.util.Comparator<z30.e> d = java.util.Comparator.comparingInt(new java.util.function.ToIntFunction() { // from class: G30.c
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(java.lang.Object obj) {
            return ((z30.e) obj).b;
        }
    });
    public static final java.util.Comparator<G30.k> e = java.util.Comparator.comparingInt(new java.util.function.ToIntFunction() { // from class: G30.d
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(java.lang.Object obj) {
            return ((G30.k) obj).b();
        }
    });
    public final byte[] c;

    public e(byte[] bArr) {
        this.c = bArr;
    }

    @Override // G30.b
    public void g(java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, java.io.IOException {
        java.util.HashMap map = new java.util.HashMap();
        F30.H h = A30.f.E1;
        G30.j jVarI = lVar.i(h);
        if (jVarI != null && jVarI.c() != null) {
            map.put(java.lang.Integer.valueOf(h.b), jVarI);
        }
        java.util.List<z30.e> listL = l(map);
        int length = this.c.length;
        if (listL.isEmpty()) {
            throw new Z20.i("Couldn't analyze old tiff data.");
        }
        if (listL.size() == 1) {
            long j = listL.get(0).a;
            if (j == 8 && j + r2.b + 8 == length) {
                new G30.f(this.a).g(outputStream, lVar);
                return;
            }
        }
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.Iterator<java.util.Map.Entry<java.lang.Integer, G30.j>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            G30.j value = it.next().getValue();
            if (value.c().c() != -1) {
                map2.put(java.lang.Long.valueOf(value.c().c()), value);
            }
        }
        G30.m mVarF = f(lVar);
        java.util.List<G30.k> listQ = lVar.q(mVarF);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (G30.k kVar : listQ) {
            if (!map2.containsKey(java.lang.Long.valueOf(kVar.c()))) {
                arrayList.add(kVar);
            }
        }
        long jN = n(listL, arrayList);
        mVarF.c(this.a);
        o(outputStream, lVar, listL, arrayList, jN);
    }

    public final java.util.List<z30.e> l(java.util.Map<java.lang.Integer, G30.j> map) throws Z20.i, java.io.IOException {
        try {
            z30.C1925b c1925bS = new z30.r(false).s(new c30.C0543b(this.c), new z30.k(), Z20.b.i());
            java.util.ArrayList<z30.e> arrayList = new java.util.ArrayList();
            for (z30.C1926c c1926c : c1925bS.b) {
                arrayList.add(c1926c);
                for (z30.f fVar : c1926c.j()) {
                    z30.e eVarR = fVar.r();
                    if (eVarR != null) {
                        G30.j jVar = map.get(java.lang.Integer.valueOf(fVar.u()));
                        if (jVar == null || jVar.c() == null || !jVar.a(fVar.d())) {
                            arrayList.add(eVarR);
                        } else {
                            jVar.c().d(fVar.q());
                        }
                    }
                }
                z30.C1924a c1924aJ = c1926c.J();
                if (c1924aJ != null) {
                    arrayList.add(c1924aJ);
                }
                z30.h hVarT = c1926c.T();
                if (hVarT != null) {
                    java.util.Collections.addAll(arrayList, hVarT.d());
                }
            }
            arrayList.sort(z30.e.c);
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            z30.e eVar = null;
            long j = -1;
            for (z30.e eVar2 : arrayList) {
                long j2 = eVar2.a;
                long j3 = eVar2.b + j2;
                if (eVar != null) {
                    if (j2 - j > 3) {
                        long j4 = eVar.a;
                        arrayList2.add(new z30.e.b(j4, (int) (j - j4)));
                    } else {
                        j = j3;
                    }
                }
                eVar = eVar2;
                j = j3;
            }
            if (eVar != null) {
                long j5 = eVar.a;
                arrayList2.add(new z30.e.b(j5, (int) (j - j5)));
            }
            return arrayList2;
        } catch (Z20.h e2) {
            throw new Z20.i(e2.getMessage(), (java.lang.Throwable) e2);
        }
    }

    public final long n(java.util.List<z30.e> list, java.util.List<G30.k> list2) {
        long length = this.c.length;
        java.util.ArrayList<z30.e> arrayList = new java.util.ArrayList(list);
        arrayList.sort(z30.e.c);
        java.util.Collections.reverse(arrayList);
        while (!arrayList.isEmpty()) {
            z30.e eVar = (z30.e) arrayList.get(0);
            long j = eVar.a;
            int i = eVar.b;
            if (j + i != length) {
                break;
            }
            length -= i;
            arrayList.remove(0);
        }
        arrayList.sort(d);
        java.util.Collections.reverse(arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(list2);
        arrayList2.sort(e);
        java.util.Collections.reverse(arrayList2);
        while (!arrayList2.isEmpty()) {
            G30.k kVar = (G30.k) arrayList2.remove(0);
            int iB = kVar.b();
            z30.e eVar2 = null;
            for (z30.e eVar3 : arrayList) {
                if (eVar3.b < iB) {
                    break;
                }
                eVar2 = eVar3;
            }
            if (eVar2 == null) {
                if ((length & 1) != 0) {
                    length++;
                }
                kVar.d(length);
                length += iB;
            } else {
                long j2 = eVar2.a;
                if ((j2 & 1) != 0) {
                    j2++;
                }
                kVar.d(j2);
                arrayList.remove(eVar2);
                int i2 = eVar2.b;
                if (i2 > iB) {
                    arrayList.add(new z30.e.b(eVar2.a + iB, i2 - iB));
                    arrayList.sort(d);
                    java.util.Collections.reverse(arrayList);
                }
            }
        }
        return length;
    }

    public final void o(java.io.OutputStream outputStream, G30.l lVar, java.util.List<z30.e> list, java.util.List<G30.k> list2, long j) throws Z20.i, java.io.IOException {
        G30.i iVarR = lVar.r();
        int i = (int) j;
        byte[] bArr = new byte[i];
        byte[] bArr2 = this.c;
        java.lang.System.arraycopy(bArr2, 0, bArr, 0, java.lang.Math.min(bArr2.length, i));
        j(new b30.e(new G30.e.a(bArr, 0), this.a), iVarR.c());
        java.util.Iterator<z30.e> it = list.iterator();
        while (it.hasNext()) {
            long j2 = it.next().a;
            java.util.Arrays.fill(bArr, (int) j2, (int) java.lang.Math.min(j2 + r9.b, i), (byte) 0);
        }
        for (G30.k kVar : list2) {
            b30.e eVar = new b30.e(new G30.e.a(bArr, (int) kVar.c()), this.a);
            try {
                kVar.e(eVar);
                eVar.close();
            } catch (java.lang.Throwable th) {
                try {
                    eVar.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        outputStream.write(bArr);
    }

    public static class a extends java.io.OutputStream {
        public final byte[] a;
        public int b;

        public a(byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            int i2 = this.b;
            byte[] bArr = this.a;
            if (i2 >= bArr.length) {
                throw new java.io.IOException("Buffer overflow.");
            }
            this.b = i2 + 1;
            bArr[i2] = (byte) i;
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            int i3 = this.b;
            int i4 = i3 + i2;
            byte[] bArr2 = this.a;
            if (i4 <= bArr2.length) {
                java.lang.System.arraycopy(bArr, i, bArr2, i3, i2);
                this.b += i2;
                return;
            }
            throw new java.io.IOException("Buffer overflow.");
        }
    }

    public e(java.nio.ByteOrder byteOrder, byte[] bArr) {
        super(byteOrder);
        this.c = bArr;
    }
}

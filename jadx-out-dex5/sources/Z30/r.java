package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends b30.C0521c {
    public final boolean c;

    public static class a implements z30.r.c {
        public z30.g a;
        public final java.util.List<z30.C1926c> b;
        public final java.util.List<z30.f> c;
        public final boolean d;

        public a() {
            this(new z30.k());
        }

        @Override // z30.r.c
        public boolean a() {
            return this.d;
        }

        @Override // z30.r.c
        public boolean b(z30.C1926c c1926c) {
            this.b.add(c1926c);
            return true;
        }

        @Override // z30.r.c
        public boolean c(z30.f fVar) {
            this.c.add(fVar);
            return true;
        }

        @Override // z30.r.c
        public boolean d() {
            return true;
        }

        @Override // z30.r.c
        public boolean e(z30.g gVar) {
            this.a = gVar;
            return true;
        }

        public z30.C1925b f() {
            return new z30.C1925b(this.a, this.b, this.c);
        }

        public a(z30.k kVar) {
            this.b = new java.util.ArrayList();
            this.c = new java.util.ArrayList();
            this.d = kVar.v();
        }
    }

    public static class b extends z30.r.a {
        public final boolean e;

        public b(boolean z) {
            this.e = z;
        }

        @Override // z30.r.a, z30.r.c
        public boolean a() {
            return this.e;
        }

        @Override // z30.r.a, z30.r.c
        public boolean b(z30.C1926c c1926c) {
            super.b(c1926c);
            return false;
        }
    }

    public interface c {
        boolean a();

        boolean b(z30.C1926c c1926c);

        boolean c(z30.f fVar);

        boolean d();

        boolean e(z30.g gVar);
    }

    public r(boolean z) {
        this.c = z;
    }

    public final z30.g A(java.io.InputStream inputStream) throws Z20.h, java.io.IOException {
        byte bR = b30.C0522d.r("BYTE_ORDER_1", inputStream, "Not a Valid TIFF File");
        byte bR2 = b30.C0522d.r("BYTE_ORDER_2", inputStream, "Not a Valid TIFF File");
        if (bR != bR2) {
            throw new Z20.h("Byte Order bytes don't match (" + ((int) bR) + org.slf4j.helpers.c.f + ((int) bR2) + ").");
        }
        java.nio.ByteOrder byteOrderP = p(bR);
        n(byteOrderP);
        int iM = b30.C0522d.m("tiffVersion", inputStream, "Not a Valid TIFF File", j());
        if (iM == 42) {
            long jO = b30.C0522d.o("offsetToFirstIFD", inputStream, "Not a Valid TIFF File", j()) & 4294967295L;
            b30.C0522d.y(inputStream, jO - 8, "Not a Valid TIFF File: couldn't find IFDs");
            return new z30.g(byteOrderP, iM, jO);
        }
        throw new Z20.h("Unknown Tiff Version: " + iM);
    }

    public final z30.C1924a o(c30.AbstractC0542a abstractC0542a, z30.C1926c c1926c) throws Z20.h, java.io.IOException {
        z30.C1926c.a aVarK = c1926c.K();
        long j = aVarK.a;
        int iH = aVarK.b;
        if (iH + j > abstractC0542a.h()) {
            iH = (int) (abstractC0542a.h() - j);
        }
        byte[] bArrC = abstractC0542a.c(j, iH);
        if (!this.c || (iH >= 2 && (((bArrC[bArrC.length - 2] & v60.C1740a.b) << 8) | (bArrC[bArrC.length - 1] & v60.C1740a.b)) == 65497)) {
            return new z30.C1924a(j, iH, bArrC);
        }
        throw new Z20.h("JPEG EOI marker could not be found at expected location");
    }

    public final java.nio.ByteOrder p(int i) throws Z20.h {
        if (i == 73) {
            return java.nio.ByteOrder.LITTLE_ENDIAN;
        }
        if (i == 77) {
            return java.nio.ByteOrder.BIG_ENDIAN;
        }
        throw new Z20.h("Invalid TIFF byte order " + (i & 255));
    }

    public final z30.h q(c30.AbstractC0542a abstractC0542a, z30.C1926c c1926c) throws Z20.h, java.io.IOException {
        int iO;
        java.util.List<z30.C1926c.a> listU = c1926c.U();
        z30.h.b[] bVarArr = new z30.h.b[listU.size()];
        int i = 0;
        if (abstractC0542a instanceof c30.C0544c) {
            c30.C0544c c0544c = (c30.C0544c) abstractC0542a;
            while (i < listU.size()) {
                z30.C1926c.a aVar = listU.get(i);
                bVarArr[i] = new z30.h.a(aVar.a, aVar.b, c0544c);
                i++;
            }
        } else {
            while (i < listU.size()) {
                z30.C1926c.a aVar2 = listU.get(i);
                bVarArr[i] = new z30.h.b(aVar2.a, aVar2.b, abstractC0542a.c(aVar2.a, aVar2.b));
                i++;
            }
        }
        if (c1926c.Z()) {
            z30.f fVarG = c1926c.g(A30.v.I0);
            if (fVarG != null) {
                iO = fVarG.o();
            } else {
                z30.f fVarG2 = c1926c.g(A30.v.o);
                iO = fVarG2 != null ? fVarG2.o() : Integer.MAX_VALUE;
            }
            return new z30.h.c(bVarArr, iO);
        }
        z30.f fVarG3 = c1926c.g(A30.v.x1);
        if (fVarG3 == null) {
            throw new Z20.h("Can't find tile width field.");
        }
        int iO2 = fVarG3.o();
        z30.f fVarG4 = c1926c.g(A30.v.y1);
        if (fVarG4 != null) {
            return new z30.h.d(bVarArr, iO2, fVarG4.o());
        }
        throw new Z20.h("Can't find tile length field.");
    }

    public void r(c30.AbstractC0542a abstractC0542a, Z20.b bVar, z30.r.c cVar) throws Z20.h, java.io.IOException {
        v(abstractC0542a, bVar, cVar);
    }

    public z30.C1925b s(c30.AbstractC0542a abstractC0542a, z30.k kVar, Z20.b bVar) throws Z20.h, java.io.IOException {
        z30.r.a aVar = new z30.r.a(kVar);
        r(abstractC0542a, bVar, aVar);
        return aVar.f();
    }

    public z30.C1925b u(c30.AbstractC0542a abstractC0542a, boolean z, Z20.b bVar) throws Z20.h, java.io.IOException {
        z30.k kVar = new z30.k();
        kVar.B(z);
        z30.r.a aVar = new z30.r.a(kVar);
        v(abstractC0542a, bVar, aVar);
        z30.C1925b c1925bF = aVar.f();
        if (c1925bF.b.isEmpty()) {
            throw new Z20.h("Image did not contain any directories.");
        }
        return c1925bF;
    }

    public final void v(c30.AbstractC0542a abstractC0542a, Z20.b bVar, z30.r.c cVar) throws Z20.h, java.io.IOException {
        z30.g gVarZ = z(abstractC0542a);
        if (cVar.e(gVarZ)) {
            w(abstractC0542a, gVarZ.f, 0, bVar, cVar, new java.util.ArrayList());
        }
    }

    public final boolean w(c30.AbstractC0542a abstractC0542a, long j, int i, Z20.b bVar, z30.r.c cVar, java.util.List<java.lang.Number> list) throws Z20.h, java.io.IOException {
        return x(abstractC0542a, j, i, bVar, cVar, false, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5 A[Catch: all -> 0x00ae, TryCatch #4 {all -> 0x00ae, blocks: (B:6:0x0023, B:12:0x0033, B:13:0x003b, B:17:0x004a, B:21:0x0086, B:22:0x008a, B:26:0x009b, B:29:0x00a6, B:33:0x00b2, B:36:0x00b7, B:37:0x00e1, B:38:0x00e2, B:44:0x010b, B:46:0x0132, B:48:0x0138, B:49:0x013f, B:51:0x0145, B:52:0x014c, B:57:0x0158, B:59:0x015e, B:62:0x0173, B:64:0x017b, B:66:0x0192, B:76:0x01a5, B:79:0x01ad, B:72:0x019e, B:77:0x01a9, B:81:0x01b7, B:83:0x01bd, B:88:0x01d3, B:93:0x01dd), top: B:109:0x0023, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x(c30.AbstractC0542a abstractC0542a, long j, int i, Z20.b bVar, z30.r.c cVar, boolean z, java.util.List<java.lang.Number> list) throws Z20.h, java.io.IOException {
        z30.f fVar;
        int i2;
        java.util.ArrayList arrayList;
        boolean zX;
        z30.f fVar2;
        if (list.contains(java.lang.Long.valueOf(j))) {
            return false;
        }
        list.add(java.lang.Long.valueOf(j));
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            if (j >= abstractC0542a.h()) {
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return true;
            }
            b30.C0522d.x(inputStreamF, j);
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            try {
                int iM = b30.C0522d.m("DirectoryEntryCount", inputStreamF, "Not a Valid TIFF File", j());
                for (int i3 = 0; i3 < iM; i3++) {
                    int iM2 = b30.C0522d.m("Tag", inputStreamF, "Not a Valid TIFF File", j());
                    int iM3 = b30.C0522d.m("Type", inputStreamF, "Not a Valid TIFF File", j());
                    long jO = b30.C0522d.o("Count", inputStreamF, "Not a Valid TIFF File", j()) & 4294967295L;
                    byte[] bArrU = b30.C0522d.u("Offset", inputStreamF, 4, "Not a Valid TIFF File");
                    long jD = b30.g.D(bArrU, j()) & 4294967295L;
                    if (iM2 != 0) {
                        try {
                            C30.a aVarA = C30.a.a(iM3);
                            long jC = aVarA.c() * jO;
                            if (jC <= 4) {
                                fVar2 = new z30.f(iM2, i, aVarA, jO, jD, bArrU, j(), i3);
                                arrayList2.add(fVar2);
                                if (cVar.c(fVar2)) {
                                    if (inputStreamF != null) {
                                        inputStreamF.close();
                                    }
                                    return true;
                                }
                            } else {
                                if (jD >= 0 && jD + jC <= abstractC0542a.h()) {
                                    bArrU = abstractC0542a.c(jD, (int) jC);
                                    fVar2 = new z30.f(iM2, i, aVarA, jO, jD, bArrU, j(), i3);
                                    arrayList2.add(fVar2);
                                    if (cVar.c(fVar2)) {
                                    }
                                }
                                if (this.c) {
                                    throw new java.io.IOException("Attempt to read byte range starting from " + jD + " of length " + jC + " which is outside the file's size of " + abstractC0542a.h());
                                }
                            }
                        } catch (Z20.h unused) {
                            continue;
                        }
                    }
                }
                z30.C1926c c1926c = new z30.C1926c(i, arrayList2, j, b30.C0522d.o("nextDirectoryOffset", inputStreamF, "Not a Valid TIFF File", j()) & 4294967295L, j());
                if (cVar.a()) {
                    if (c1926c.X()) {
                        c1926c.b0(q(abstractC0542a, c1926c));
                    }
                    if (c1926c.V()) {
                        c1926c.a0(o(abstractC0542a, c1926c));
                    }
                }
                if (!cVar.b(c1926c)) {
                    if (inputStreamF != null) {
                        inputStreamF.close();
                    }
                    return true;
                }
                if (cVar.d()) {
                    F30.o[] oVarArr = {A30.f.W, A30.f.h0, A30.f.N1};
                    int[] iArr = {-2, -3, -4};
                    int i4 = 0;
                    while (i4 < 3) {
                        z30.f fVarG = c1926c.g(oVarArr[i4]);
                        if (fVarG != null) {
                            try {
                                fVar = fVarG;
                                i2 = i4;
                                arrayList = arrayList2;
                            } catch (Z20.h e) {
                                e = e;
                                fVar = fVarG;
                                i2 = i4;
                                arrayList = arrayList2;
                            }
                            try {
                                zX = x(abstractC0542a, c1926c.o(r0), iArr[i4], bVar, cVar, true, list);
                            } catch (Z20.h e2) {
                                e = e2;
                                if (this.c) {
                                    throw e;
                                }
                                zX = false;
                                if (zX) {
                                }
                                i4 = i2 + 1;
                                arrayList2 = arrayList;
                            }
                            if (zX) {
                                arrayList.remove(fVar);
                            }
                        } else {
                            i2 = i4;
                            arrayList = arrayList2;
                        }
                        i4 = i2 + 1;
                        arrayList2 = arrayList;
                    }
                }
                if (!z) {
                    long j2 = c1926c.f;
                    if (j2 > 0) {
                        w(abstractC0542a, j2, i + 1, bVar, cVar, list);
                    }
                }
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return true;
            } catch (java.io.IOException e3) {
                if (this.c) {
                    throw e3;
                }
                if (inputStreamF != null) {
                    inputStreamF.close();
                }
                return true;
            }
        } finally {
        }
    }

    public z30.C1925b y(c30.AbstractC0542a abstractC0542a, boolean z, Z20.b bVar) throws Z20.h, java.io.IOException {
        z30.r.b bVar2 = new z30.r.b(z);
        r(abstractC0542a, bVar, bVar2);
        z30.C1925b c1925bF = bVar2.f();
        if (c1925bF.b.isEmpty()) {
            throw new Z20.h("Image did not contain any directories.");
        }
        return c1925bF;
    }

    public final z30.g z(c30.AbstractC0542a abstractC0542a) throws Z20.h, java.io.IOException {
        java.io.InputStream inputStreamF = abstractC0542a.f();
        try {
            z30.g gVarA = A(inputStreamF);
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            return gVarA;
        } catch (java.lang.Throwable th) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}

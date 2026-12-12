package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q {
    public static final int q = 2;
    public static final int r = 1;
    public static final int s = 0;
    public T20.t a;
    public T20.h b;
    public T20.b c;
    public T20.l d;
    public T20.g e;
    public T20.f f;
    public T20.i g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public java.io.PrintWriter l;
    public byte[][] m;
    public boolean[] n;
    public boolean[] o;
    public java.io.InputStream p;

    public final U20.A a(int i) throws S20.G {
        U20.A a = new U20.A();
        int[] iArrJ = this.e.J();
        int[] iArrK = this.e.K();
        if (iArrJ != null) {
            a.a = iArrJ[i];
            a.b = iArrK[i];
        } else {
            a.a = this.a.v();
            a.b = this.a.w();
        }
        U20.z zVar = a.d;
        int i2 = this.e.I()[i];
        java.lang.String str = this.b.S()[i2];
        int iLastIndexOf = str.lastIndexOf(K50.c.r) + 1;
        java.util.ArrayList arrayList = this.e.C()[i];
        U20.T t = null;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((U20.AbstractC0360c) arrayList.get(i3)).j()) {
                t = (U20.T) arrayList.get(i3);
            }
        }
        if (t != null) {
            a.k = new U20.AbstractC0360c[]{(U20.AbstractC0360c) zVar.d(t)};
        } else if (this.c.B().f(T20.c.M, 0).a(this.e.c0()[i])) {
            int i4 = -1;
            for (int i5 = 0; i5 < str.length(); i5++) {
                if (str.charAt(i5) <= '$') {
                    i4 = i5;
                }
            }
            a.k = new U20.AbstractC0360c[]{(U20.AbstractC0360c) zVar.d(new U20.T(this.b.Q((i4 <= -1 || iLastIndexOf > i4) ? str.substring(iLastIndexOf) + ".java" : str.substring(iLastIndexOf, i4) + ".java", false)))};
        } else {
            a.k = new U20.AbstractC0360c[0];
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList.size());
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            U20.AbstractC0360c abstractC0360c = (U20.AbstractC0360c) arrayList.get(i6);
            if (!abstractC0360c.j()) {
                arrayList2.add(abstractC0360c);
            }
        }
        U20.AbstractC0360c[] abstractC0360cArr = a.k;
        U20.AbstractC0360c[] abstractC0360cArr2 = new U20.AbstractC0360c[abstractC0360cArr.length + arrayList2.size()];
        a.k = abstractC0360cArr2;
        java.lang.System.arraycopy(abstractC0360cArr, 0, abstractC0360cArr2, 0, abstractC0360cArr.length);
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            U20.AbstractC0360c abstractC0360c2 = (U20.AbstractC0360c) arrayList2.get(i7);
            zVar.d(abstractC0360c2);
            a.k[abstractC0360cArr.length + i7] = abstractC0360c2;
        }
        U20.B bD = zVar.d(this.b.B(i2));
        U20.B bD2 = zVar.d(this.b.B(this.e.H()[i]));
        int length = this.e.F()[i].length;
        U20.B[] bArr = new U20.B[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr[i8] = zVar.d(this.b.B(this.e.F()[i][i8]));
        }
        int i9 = this.e.D()[i];
        U20.B[] bArr2 = new U20.B[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.e.U()[i][i10];
            bArr2[i10] = zVar.d(new U20.C0367j(this.b.O(this.b.U()[i11]), this.b.M(this.b.V()[i11]), this.e.V()[i][i10], this.e.T()[i][i10]));
        }
        int i12 = this.e.G()[i];
        U20.B[] bArr3 = new U20.B[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = this.e.Z()[i][i13];
            bArr3[i13] = zVar.d(new U20.C0374q(this.b.O(this.b.U()[i14]), this.b.M(this.b.V()[i14]), this.e.a0()[i][i13], this.e.X()[i][i13]));
        }
        zVar.e();
        T20.m[] mVarArr = d().W()[i];
        boolean z = mVarArr != null;
        U20.J j = new U20.J(T20.c.D);
        T20.m[] mVarArrD = g().D(str, zVar);
        java.util.List listB = b(mVarArr, mVarArrD);
        int i15 = 0;
        boolean z2 = false;
        while (i15 < listB.size()) {
            T20.m mVar = (T20.m) listB.get(i15);
            java.util.List list = listB;
            int iU = mVar.u();
            U20.B[] bArr4 = bArr3;
            int iO = mVar.o();
            U20.B[] bArr5 = bArr2;
            int iT = mVar.t();
            U20.B[] bArr6 = bArr;
            int i16 = length;
            U20.B b = bD2;
            U20.B b2 = bD;
            j.l(iU != -1 ? this.b.B(iU) : this.b.C(mVar.v()), mVar.l() ? iO != -1 ? this.b.B(iO) : this.b.C(mVar.p()) : null, !mVar.k() ? iT != -1 ? this.b.O(iT) : this.b.P(mVar.s()) : null, mVar.f);
            i15++;
            listB = list;
            bArr3 = bArr4;
            bArr2 = bArr5;
            bArr = bArr6;
            length = i16;
            bD2 = b;
            bD = b2;
            z2 = true;
        }
        U20.B b3 = bD;
        U20.B b4 = bD2;
        int i17 = length;
        U20.B[] bArr7 = bArr3;
        U20.B[] bArr8 = bArr;
        U20.B[] bArr9 = bArr2;
        if (z && mVarArr.length == 0) {
            z2 = false;
        }
        if (!z && mVarArrD.length == 0) {
            z2 = false;
        }
        if (z2) {
            U20.AbstractC0360c[] abstractC0360cArr3 = a.k;
            int length2 = abstractC0360cArr3.length;
            U20.AbstractC0360c[] abstractC0360cArr4 = new U20.AbstractC0360c[length2 + 1];
            for (int i18 = 0; i18 < abstractC0360cArr3.length; i18++) {
                abstractC0360cArr4[i18] = abstractC0360cArr3[i18];
            }
            abstractC0360cArr4[length2] = j;
            a.k = abstractC0360cArr4;
            zVar.f(j);
        }
        zVar.n(this);
        a.e = (int) this.e.E()[i];
        a.f = zVar.i(b3);
        a.g = zVar.i(b4);
        a.h = new int[i17];
        for (int i19 = 0; i19 < i17; i19++) {
            a.h[i19] = zVar.i(bArr8[i19]);
        }
        a.i = bArr9;
        a.j = bArr7;
        return a;
    }

    public final java.util.List b(T20.m[] mVarArr, T20.m[] mVarArr2) {
        java.util.ArrayList arrayList = new java.util.ArrayList(mVarArr2.length);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(mVarArr2.length);
        java.util.HashSet hashSet = new java.util.HashSet(mVarArr2.length);
        if (mVarArr != null) {
            for (int i = 0; i < mVarArr.length; i++) {
                if (hashSet.add(mVarArr[i])) {
                    arrayList.add(mVarArr[i]);
                }
            }
        }
        for (int i2 = 0; i2 < mVarArr2.length; i2++) {
            if (hashSet.add(mVarArr2[i2])) {
                arrayList.add(mVarArr2[i2]);
            } else {
                arrayList2.add(mVarArr2[i2]);
            }
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.remove((T20.m) arrayList2.get(i3));
        }
        return arrayList;
    }

    public T20.b c() {
        return this.c;
    }

    public T20.g d() {
        return this.e;
    }

    public T20.r e() {
        return this.b.R();
    }

    public T20.h f() {
        return this.b;
    }

    public T20.l g() {
        return this.d;
    }

    public T20.t h() {
        return this.a;
    }

    public void i(int i, java.lang.String str) {
        if (this.k >= i) {
            this.l.println(str);
        }
    }

    public void j(boolean z) {
        this.h = true;
        this.i = z;
    }

    public final void k() throws S20.G, java.io.IOException {
        this.a.O();
        this.b.z();
        this.c.z();
        this.d.z();
        this.e.z();
        this.f.z();
        this.g.z();
        int iY = this.a.y();
        java.lang.String[] strArrD = this.g.D();
        int[] iArrE = this.g.E();
        T20.u uVarZ = this.a.z();
        this.m = new byte[iY][];
        this.n = new boolean[iY];
        this.o = new boolean[iY];
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(byteArrayOutputStream);
        int i = 0;
        for (int i2 = 0; i2 < iY; i2++) {
            java.lang.String str = strArrD[i2];
            boolean z = true;
            boolean z2 = str == null || str.equals("");
            boolean z3 = (iArrE[i2] & 2) == 2 || z2;
            if (z3 && z2) {
                strArrD[i2] = this.b.S()[this.e.I()[i]] + ".class";
            }
            if (this.h) {
                this.n[i2] = this.i;
            } else {
                boolean[] zArr = this.n;
                if ((iArrE[i2] & 1) != 1 && !uVarZ.l()) {
                    z = false;
                }
                zArr[i2] = z;
            }
            this.o[i2] = z3;
            if (z3) {
                a(i).a(dataOutputStream);
                dataOutputStream.flush();
                this.m[i] = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.reset();
                i++;
            }
        }
    }

    public final void l(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        i(2, "-------");
        T20.h hVar = new T20.h(this);
        this.b = hVar;
        hVar.y(inputStream);
        T20.b bVar = new T20.b(this);
        this.c = bVar;
        bVar.y(inputStream);
        T20.l lVar = new T20.l(this);
        this.d = lVar;
        lVar.y(inputStream);
        T20.g gVar = new T20.g(this);
        this.e = gVar;
        gVar.y(inputStream);
        T20.f fVar = new T20.f(this);
        this.f = fVar;
        fVar.y(inputStream);
        T20.i iVar = new T20.i(this);
        this.g = iVar;
        iVar.y(inputStream);
        this.g.G();
    }

    public void m(int i) {
        this.k = i;
    }

    public void n(java.io.OutputStream outputStream) {
        this.l = new java.io.PrintWriter(outputStream);
    }

    public void o(boolean z) {
        this.j = z;
    }

    public void p(java.io.InputStream inputStream, java.util.jar.JarOutputStream jarOutputStream) throws S20.G, java.lang.Error, java.io.IOException {
        r(inputStream);
        q();
        s(jarOutputStream);
    }

    public void q() throws S20.G, java.io.IOException {
        java.io.InputStream inputStream = this.p;
        if (inputStream != null) {
            l(inputStream);
        }
        k();
    }

    public void r(java.io.InputStream inputStream) throws S20.G, java.lang.Error, java.io.IOException {
        if (!inputStream.markSupported()) {
            inputStream = new java.io.BufferedInputStream(inputStream);
        }
        T20.t tVar = new T20.t(this);
        this.a = tVar;
        tVar.F(inputStream);
        int iD = ((int) this.a.d()) - this.a.e();
        if (!this.j || this.a.d() == 0) {
            l(inputStream);
            return;
        }
        byte[] bArr = new byte[iD];
        inputStream.read(bArr);
        this.p = new java.io.BufferedInputStream(new java.io.ByteArrayInputStream(bArr));
    }

    public void s(java.util.jar.JarOutputStream jarOutputStream) throws S20.G, java.io.IOException {
        t(jarOutputStream);
        java.io.PrintWriter printWriter = this.l;
        if (printWriter != null) {
            printWriter.close();
        }
    }

    public void t(java.util.jar.JarOutputStream jarOutputStream) throws S20.G, java.io.IOException {
        java.lang.String[] strArr;
        int[] iArr;
        java.lang.String[] strArrD = this.g.D();
        int[] iArrC = this.g.C();
        long[] jArrF = this.g.F();
        byte[][] bArrB = this.g.B();
        int iY = this.a.y();
        long jC = this.a.c();
        int i = 0;
        int i2 = 0;
        while (i < iY) {
            java.lang.String str = strArrD[i];
            long j = (iArrC[i] + jC) * 1000;
            boolean z = this.n[i];
            java.util.jar.JarEntry jarEntry = new java.util.jar.JarEntry(str);
            if (z) {
                jarEntry.setMethod(8);
                strArr = strArrD;
                iArr = iArrC;
            } else {
                jarEntry.setMethod(0);
                java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
                if (this.o[i]) {
                    crc32.update(this.m[i2]);
                    strArr = strArrD;
                    iArr = iArrC;
                    jarEntry.setSize(this.m[i2].length);
                } else {
                    strArr = strArrD;
                    iArr = iArrC;
                    crc32.update(bArrB[i]);
                    jarEntry.setSize(jArrF[i]);
                }
                jarEntry.setCrc(crc32.getValue());
            }
            jarEntry.setTime(j - java.util.TimeZone.getDefault().getRawOffset());
            jarOutputStream.putNextEntry(jarEntry);
            if (this.o[i]) {
                jarEntry.setSize(this.m[i2].length);
                jarOutputStream.write(this.m[i2]);
                i2++;
            } else {
                jarEntry.setSize(jArrF[i]);
                jarOutputStream.write(bArrB[i]);
            }
            i++;
            strArrD = strArr;
            iArrC = iArr;
        }
    }
}

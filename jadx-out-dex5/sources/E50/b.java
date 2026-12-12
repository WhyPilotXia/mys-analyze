package E50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public final java.lang.String a;
    public final m60.F[] b;
    public final e60.X[] c;
    public final e60.X[] d;
    public final java.lang.String[] e;
    public final int[] f;
    public F50.q g;
    public E50.a h;
    public int i;

    public b(E50.a aVar, java.lang.String str, F50.q qVar) {
        this.h = aVar;
        this.a = str;
        this.g = qVar;
        int iA = qVar.a();
        this.b = new m60.F[iA];
        this.c = new e60.X[iA];
        this.d = new e60.X[iA];
        this.f = new int[iA];
        this.e = new java.lang.String[iA];
    }

    public static E50.b d(E50.a aVar) throws java.io.IOException {
        java.lang.String strZ = aVar.z();
        F50.q qVarW = aVar.w();
        if (qVarW != null) {
            return new E50.b(aVar, strZ, qVarW);
        }
        aVar.close();
        return null;
    }

    public void a() throws java.io.IOException {
        E50.a aVar = this.h;
        if (aVar == null) {
            return;
        }
        while (true) {
            try {
                if (!aVar.v0()) {
                    return;
                } else {
                    p(aVar);
                }
            } finally {
                aVar.close();
                this.h = null;
            }
        }
    }

    public int b() throws java.io.IOException {
        E50.a aVar = this.h;
        if (aVar == null) {
            return -1;
        }
        if (aVar.v0()) {
            p(aVar);
            this.i = aVar.j();
            return aVar.B();
        }
        aVar.close();
        this.h = null;
        return -1;
    }

    public void c(int i, int i2) throws java.io.IOException {
        E50.a aVar = this.h;
        if (aVar == null) {
            return;
        }
        if (i == 0 && i2 == this.g.a()) {
            a();
            return;
        }
        while (i < i2 && !n(i, i2)) {
            if (!aVar.v0()) {
                aVar.close();
                this.h = null;
                return;
            }
            p(aVar);
            int iB = aVar.B();
            int iX = aVar.x();
            if (iB <= i && i < iX) {
                i = iX;
            }
            if (iB <= i2 && i2 < iX) {
                i2 = iB;
            }
        }
    }

    public void e() {
        this.g = null;
    }

    public F50.q f() {
        return this.g;
    }

    public java.lang.String g() {
        return this.a;
    }

    public e60.X h(int i) {
        return this.c[i];
    }

    public m60.F i(int i) {
        return this.b[i];
    }

    public e60.X j(int i) {
        return this.d[i];
    }

    public int k(int i) {
        return this.f[i] - 1;
    }

    public java.lang.String l(int i) {
        return this.e[i];
    }

    public boolean m(int i) {
        return this.f[i] != 0;
    }

    public boolean n(int i, int i2) {
        while (i < i2) {
            if (this.f[i] == 0) {
                return false;
            }
            i++;
        }
        return true;
    }

    public int o() {
        return this.i;
    }

    public final void p(E50.a aVar) {
        m60.F fQ = aVar.Q();
        e60.X xP = aVar.P();
        e60.X xR = aVar.R();
        java.lang.String strA0 = aVar.a0();
        int iK0 = aVar.k0();
        int iX = aVar.x();
        for (int iB = aVar.B(); iB < iX; iB++) {
            int[] iArr = this.f;
            if (iArr[iB] == 0) {
                this.b[iB] = fQ;
                this.c[iB] = xP;
                this.d[iB] = xR;
                this.e[iB] = strA0;
                iK0++;
                iArr[iB] = iK0;
            }
        }
    }

    public java.lang.String toString() {
        return "BlameResult: " + g();
    }
}

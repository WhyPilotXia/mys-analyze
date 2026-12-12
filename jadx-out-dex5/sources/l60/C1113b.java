package l60;

/* renamed from: l60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1113b<L extends l60.d> extends m60.F {
    public static final l60.C1113b[] A = new l60.C1113b[0];
    public static final l60.d[] B = new l60.d[0];
    public static final e60.InterfaceC0783b0[] C = new e60.InterfaceC0783b0[0];
    public l60.d[] u;
    public l60.d[] v;
    public l60.d[] w;
    public l60.d x;
    public l60.C1113b[] y;
    public e60.InterfaceC0783b0[] z;

    public C1113b(e60.AbstractC0782b abstractC0782b) {
        super(abstractC0782b);
        l60.d[] dVarArr = B;
        this.u = dVarArr;
        this.v = dVarArr;
        this.w = dVarArr;
        this.y = A;
        this.z = C;
    }

    public static l60.d[] J1(l60.d dVar, l60.d[] dVarArr) {
        int length = dVarArr.length;
        if (length == 0) {
            return new l60.d[]{dVar};
        }
        if (length == 1) {
            return new l60.d[]{dVarArr[0], dVar};
        }
        l60.d[] dVarArr2 = new l60.d[length + 1];
        java.lang.System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
        dVarArr2[length] = dVar;
        return dVarArr2;
    }

    @Override // m60.F
    public void F1() {
        l60.d[] dVarArr = B;
        this.u = dVarArr;
        this.v = dVarArr;
        this.w = dVarArr;
        this.y = A;
        this.x = null;
        super.F1();
    }

    public void H1(l60.C1113b c1113b) {
        l60.C1113b[] c1113bArr = this.y;
        int length = c1113bArr.length;
        if (length == 0) {
            this.y = new l60.C1113b[]{c1113b};
            return;
        }
        if (length == 1) {
            if (c1113b.U0().w(this.y[0].U0())) {
                return;
            }
            this.y = new l60.C1113b[]{this.y[0], c1113b};
            return;
        }
        for (l60.C1113b c1113b2 : c1113bArr) {
            if (c1113b.U0().w(c1113b2.U0())) {
                return;
            }
        }
        l60.C1113b[] c1113bArr2 = new l60.C1113b[length + 1];
        java.lang.System.arraycopy(this.y, 0, c1113bArr2, 0, length);
        c1113bArr2[length] = c1113b;
        this.y = c1113bArr2;
    }

    public void I1(l60.d dVar) {
        this.u = J1(dVar, this.u);
    }

    public void K1(l60.d dVar) {
        this.w = J1(dVar, this.w);
    }

    public void L1(l60.d dVar) {
        this.v = J1(dVar, this.v);
    }

    public final l60.C1113b M1(int i) {
        return this.y[i];
    }

    public final int N1() {
        return this.y.length;
    }

    public final L P1() {
        return (L) this.x;
    }

    public final e60.InterfaceC0783b0 Q1(int i) {
        return this.z[i];
    }

    public final int R1() {
        return this.z.length;
    }

    public final boolean S1(l60.C1113b c1113b) {
        for (l60.C1113b c1113b2 : this.y) {
            if (c1113b2 == c1113b) {
                return true;
            }
        }
        return false;
    }
}

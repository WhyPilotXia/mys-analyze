package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L0 implements e60.l0 {
    public java.io.File a;

    public L0(e60.n0 n0Var, java.lang.String str) {
        this.a = new java.io.File(n0Var.B(), "logs/" + str);
    }

    @Override // e60.l0
    public e60.k0 a(int i) throws java.io.IOException {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        try {
            byte[] bArrD = v60.A.d(this.a);
            int iN = v60.O.N(bArrD, bArrD.length);
            int i2 = 0;
            while (iN >= 0) {
                iN = v60.O.N(bArrD, iN);
                if (i == i2) {
                    return new U50.K0(bArrD, iN >= 0 ? iN + 2 : 0);
                }
                i2++;
            }
            return null;
        } catch (java.io.FileNotFoundException e) {
            if (this.a.exists()) {
                throw e;
            }
            return null;
        }
    }

    @Override // e60.l0
    public e60.k0 b() throws java.io.IOException {
        return a(0);
    }

    @Override // e60.l0
    public java.util.List<e60.k0> c(int i) throws java.io.IOException {
        try {
            byte[] bArrD = v60.A.d(this.a);
            int iN = v60.O.N(bArrD, bArrD.length);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (iN >= 0) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                iN = v60.O.N(bArrD, iN);
                arrayList.add(new U50.K0(bArrD, iN < 0 ? 0 : iN + 2));
                i = i2;
            }
            return arrayList;
        } catch (java.io.FileNotFoundException e) {
            if (this.a.exists()) {
                throw e;
            }
            return java.util.Collections.emptyList();
        }
    }

    @Override // e60.l0
    public java.util.List<e60.k0> d() throws java.io.IOException {
        return c(Integer.MAX_VALUE);
    }
}

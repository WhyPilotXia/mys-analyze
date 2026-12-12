package E50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e extends m60.O {

    public static final class a extends m60.F {
        public static final E50.e.a[] v = new E50.e.a[0];
        public E50.e.a[] u;

        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
            this.u = v;
        }

        public void H1(E50.e.a aVar) {
            E50.e.a[] aVarArr = this.u;
            int length = aVarArr.length;
            if (length == 0) {
                this.u = new E50.e.a[]{aVar};
                return;
            }
            if (length == 1) {
                this.u = new E50.e.a[]{aVar, aVarArr[0]};
                return;
            }
            E50.e.a[] aVarArr2 = new E50.e.a[length + 1];
            aVarArr2[0] = aVar;
            java.lang.System.arraycopy(aVarArr, 0, aVarArr2, 1, length);
            this.u = aVarArr2;
        }

        public E50.e.a I1(int i) {
            return this.u[i];
        }

        public int J1() {
            return this.u.length;
        }
    }

    public e(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // m60.O
    /* renamed from: X2, reason: merged with bridge method [inline-methods] */
    public E50.e.a y2() throws java.io.IOException {
        E50.e.a aVar = (E50.e.a) super.y2();
        if (aVar == null) {
            return null;
        }
        for (int i = 0; i < aVar.u1(); i++) {
            ((E50.e.a) aVar.t1(i)).H1(aVar);
        }
        return aVar;
    }

    @Override // m60.O
    public m60.F p0(e60.AbstractC0782b abstractC0782b) {
        return new E50.e.a(abstractC0782b);
    }
}

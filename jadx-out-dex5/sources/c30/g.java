package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends C30.a {
    public g(int i, java.lang.String str) {
        super(i, str, 8);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        boolean z = fVar.l() != C30.a.m;
        return fVar.g() == 1 ? b30.g.H(bArrD, fVar.e(), z) : b30.g.J(bArrD, fVar.e(), z);
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof b30.m) {
            return b30.g.i((b30.m) obj, byteOrder);
        }
        if (obj instanceof b30.m[]) {
            return b30.g.r((b30.m[]) obj, byteOrder);
        }
        if (obj instanceof java.lang.Number) {
            return b30.g.i(b30.m.e(((java.lang.Number) obj).doubleValue()), byteOrder);
        }
        int i = 0;
        if (obj instanceof java.lang.Number[]) {
            java.lang.Number[] numberArr = (java.lang.Number[]) obj;
            b30.m[] mVarArr = new b30.m[numberArr.length];
            while (i < numberArr.length) {
                mVarArr[i] = b30.m.e(numberArr[i].doubleValue());
                i++;
            }
            return b30.g.r(mVarArr, byteOrder);
        }
        if (!(obj instanceof double[])) {
            throw new Z20.i("Invalid data", obj);
        }
        double[] dArr = (double[]) obj;
        b30.m[] mVarArr2 = new b30.m[dArr.length];
        while (i < dArr.length) {
            mVarArr2[i] = b30.m.e(dArr[i]);
            i++;
        }
        return b30.g.r(mVarArr2, byteOrder);
    }
}

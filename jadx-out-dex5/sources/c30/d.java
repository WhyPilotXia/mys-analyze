package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends C30.a {
    public d(int i, java.lang.String str) {
        super(i, str, 8);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        return fVar.g() == 1 ? java.lang.Double.valueOf(b30.g.v(bArrD, fVar.e())) : b30.g.x(bArrD, fVar.e());
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof java.lang.Double) {
            return b30.g.f(((java.lang.Double) obj).doubleValue(), byteOrder);
        }
        if (obj instanceof double[]) {
            return b30.g.l((double[]) obj, byteOrder);
        }
        if (!(obj instanceof java.lang.Double[])) {
            throw new Z20.i("Invalid data", obj);
        }
        java.lang.Double[] dArr = (java.lang.Double[]) obj;
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = dArr[i].doubleValue();
        }
        return b30.g.l(dArr2, byteOrder);
    }
}

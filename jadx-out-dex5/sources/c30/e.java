package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends C30.a {
    public e(int i, java.lang.String str) {
        super(i, str, 4);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        return fVar.g() == 1 ? java.lang.Float.valueOf(b30.g.z(bArrD, fVar.e())) : b30.g.B(bArrD, fVar.e());
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof java.lang.Float) {
            return b30.g.g(((java.lang.Float) obj).floatValue(), byteOrder);
        }
        if (obj instanceof float[]) {
            return b30.g.n((float[]) obj, byteOrder);
        }
        if (!(obj instanceof java.lang.Float[])) {
            throw new Z20.i("Invalid data", obj);
        }
        java.lang.Float[] fArr = (java.lang.Float[]) obj;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        return b30.g.n(fArr2, byteOrder);
    }
}

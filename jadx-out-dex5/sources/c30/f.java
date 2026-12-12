package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends C30.a {
    public f(int i, java.lang.String str) {
        super(i, str, 4);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        return fVar.g() == 1 ? java.lang.Integer.valueOf(b30.g.D(bArrD, fVar.e())) : b30.g.F(bArrD, fVar.e());
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof java.lang.Integer) {
            return b30.g.h(((java.lang.Integer) obj).intValue(), byteOrder);
        }
        if (obj instanceof int[]) {
            return b30.g.p((int[]) obj, byteOrder);
        }
        if (!(obj instanceof java.lang.Integer[])) {
            throw new Z20.i("Invalid data", obj);
        }
        java.lang.Integer[] numArr = (java.lang.Integer[]) obj;
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return b30.g.p(iArr, byteOrder);
    }
}

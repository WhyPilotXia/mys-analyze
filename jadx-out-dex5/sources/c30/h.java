package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends C30.a {
    public h(int i, java.lang.String str) {
        super(i, str, 2);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        return fVar.g() == 1 ? java.lang.Short.valueOf(b30.g.L(bArrD, fVar.e())) : b30.g.N(bArrD, fVar.e());
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof java.lang.Short) {
            return b30.g.j(((java.lang.Short) obj).shortValue(), byteOrder);
        }
        if (obj instanceof short[]) {
            return b30.g.t((short[]) obj, byteOrder);
        }
        if (!(obj instanceof java.lang.Short[])) {
            throw new Z20.i("Invalid data", obj);
        }
        java.lang.Short[] shArr = (java.lang.Short[]) obj;
        int length = shArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = shArr[i].shortValue();
        }
        return b30.g.t(sArr, byteOrder);
    }
}

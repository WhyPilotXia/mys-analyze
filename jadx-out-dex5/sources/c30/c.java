package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends C30.a {
    public c(int i, java.lang.String str) {
        super(i, str, 1);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        return fVar.g() == 1 ? java.lang.Byte.valueOf(bArrD[0]) : bArrD;
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof java.lang.Byte) {
            return new byte[]{((java.lang.Byte) obj).byteValue()};
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new Z20.i("Invalid data", obj);
    }
}

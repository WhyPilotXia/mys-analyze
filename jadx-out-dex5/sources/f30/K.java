package F30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K extends F30.C0229a {
    public K(java.lang.String str, int i, A30.s sVar) {
        super(str, i, C30.a.d, -1, sVar);
    }

    @Override // F30.C0229a
    public byte[] a(C30.a aVar, java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (!(obj instanceof java.lang.String)) {
            throw new Z20.i("Text value not String", obj);
        }
        byte[] bytes = ((java.lang.String) obj).getBytes(java.nio.charset.StandardCharsets.UTF_16LE);
        byte[] bArr = new byte[bytes.length + 2];
        java.lang.System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    @Override // F30.C0229a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.lang.String c(z30.f fVar) throws Z20.h {
        if (fVar.l() != C30.a.d) {
            throw new Z20.h("Text field not encoded as bytes.");
        }
        byte[] bArrD = fVar.d();
        return new java.lang.String(bArrD, 0, (bArrD.length >= 2 && bArrD[bArrD.length + (-1)] == 0 && bArrD[bArrD.length - 2] == 0) ? bArrD.length - 2 : bArrD.length, java.nio.charset.StandardCharsets.UTF_16LE);
    }
}

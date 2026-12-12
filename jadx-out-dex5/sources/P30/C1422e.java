package p30;

/* renamed from: p30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1422e extends b30.C0521c {
    public C1422e() {
        n(java.nio.ByteOrder.BIG_ENDIAN);
    }

    public boolean o(byte[] bArr) {
        return b30.C0522d.A(bArr, k30.C1073a.e);
    }

    public java.lang.String p(byte[] bArr) throws Z20.h {
        if (!o(bArr)) {
            throw new Z20.h("Invalid JPEG XMP Segment.");
        }
        int iD = k30.C1073a.e.d();
        return new java.lang.String(bArr, iD, bArr.length - iD, java.nio.charset.StandardCharsets.UTF_8);
    }
}

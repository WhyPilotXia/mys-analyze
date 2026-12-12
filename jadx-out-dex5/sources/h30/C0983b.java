package h30;

/* renamed from: h30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0983b extends h30.c {
    public final java.util.List<byte[]> b;

    public C0983b(int i, java.util.List<byte[]> list) {
        super(i);
        this.b = list;
    }

    public byte[] a() throws java.io.IOException {
        return b(false);
    }

    public byte[] b(boolean z) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        for (int i = 0; i < this.b.size(); i++) {
            byte[] bArr = this.b.get(i);
            if (z && i > 0) {
                byteArrayOutputStream.write(bArr.length);
            }
            byteArrayOutputStream.write(bArr);
        }
        return byteArrayOutputStream.toByteArray();
    }
}

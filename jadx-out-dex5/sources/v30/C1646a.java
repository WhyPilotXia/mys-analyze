package v30;

/* renamed from: v30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1646a {
    public final int a;
    public final byte[] b;
    public final byte[] c;

    public C1646a(int i, byte[] bArr, byte[] bArr2) {
        this.a = i;
        this.b = bArr;
        this.c = bArr2;
    }

    public java.lang.String a() {
        L30.a.c("getName: " + this.b.length);
        return new java.lang.String(this.b, java.nio.charset.StandardCharsets.ISO_8859_1);
    }
}

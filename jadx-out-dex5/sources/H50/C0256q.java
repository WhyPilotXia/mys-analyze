package H50;

/* renamed from: H50.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0256q extends java.lang.IllegalArgumentException {
    public static final long a = 1;

    public C0256q(byte[] bArr, int i, int i2) {
        super(a(bArr, i, i2));
    }

    public static java.lang.String a(byte[] bArr, int i, int i2) {
        try {
            return java.text.MessageFormat.format(P50.a.d().R5, new java.lang.String(bArr, i, i2, java.nio.charset.StandardCharsets.US_ASCII));
        } catch (java.lang.StringIndexOutOfBoundsException unused) {
            return P50.a.d().S5;
        }
    }

    public C0256q(java.lang.String str) {
        super(java.text.MessageFormat.format(P50.a.d().R5, str));
    }
}

package e60;

/* renamed from: e60.D, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0776D implements java.io.Serializable {
    public static final long b = 1;
    public byte[] a;

    public C0776D(@A50.a byte[] bArr) {
        this.a = bArr;
    }

    public java.lang.String a() {
        return new java.lang.String(this.a, java.nio.charset.StandardCharsets.US_ASCII);
    }

    public java.lang.String toString() {
        java.lang.String str;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("GpgSignature[");
        if (this.a != null) {
            str = "length " + this.a.length;
        } else {
            str = "null";
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }
}

package k40;

/* renamed from: k40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1080b extends k40.AbstractC1079a {
    public final byte[] d;
    public final java.lang.String e;

    public C1080b(byte[] bArr, java.lang.String str, java.lang.String str2) {
        super(str);
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("byte[] may not be null");
        }
        this.d = bArr;
        this.e = str2;
    }

    @Override // k40.InterfaceC1081c
    public java.lang.String a() {
        return this.e;
    }

    @Override // k40.InterfaceC1082d
    public long b() {
        return this.d.length;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String c() {
        return null;
    }

    @Override // k40.InterfaceC1082d
    public java.lang.String e() {
        return "binary";
    }

    @Override // k40.InterfaceC1081c
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        outputStream.write(this.d);
    }

    public C1080b(byte[] bArr, java.lang.String str) {
        this(bArr, "application/octet-stream", str);
    }
}

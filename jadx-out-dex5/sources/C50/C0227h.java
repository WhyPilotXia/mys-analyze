package C50;

/* renamed from: C50.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0227h extends C50.AbstractC0228i {
    public static final long g = 1;
    public java.lang.String b;
    public java.lang.String c;
    public byte[] d;
    public java.lang.String e;
    public int f;

    public C0227h(java.lang.Exception exc, java.lang.String str, java.lang.String str2) {
        super(java.text.MessageFormat.format(P50.a.d().L4, str, str2), exc);
        this.b = str;
        this.c = str2;
    }

    public java.lang.String a() {
        return this.e;
    }

    public java.lang.String b() {
        return this.b;
    }

    public byte[] c() {
        return this.d;
    }

    public java.lang.String d() {
        return this.c;
    }

    public int e() {
        return this.f;
    }

    public C0227h(int i, java.lang.String str, java.lang.String str2, byte[] bArr, java.lang.String str3) {
        super(java.text.MessageFormat.format(P50.a.d().M4, str, str2, java.lang.Integer.valueOf(i), str3));
        this.f = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = str3;
    }
}

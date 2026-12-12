package H50;

/* renamed from: H50.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0250k extends java.lang.IllegalStateException {
    public static final long c = 1;
    public final java.lang.String a;
    public final java.lang.String b;

    public C0250k(java.lang.String str, java.lang.String str2) {
        super(java.lang.String.valueOf(str) + ' ' + str2);
        this.a = str;
        this.b = str2;
    }

    public java.lang.String a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.b;
    }
}

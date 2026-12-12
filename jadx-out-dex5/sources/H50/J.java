package H50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J extends java.lang.IllegalArgumentException {
    public static final long b = 1;
    public final java.lang.String a;

    public J(java.lang.String str) {
        this.a = str;
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
        return java.lang.String.valueOf(super.toString()) + ":" + this.a;
    }

    public J(java.lang.String str, java.lang.String str2) {
        super(str);
        this.a = str2;
    }
}

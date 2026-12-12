package E60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends java.io.IOException {
    public final java.lang.String a;
    public final java.lang.String b;

    public f(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        super(str);
        this.a = str2;
        this.b = str3;
    }

    public java.lang.String a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
        return super.toString() + ". Mimetype=" + this.a + ", URL=" + this.b;
    }
}

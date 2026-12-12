package E60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends java.io.IOException {
    public final int a;
    public final java.lang.String b;

    public b(java.lang.String str, int i, java.lang.String str2) {
        super(str + ". Status=" + i + ", URL=[" + str2 + "]");
        this.a = i;
        this.b = str2;
    }

    public int a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.b;
    }
}

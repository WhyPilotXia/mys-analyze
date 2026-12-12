package B20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public final java.lang.String a;
    public final t20.InterfaceC1576a b;
    public final java.io.InputStream c;
    public final boolean d;
    public final int e;

    public a(java.lang.String str, int i2) {
        java.util.Objects.requireNonNull(str, "fileName");
        this.a = str;
        this.e = i2;
        this.c = null;
        this.b = null;
        this.d = true;
    }

    public t20.InterfaceC1576a a() {
        return this.b;
    }

    public java.io.InputStream b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public java.lang.String d() {
        return this.a;
    }

    public int e() {
        return this.e;
    }

    public a(t20.InterfaceC1576a interfaceC1576a, java.io.InputStream inputStream, boolean z) {
        java.util.Objects.requireNonNull(interfaceC1576a, "archiveEntry");
        java.util.Objects.requireNonNull(inputStream, "inputStream");
        this.b = interfaceC1576a;
        this.c = inputStream;
        this.e = 2;
        this.a = null;
        this.d = z;
    }
}

package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public final int a;
    public int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public b(int i) {
        this.a = i;
        this.c = (i >> 24) & 255;
        this.d = (i >> 16) & 255;
        this.e = (i >> 8) & 255;
        this.f = i & 255;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof M30.b) && ((M30.b) obj).a == this.a;
    }

    public int hashCode() {
        return this.a;
    }
}

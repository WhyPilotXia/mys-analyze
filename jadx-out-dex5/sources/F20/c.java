package F20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public boolean a = true;
    public int b = -1;

    public int a() {
        return this.b;
    }

    public void b(int i) {
        if (i >= -1 && i <= 9) {
            this.b = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Invalid Deflate compression level: " + i);
    }

    public void c(boolean z) {
        this.a = z;
    }

    public boolean d() {
        return this.a;
    }
}

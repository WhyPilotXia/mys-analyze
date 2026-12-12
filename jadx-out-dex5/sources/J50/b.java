package J50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends J50.a {
    public final char c;

    public b(char c) {
        super(false);
        this.c = c;
    }

    @Override // J50.a
    public final boolean c(char c) {
        return c == this.c;
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(this.c);
    }
}

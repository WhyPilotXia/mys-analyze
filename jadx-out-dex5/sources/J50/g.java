package J50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends J50.a {
    public final char c;

    public g(char c, boolean z) {
        super(z);
        this.c = c;
    }

    @Override // J50.a
    public final boolean c(char c) {
        return c != this.c;
    }

    public java.lang.String toString() {
        return b() ? R60.h.X1 : "?";
    }
}

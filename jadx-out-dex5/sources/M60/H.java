package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H {
    public static final m60.H d = new m60.H.a("UNINTERESTING", 4);
    public static final m60.H e = new m60.H.a("SEEN", 2);
    public final m60.O a;
    public final java.lang.String b;
    public final int c;

    public static class a extends m60.H {
        public a(java.lang.String str, int i) {
            super(null, str, i);
        }

        @Override // m60.H
        public m60.O a() {
            throw new java.lang.UnsupportedOperationException(java.text.MessageFormat.format(P50.a.d().E6, toString()));
        }
    }

    public H(m60.O o, java.lang.String str, int i) {
        this.a = o;
        this.b = str;
        this.c = i;
    }

    public m60.O a() {
        return this.a;
    }

    public java.lang.String toString() {
        return this.b;
    }
}

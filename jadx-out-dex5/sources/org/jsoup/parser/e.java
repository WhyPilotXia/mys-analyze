package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends java.util.ArrayList<org.jsoup.parser.d> {
    public static final int c = 16;
    public final int a;
    public final int b;

    public e(int i, int i2) {
        super(i);
        this.a = i;
        this.b = i2;
    }

    public static org.jsoup.parser.e g() {
        return new org.jsoup.parser.e(0, 0);
    }

    public static org.jsoup.parser.e h(int i) {
        return new org.jsoup.parser.e(16, i);
    }

    public boolean c() {
        return size() < this.b;
    }

    @Override // java.util.ArrayList
    public java.lang.Object clone() {
        return super.clone();
    }

    public int d() {
        return this.b;
    }

    public e(org.jsoup.parser.e eVar) {
        this(eVar.a, eVar.b);
    }
}

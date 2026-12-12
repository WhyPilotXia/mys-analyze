package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public int a;
    public java.lang.String b;
    public java.lang.String c;

    public d(org.jsoup.parser.a aVar, java.lang.String str) {
        this.a = aVar.Q();
        this.b = aVar.w();
        this.c = str;
    }

    public java.lang.String a() {
        return this.b;
    }

    public java.lang.String b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public java.lang.String toString() {
        return "<" + this.b + ">: " + this.c;
    }

    public d(org.jsoup.parser.a aVar, java.lang.String str, java.lang.Object... objArr) {
        this.a = aVar.Q();
        this.b = aVar.w();
        this.c = java.lang.String.format(str, objArr);
    }

    public d(int i, java.lang.String str) {
        this.a = i;
        this.b = java.lang.String.valueOf(i);
        this.c = str;
    }

    public d(int i, java.lang.String str, java.lang.Object... objArr) {
        this.a = i;
        this.b = java.lang.String.valueOf(i);
        this.c = java.lang.String.format(str, objArr);
    }
}

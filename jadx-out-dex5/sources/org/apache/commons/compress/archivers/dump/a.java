package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public final int a;
    public final int b;
    public final int c;
    public final java.lang.String d;

    public a(int i, int i2, int i3, java.lang.String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public int a() {
        return this.a;
    }

    public java.lang.String b() {
        return this.d;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public java.lang.String toString() {
        return java.lang.String.format("[%d]: %s", java.lang.Integer.valueOf(this.a), this.d);
    }
}

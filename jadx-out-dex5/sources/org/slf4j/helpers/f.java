package org.slf4j.helpers;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static org.slf4j.helpers.f d = new org.slf4j.helpers.f(null);
    public final java.lang.String a;
    public final java.lang.Throwable b;
    public final java.lang.Object[] c;

    public f(java.lang.String str) {
        this(str, null, null);
    }

    public java.lang.Object[] a() {
        return this.c;
    }

    public java.lang.String b() {
        return this.a;
    }

    public java.lang.Throwable c() {
        return this.b;
    }

    public f(java.lang.String str, java.lang.Object[] objArr, java.lang.Throwable th) {
        this.a = str;
        this.b = th;
        this.c = objArr;
    }
}

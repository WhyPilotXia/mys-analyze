package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U0 implements java.io.Serializable {
    public static final long c = 1;
    public final java.lang.String a;
    public final java.lang.String b;

    public U0(java.lang.String str, java.lang.String str2) {
        this.a = str;
        this.b = str2;
    }

    public java.lang.String a() {
        return this.b;
    }

    public java.lang.String b() {
        return this.a;
    }

    public java.lang.String toString() {
        return b() + f40.C0860a.d + a();
    }
}

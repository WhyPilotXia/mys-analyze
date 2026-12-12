package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.a1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1315a1 extends java.io.IOException {
    public static final int c = 403;
    public static final long d = 1;
    public final int a;
    public boolean b;

    public C1315a1() {
        this.a = 403;
    }

    public int a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public void c() {
        this.b = true;
    }

    public C1315a1(java.lang.String str) {
        super(str);
        this.a = 403;
    }

    public C1315a1(java.lang.String str, int i) {
        super(str);
        this.a = i;
    }

    public C1315a1(java.lang.String str, java.lang.Throwable th) {
        super(str, th);
        this.a = 403;
    }

    public C1315a1(java.lang.String str, java.lang.Throwable th, int i) {
        super(str, th);
        this.a = i;
    }

    public C1315a1(java.lang.Throwable th) {
        this(P50.a.d().w5, th);
    }
}

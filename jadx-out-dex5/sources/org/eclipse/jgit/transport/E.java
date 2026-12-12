package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class E {
    public final java.util.Set<e60.M> a;
    public final int b;
    public final java.util.Set<e60.M> c;
    public final org.eclipse.jgit.transport.I d;
    public final java.util.Set<java.lang.String> e;
    public final int f;
    public final java.util.List<java.lang.String> g;

    @A50.b
    public final java.lang.String h;

    public E(@A50.a java.util.Set<e60.M> set, int i, @A50.a java.util.Set<e60.M> set2, @A50.a org.eclipse.jgit.transport.I i2, @A50.a java.util.Set<java.lang.String> set3, int i3, @A50.a java.util.List<java.lang.String> list, @A50.b java.lang.String str) {
        java.util.Objects.requireNonNull(set);
        this.a = set;
        this.b = i;
        java.util.Objects.requireNonNull(set2);
        this.c = set2;
        java.util.Objects.requireNonNull(i2);
        this.d = i2;
        java.util.Objects.requireNonNull(set3);
        this.e = set3;
        this.f = i3;
        java.util.Objects.requireNonNull(list);
        this.g = list;
        this.h = str;
    }

    @A50.b
    public java.lang.String a() {
        return this.h;
    }

    @A50.a
    public java.util.Set<java.lang.String> b() {
        return this.e;
    }

    @A50.a
    public java.util.Set<e60.M> c() {
        return this.c;
    }

    @A50.a
    public java.util.List<java.lang.String> d() {
        return this.g;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.b;
    }

    @A50.a
    public org.eclipse.jgit.transport.I g() {
        return this.d;
    }

    @A50.a
    public java.util.Set<e60.M> h() {
        return this.a;
    }
}

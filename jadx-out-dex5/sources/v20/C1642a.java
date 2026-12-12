package v20;

/* renamed from: v20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1642a implements t20.InterfaceC1576a {
    public final v20.C1644c a;

    /* renamed from: v20.a$a, reason: collision with other inner class name */
    public static class C0177a {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
        public static final int i = 8;
        public static final int j = 9;
        public static final int k = 10;
        public static final int l = 11;
    }

    public C1642a() {
        this.a = new v20.C1644c();
    }

    public int a() {
        return this.a.c;
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        return new java.util.Date(f() ? this.a.h * 1000 : org.apache.commons.compress.archivers.zip.k0.g(this.a.h & 4294967295L));
    }

    public int c() {
        return this.a.e;
    }

    public int d() {
        return this.a.m;
    }

    public int e() {
        if (f()) {
            return d();
        }
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((v20.C1642a) obj).a);
    }

    public boolean f() {
        return a() == 2 || a() == 8;
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        v20.C1644c c1644c = this.a;
        return (c1644c.d & 16) != 0 ? c1644c.t.replaceAll(K50.c.r, java.util.regex.Matcher.quoteReplacement(java.io.File.separator)) : c1644c.t;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        return this.a.j;
    }

    public int hashCode() {
        java.lang.String name = getName();
        if (name == null) {
            return 0;
        }
        return name.hashCode();
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        return this.a.f == 3;
    }

    public C1642a(v20.C1644c c1644c) {
        this.a = c1644c;
    }
}

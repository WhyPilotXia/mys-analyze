package K50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements java.lang.Comparable<K50.d> {
    public final java.lang.String a;
    public final java.lang.String b;
    public final java.lang.String c;
    public final java.lang.String d;
    public final java.util.Set<java.lang.String> e;
    public final java.util.List<K50.d.a> f;
    public final java.util.List<K50.d.b> g;
    public java.lang.String h;
    public java.lang.String i;
    public java.lang.String j;

    public static class a extends K50.d.c {
        public a(e60.n0 n0Var, java.lang.String str, java.lang.String str2, java.lang.String str3) {
            super(n0Var, str, str2, str3);
        }

        public void a() throws H50.A, java.io.IOException {
            java.io.File file = new java.io.File(this.a.I0(), java.lang.String.valueOf(this.b) + K50.c.r + this.c);
            java.io.File file2 = new java.io.File(this.a.I0(), this.d);
            java.lang.Throwable th = null;
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file2);
                    try {
                        java.nio.channels.FileChannel channel = fileInputStream.getChannel();
                        fileOutputStream.getChannel().transferFrom(channel, 0L, channel.size());
                        fileOutputStream.close();
                        fileInputStream.close();
                        file2.setExecutable(file.canExecute());
                    } catch (java.lang.Throwable th2) {
                        fileOutputStream.close();
                        throw th2;
                    }
                } catch (java.lang.Throwable th3) {
                    if (0 == 0) {
                        th = th3;
                    } else if (null != th3) {
                        th.addSuppressed(th3);
                    }
                    fileInputStream.close();
                    throw th;
                }
            } catch (java.lang.Throwable th4) {
                if (0 == 0) {
                    throw th4;
                }
                if (null != th4) {
                    th.addSuppressed(th4);
                }
                throw null;
            }
        }
    }

    public static class b extends K50.d.c {
        public b(e60.n0 n0Var, java.lang.String str, java.lang.String str2, java.lang.String str3) {
            super(n0Var, str, str2, str3);
        }
    }

    public static class c {
        public final e60.n0 a;
        public final java.lang.String b;
        public final java.lang.String c;
        public final java.lang.String d;

        public c(e60.n0 n0Var, java.lang.String str, java.lang.String str2, java.lang.String str3) {
            this.a = n0Var;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }
    }

    public d(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.util.Set<java.lang.String> set, java.lang.String str5) {
        str.getClass();
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            this.b = str;
        }
        this.c = str3;
        this.d = str4;
        this.e = set;
        this.h = str5;
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
    }

    public K50.d A(java.lang.String str) {
        this.e.clear();
        this.e.addAll(java.util.Arrays.asList(str.split(",")));
        return this;
    }

    public void B(java.lang.String str) {
        this.h = str;
    }

    public K50.d C(java.lang.String str) {
        this.i = str;
        return this;
    }

    public void a(K50.d.a aVar) {
        this.f.add(aVar);
    }

    public void b(java.util.Collection<K50.d.a> collection) {
        this.f.addAll(collection);
    }

    public void c(K50.d.b bVar) {
        this.g.add(bVar);
    }

    public void d(java.util.Collection<K50.d.b> collection) {
        this.g.addAll(collection);
    }

    public void e() {
        this.f.clear();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof K50.d) {
            return q().equals(((K50.d) obj).q());
        }
        return false;
    }

    public void f() {
        this.g.clear();
    }

    public java.lang.String getName() {
        return this.a;
    }

    public java.lang.String getPath() {
        return this.b;
    }

    public int hashCode() {
        return q().hashCode();
    }

    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(K50.d dVar) {
        return q().compareTo(dVar.q());
    }

    public java.util.List<K50.d.a> n() {
        return java.util.Collections.unmodifiableList(this.f);
    }

    public java.util.Set<java.lang.String> o() {
        return this.e;
    }

    public java.util.List<K50.d.b> p() {
        return java.util.Collections.unmodifiableList(this.g);
    }

    public final java.lang.String q() {
        if (this.b.endsWith(K50.c.r)) {
            return this.b;
        }
        return java.lang.String.valueOf(this.b) + K50.c.r;
    }

    public java.lang.String r() {
        return this.h;
    }

    public java.lang.String s() {
        return this.d;
    }

    public java.lang.String u() {
        java.lang.String str = this.c;
        return str == null ? this.j : str;
    }

    public java.lang.String v() {
        return this.i;
    }

    public boolean w(java.lang.String str) {
        return this.e.contains(str);
    }

    public boolean x(K50.d dVar) {
        return y(dVar.q());
    }

    public boolean y(java.lang.String str) {
        return str.startsWith(q());
    }

    public K50.d z(java.lang.String str) {
        this.j = str;
        return this;
    }

    public d(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        this(str, str2, str3, str4, new java.util.HashSet(), null);
        if (str5 == null || str5.length() <= 0) {
            return;
        }
        A(str5);
    }
}

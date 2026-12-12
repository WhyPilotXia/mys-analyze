package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I {
    public static final java.lang.String q = "strip";
    public static final java.lang.String r = "error";
    public static final java.lang.String s = "pass";
    public static final java.lang.String t = "keep";
    public java.util.List h;
    public java.util.Map j;
    public java.util.Map k;
    public java.util.Map l;
    public java.util.Map m;
    public java.lang.String o;
    public org.objectweb.asm.Attribute[] p;
    public boolean a = true;
    public boolean b = false;
    public boolean c = true;
    public long d = f50.U0.h;
    public int e = 5;
    public java.lang.String f = "keep";
    public java.lang.String g = "keep";
    public java.lang.String i = "pass";
    public boolean n = false;

    public void A(boolean z) {
        this.a = z;
    }

    public void B(boolean z) {
        this.c = z;
    }

    public void C(java.lang.String str) {
        this.o = str;
    }

    public void D(java.lang.String str) {
        if ("keep".equals(str) || W20.a.c.j.equals(str)) {
            this.g = str;
            return;
        }
        throw new java.lang.IllegalArgumentException("Bad argument: -m " + str + " ? transmit modtimes should be either latest or keep (default)");
    }

    public void E(boolean z) {
        this.n = !z;
    }

    public void F(long j) {
        this.d = j;
    }

    public void G(boolean z) {
        this.b = z;
    }

    public void H(java.lang.String str) {
        this.i = str;
        if ("pass".equals(str) || "error".equals(str) || "strip".equals(str)) {
            return;
        }
        throw new java.lang.RuntimeException("Incorrect option for -U, " + str);
    }

    public void I(boolean z) {
        this.n = z;
    }

    public void a(java.lang.String str, java.lang.String str2) {
        if (this.j == null) {
            this.j = new java.util.HashMap();
        }
        this.j.put(str, str2);
    }

    public void b(java.lang.String str, java.lang.String str2) {
        if (this.m == null) {
            this.m = new java.util.HashMap();
        }
        this.m.put(str, str2);
    }

    public void c(java.lang.String str, java.lang.String str2) {
        if (this.k == null) {
            this.k = new java.util.HashMap();
        }
        this.k.put(str, str2);
    }

    public void d(java.lang.String str, java.lang.String str2) {
        if (this.l == null) {
            this.l = new java.util.HashMap();
        }
        this.l.put(str, str2);
    }

    public final void e(java.util.List list, java.util.Map map, int i) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (java.lang.String str : map.keySet()) {
            java.lang.String str2 = (java.lang.String) map.get(str);
            java.util.Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    S20.C c = (S20.C) it.next();
                    if (c.type.equals(str)) {
                        c.a(i);
                        break;
                    }
                } else {
                    list.add("error".equals(str2) ? new S20.C.a(str, i) : "strip".equals(str2) ? new S20.C.c(str, i) : "pass".equals(str2) ? new S20.C.b(str, i) : new S20.C(str, str2, i));
                }
            }
        }
    }

    public void f(java.lang.String str) {
        if (this.h == null) {
            this.h = new java.util.ArrayList();
        }
        java.lang.String property = java.lang.System.getProperty("file.separator");
        if (property.equals("\\")) {
            property = property + "\\";
        }
        this.h.add(str.replaceAll(property, K50.c.r));
    }

    public java.lang.String g() {
        return this.f;
    }

    public int h() {
        return this.e;
    }

    public java.lang.String i() {
        return this.o;
    }

    public java.lang.String j() {
        return this.g;
    }

    public long k() {
        return this.d;
    }

    public java.lang.String l() {
        return this.i;
    }

    public org.objectweb.asm.Attribute[] m() {
        if (this.p == null) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            e(arrayList, this.j, 0);
            e(arrayList, this.l, 2);
            e(arrayList, this.k, 1);
            e(arrayList, this.m, 3);
            this.p = (org.objectweb.asm.Attribute[]) arrayList.toArray(new org.objectweb.asm.Attribute[0]);
        }
        return this.p;
    }

    public java.lang.String n(java.lang.String str) {
        java.lang.String str2;
        java.util.Map map = this.j;
        return (map == null || (str2 = (java.lang.String) map.get(str)) == null) ? this.i : str2;
    }

    public java.lang.String o(java.lang.String str) {
        java.lang.String str2;
        java.util.Map map = this.m;
        return (map == null || (str2 = (java.lang.String) map.get(str)) == null) ? this.i : str2;
    }

    public java.lang.String p(java.lang.String str) {
        java.lang.String str2;
        java.util.Map map = this.k;
        return (map == null || (str2 = (java.lang.String) map.get(str)) == null) ? this.i : str2;
    }

    public java.lang.String q(java.lang.String str) {
        java.lang.String str2;
        java.util.Map map = this.l;
        return (map == null || (str2 = (java.lang.String) map.get(str)) == null) ? this.i : str2;
    }

    public boolean r() {
        return this.a;
    }

    public boolean s() {
        return "keep".equals(this.f);
    }

    public boolean t() {
        return this.c;
    }

    public boolean u(java.lang.String str) {
        java.util.List<java.lang.String> list = this.h;
        if (list == null) {
            return false;
        }
        for (java.lang.String str2 : list) {
            if (str.equals(str2)) {
                return true;
            }
            if (!str2.endsWith(".class")) {
                if (!str2.endsWith(K50.c.r)) {
                    str2 = str2 + K50.c.r;
                }
                return str.startsWith(str2);
            }
        }
        return false;
    }

    public boolean v() {
        return this.b;
    }

    public boolean w() {
        return this.n;
    }

    public void x(java.lang.String str) {
        this.h.remove(str);
    }

    public void y(java.lang.String str) {
        if ("keep".equals(str) || "true".equals(str) || "false".equals(str)) {
            this.f = str;
            return;
        }
        throw new java.lang.IllegalArgumentException("Bad argument: -H " + str + " ? deflate hint should be either true, false or keep (default)");
    }

    public void z(int i) {
        this.e = i;
    }
}

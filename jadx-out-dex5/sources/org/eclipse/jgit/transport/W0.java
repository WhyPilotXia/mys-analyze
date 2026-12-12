package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class W0 implements java.io.Serializable {
    public static final long k = 1;
    public static final java.lang.String l = "remote";
    public static final java.lang.String m = "url";
    public static final java.lang.String n = "pushurl";
    public static final java.lang.String o = "fetch";
    public static final java.lang.String p = "push";
    public static final java.lang.String q = "uploadpack";
    public static final java.lang.String r = "receivepack";
    public static final java.lang.String s = "tagopt";
    public static final java.lang.String t = "mirror";
    public static final java.lang.String u = "timeout";
    public static final java.lang.String v = "insteadof";
    public static final java.lang.String w = "pushinsteadof";
    public static final boolean x = false;
    public static final java.lang.String y = "git-upload-pack";
    public static final java.lang.String z = "git-receive-pack";
    public java.lang.String a;
    public java.util.List<org.eclipse.jgit.transport.G1> b;
    public java.util.List<org.eclipse.jgit.transport.G1> c;
    public java.util.List<org.eclipse.jgit.transport.V0> d;
    public java.util.List<org.eclipse.jgit.transport.V0> e;
    public java.lang.String f;
    public java.lang.String g;
    public org.eclipse.jgit.transport.EnumC1348l1 h;
    public boolean i;
    public int j;

    public W0(e60.r rVar, java.lang.String str) throws java.net.URISyntaxException {
        this.a = str;
        java.lang.String[] strArrH = rVar.H("remote", str, "url");
        java.util.Map<java.lang.String, java.lang.String> mapJ = j(rVar, v);
        this.b = new java.util.ArrayList(strArrH.length);
        for (java.lang.String str2 : strArrH) {
            this.b.add(new org.eclipse.jgit.transport.G1(t(str2, mapJ)));
        }
        java.lang.String[] strArrH2 = rVar.H("remote", this.a, n);
        this.c = new java.util.ArrayList(strArrH2.length);
        for (java.lang.String str3 : strArrH2) {
            this.c.add(new org.eclipse.jgit.transport.G1(str3));
        }
        if (this.c.isEmpty()) {
            java.util.Map<java.lang.String, java.lang.String> mapJ2 = j(rVar, w);
            if (!mapJ2.isEmpty()) {
                for (java.lang.String str4 : strArrH) {
                    java.lang.String strT = t(str4, mapJ2);
                    if (!str4.equals(strT)) {
                        this.c.add(new org.eclipse.jgit.transport.G1(strT));
                    }
                }
            }
        }
        this.d = rVar.D("remote", this.a, "fetch");
        this.e = rVar.D("remote", this.a, p);
        java.lang.String strG = rVar.G("remote", this.a, q);
        this.f = strG == null ? "git-upload-pack" : strG;
        java.lang.String strG2 = rVar.G("remote", this.a, r);
        this.g = strG2 == null ? "git-receive-pack" : strG2;
        try {
            this.h = org.eclipse.jgit.transport.EnumC1348l1.fromOption(rVar.G("remote", this.a, s));
        } catch (java.lang.IllegalArgumentException unused) {
            this.h = org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW;
        }
        this.i = rVar.o("remote", this.a, t, false);
        this.j = rVar.t("remote", this.a, u, 0);
    }

    public static java.util.List<org.eclipse.jgit.transport.W0> e(e60.r rVar) throws java.net.URISyntaxException {
        java.util.ArrayList arrayList = new java.util.ArrayList(rVar.I("remote"));
        java.util.Collections.sort(arrayList);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList.size());
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new org.eclipse.jgit.transport.W0(rVar, (java.lang.String) it.next()));
        }
        return arrayList2;
    }

    public void A(org.eclipse.jgit.transport.EnumC1348l1 enumC1348l1) {
        if (enumC1348l1 == null) {
            enumC1348l1 = org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW;
        }
        this.h = enumC1348l1;
    }

    public void B(int i) {
        this.j = i;
    }

    public final void C(e60.r rVar, java.lang.String str) {
        rVar.f0("remote", getName(), str);
    }

    public void D(e60.r rVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.clear();
        java.util.Iterator<org.eclipse.jgit.transport.G1> it = m().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().y());
        }
        rVar.a0("remote", getName(), "url", arrayList);
        arrayList.clear();
        java.util.Iterator<org.eclipse.jgit.transport.G1> it2 = h().iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().y());
        }
        rVar.a0("remote", getName(), n, arrayList);
        arrayList.clear();
        java.util.Iterator<org.eclipse.jgit.transport.V0> it3 = f().iterator();
        while (it3.hasNext()) {
            arrayList.add(it3.next().toString());
        }
        rVar.a0("remote", getName(), "fetch", arrayList);
        arrayList.clear();
        java.util.Iterator<org.eclipse.jgit.transport.V0> it4 = g().iterator();
        while (it4.hasNext()) {
            arrayList.add(it4.next().toString());
        }
        rVar.a0("remote", getName(), p, arrayList);
        v(rVar, q, n(), "git-upload-pack");
        v(rVar, r, i(), "git-receive-pack");
        v(rVar, s, k().option(), org.eclipse.jgit.transport.EnumC1348l1.AUTO_FOLLOW.option());
        w(rVar, t, this.i, false);
        u(rVar, u, this.j, 0);
    }

    public boolean a(org.eclipse.jgit.transport.V0 v0) {
        if (this.d.contains(v0)) {
            return false;
        }
        return this.d.add(v0);
    }

    public boolean b(org.eclipse.jgit.transport.V0 v0) {
        if (this.e.contains(v0)) {
            return false;
        }
        return this.e.add(v0);
    }

    public boolean c(org.eclipse.jgit.transport.G1 g1) {
        if (this.c.contains(g1)) {
            return false;
        }
        return this.c.add(g1);
    }

    public boolean d(org.eclipse.jgit.transport.G1 g1) {
        if (this.b.contains(g1)) {
            return false;
        }
        return this.b.add(g1);
    }

    public java.util.List<org.eclipse.jgit.transport.V0> f() {
        return java.util.Collections.unmodifiableList(this.d);
    }

    public java.util.List<org.eclipse.jgit.transport.V0> g() {
        return java.util.Collections.unmodifiableList(this.e);
    }

    public java.lang.String getName() {
        return this.a;
    }

    public java.util.List<org.eclipse.jgit.transport.G1> h() {
        return java.util.Collections.unmodifiableList(this.c);
    }

    public java.lang.String i() {
        return this.g;
    }

    public final java.util.Map<java.lang.String, java.lang.String> j(e60.r rVar, java.lang.String str) {
        java.util.HashMap map = new java.util.HashMap();
        for (java.lang.String str2 : rVar.I("url")) {
            for (java.lang.String str3 : rVar.H("url", str2, str)) {
                map.put(str3, str2);
            }
        }
        return map;
    }

    public org.eclipse.jgit.transport.EnumC1348l1 k() {
        return this.h;
    }

    public int l() {
        return this.j;
    }

    public java.util.List<org.eclipse.jgit.transport.G1> m() {
        return java.util.Collections.unmodifiableList(this.b);
    }

    public java.lang.String n() {
        return this.f;
    }

    public boolean o() {
        return this.i;
    }

    public boolean p(org.eclipse.jgit.transport.V0 v0) {
        return this.d.remove(v0);
    }

    public boolean q(org.eclipse.jgit.transport.V0 v0) {
        return this.e.remove(v0);
    }

    public boolean r(org.eclipse.jgit.transport.G1 g1) {
        return this.c.remove(g1);
    }

    public boolean s(org.eclipse.jgit.transport.G1 g1) {
        return this.b.remove(g1);
    }

    public final java.lang.String t(java.lang.String str, java.util.Map<java.lang.String, java.lang.String> map) {
        if (map.isEmpty()) {
            return str;
        }
        java.util.Map.Entry<java.lang.String, java.lang.String> entry = null;
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry2 : map.entrySet()) {
            if (entry == null || entry.getKey().length() <= entry2.getKey().length()) {
                if (str.startsWith(entry2.getKey())) {
                    entry = entry2;
                }
            }
        }
        if (entry == null) {
            return str;
        }
        return java.lang.String.valueOf(entry.getValue()) + str.substring(entry.getKey().length());
    }

    public final void u(e60.r rVar, java.lang.String str, int i, int i2) {
        if (i2 == i) {
            C(rVar, str);
        } else {
            rVar.X("remote", getName(), str, i);
        }
    }

    public final void v(e60.r rVar, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (str3.equals(str2)) {
            C(rVar, str);
        } else {
            rVar.Z("remote", getName(), str, str2);
        }
    }

    public final void w(e60.r rVar, java.lang.String str, boolean z2, boolean z3) {
        if (z3 == z2) {
            C(rVar, str);
        } else {
            rVar.V("remote", getName(), str, z2);
        }
    }

    public void x(java.util.List<org.eclipse.jgit.transport.V0> list) {
        this.d.clear();
        this.d.addAll(list);
    }

    public void y(boolean z2) {
        this.i = z2;
    }

    public void z(java.util.List<org.eclipse.jgit.transport.V0> list) {
        this.e.clear();
        this.e.addAll(list);
    }
}

package z20;

/* renamed from: z20.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1921n implements t20.InterfaceC1576a {
    public static final z20.C1921n[] s = new z20.C1921n[0];
    public java.lang.String a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public long j;
    public boolean k;
    public int l;
    public boolean m;
    public long n;
    public long o;
    public long p;
    public long q;
    public java.lang.Iterable<? extends z20.s> r;

    public static long s(java.util.Date date) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeZone(java.util.TimeZone.getTimeZone("GMT+0"));
        calendar.set(1601, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        return (date.getTime() - calendar.getTimeInMillis()) * 10000;
    }

    public static java.util.Date t(long j) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeZone(java.util.TimeZone.getTimeZone("GMT+0"));
        calendar.set(1601, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        return new java.util.Date(calendar.getTimeInMillis() + (j / 10000));
    }

    public void A(java.lang.Iterable<? extends z20.s> iterable) {
        if (iterable == null) {
            this.r = null;
            return;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.Iterator<? extends z20.s> it = iterable.iterator();
        while (it.hasNext()) {
            linkedList.addLast(it.next());
        }
        this.r = java.util.Collections.unmodifiableList(linkedList);
    }

    @java.lang.Deprecated
    public void B(int i) {
        this.n = i;
    }

    public void C(long j) {
        this.n = j;
    }

    public void D(long j) {
        this.h = j;
    }

    public void E(java.util.Date date) {
        boolean z = date != null;
        this.e = z;
        if (z) {
            this.h = s(date);
        }
    }

    public void F(boolean z) {
        this.c = z;
    }

    public void G(boolean z) {
        this.g = z;
    }

    public void H(boolean z) {
        this.m = z;
    }

    public void I(boolean z) {
        this.e = z;
    }

    public void J(boolean z) {
        this.f = z;
    }

    public void K(boolean z) {
        this.b = z;
    }

    public void L(boolean z) {
        this.k = z;
    }

    public void M(long j) {
        this.i = j;
    }

    public void N(java.util.Date date) {
        boolean z = date != null;
        this.f = z;
        if (z) {
            this.i = s(date);
        }
    }

    public void O(java.lang.String str) {
        this.a = str;
    }

    public void P(long j) {
        this.p = j;
    }

    public void Q(int i) {
        this.l = i;
    }

    public final boolean a(java.lang.Iterable<? extends z20.s> iterable, java.lang.Iterable<? extends z20.s> iterable2) {
        if (iterable == null) {
            return iterable2 == null;
        }
        if (iterable2 == null) {
            return false;
        }
        java.util.Iterator<? extends z20.s> it = iterable.iterator();
        java.util.Iterator<? extends z20.s> it2 = iterable2.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !it.next().equals(it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // t20.InterfaceC1576a
    public java.util.Date b() {
        if (this.f) {
            return t(this.i);
        }
        throw new java.lang.UnsupportedOperationException("The entry doesn't have this timestamp");
    }

    public java.util.Date c() {
        if (this.g) {
            return t(this.j);
        }
        throw new java.lang.UnsupportedOperationException("The entry doesn't have this timestamp");
    }

    @java.lang.Deprecated
    public int d() {
        return (int) this.o;
    }

    public long e() {
        return this.o;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z20.C1921n c1921n = (z20.C1921n) obj;
        return java.util.Objects.equals(this.a, c1921n.a) && this.b == c1921n.b && this.c == c1921n.c && this.d == c1921n.d && this.e == c1921n.e && this.f == c1921n.f && this.g == c1921n.g && this.h == c1921n.h && this.i == c1921n.i && this.j == c1921n.j && this.k == c1921n.k && this.l == c1921n.l && this.m == c1921n.m && this.n == c1921n.n && this.o == c1921n.o && this.p == c1921n.p && this.q == c1921n.q && a(this.r, c1921n.r);
    }

    public long f() {
        return this.q;
    }

    public java.lang.Iterable<? extends z20.s> g() {
        return this.r;
    }

    @Override // t20.InterfaceC1576a
    public java.lang.String getName() {
        return this.a;
    }

    @Override // t20.InterfaceC1576a
    public long getSize() {
        return this.p;
    }

    @java.lang.Deprecated
    public int h() {
        return (int) this.n;
    }

    public int hashCode() {
        java.lang.String name = getName();
        if (name == null) {
            return 0;
        }
        return name.hashCode();
    }

    public long i() {
        return this.n;
    }

    @Override // t20.InterfaceC1576a
    public boolean isDirectory() {
        return this.c;
    }

    public java.util.Date j() {
        if (this.e) {
            return t(this.h);
        }
        throw new java.lang.UnsupportedOperationException("The entry doesn't have this timestamp");
    }

    public boolean k() {
        return this.g;
    }

    public boolean l() {
        return this.m;
    }

    public boolean m() {
        return this.e;
    }

    public boolean n() {
        return this.f;
    }

    public boolean o() {
        return this.k;
    }

    public int p() {
        return this.l;
    }

    public boolean q() {
        return this.b;
    }

    public boolean r() {
        return this.d;
    }

    public void u(long j) {
        this.j = j;
    }

    public void v(java.util.Date date) {
        boolean z = date != null;
        this.g = z;
        if (z) {
            this.j = s(date);
        }
    }

    public void w(boolean z) {
        this.d = z;
    }

    @java.lang.Deprecated
    public void x(int i) {
        this.o = i;
    }

    public void y(long j) {
        this.o = j;
    }

    public void z(long j) {
        this.q = j;
    }
}

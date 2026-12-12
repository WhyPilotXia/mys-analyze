package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {

    public static final class A extends J60.d.D {
        public A() {
            super(0, 1);
        }

        @Override // J60.d.q
        public java.lang.String toString() {
            return ":last-of-type";
        }
    }

    public static final class B extends J60.d.q {
        public B(int i, int i2) {
            super(i, i2);
        }

        @Override // J60.d.q
        public int b(H60.j jVar, H60.j jVar2) {
            return jVar2.b1() + 1;
        }

        @Override // J60.d.q
        public java.lang.String c() {
            return "nth-child";
        }
    }

    public static final class C extends J60.d.q {
        public C(int i, int i2) {
            super(i, i2);
        }

        @Override // J60.d.q
        public int b(H60.j jVar, H60.j jVar2) {
            if (jVar2.T() == null) {
                return 0;
            }
            return jVar2.T().M0().size() - jVar2.b1();
        }

        @Override // J60.d.q
        public java.lang.String c() {
            return "nth-last-child";
        }
    }

    public static class D extends J60.d.q {
        public D(int i, int i2) {
            super(i, i2);
        }

        @Override // J60.d.q
        public int b(H60.j jVar, H60.j jVar2) {
            int i = 0;
            if (jVar2.T() == null) {
                return 0;
            }
            J60.c cVarM0 = jVar2.T().M0();
            for (int iB1 = jVar2.b1(); iB1 < cVarM0.size(); iB1++) {
                if (cVarM0.get(iB1).D2().equals(jVar2.D2())) {
                    i++;
                }
            }
            return i;
        }

        @Override // J60.d.q
        public java.lang.String c() {
            return "nth-last-of-type";
        }
    }

    public static class E extends J60.d.q {
        public E(int i, int i2) {
            super(i, i2);
        }

        @Override // J60.d.q
        public int b(H60.j jVar, H60.j jVar2) {
            int i = 0;
            if (jVar2.T() == null) {
                return 0;
            }
            java.util.Iterator<H60.j> it = jVar2.T().M0().iterator();
            while (it.hasNext()) {
                H60.j next = it.next();
                if (next.D2().equals(jVar2.D2())) {
                    i++;
                }
                if (next == jVar2) {
                    break;
                }
            }
            return i;
        }

        @Override // J60.d.q
        public java.lang.String c() {
            return "nth-of-type";
        }
    }

    public static final class F extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT = jVar2.T();
            return (jVarT == null || (jVarT instanceof H60.f) || !jVar2.C2().isEmpty()) ? false : true;
        }

        public java.lang.String toString() {
            return ":only-child";
        }
    }

    public static final class G extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT = jVar2.T();
            if (jVarT == null || (jVarT instanceof H60.f)) {
                return false;
            }
            java.util.Iterator<H60.j> it = jVarT.M0().iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().D2().equals(jVar2.D2())) {
                    i++;
                }
            }
            return i == 1;
        }

        public java.lang.String toString() {
            return ":only-of-type";
        }
    }

    public static final class H extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            if (jVar instanceof H60.f) {
                jVar = jVar.K0(0);
            }
            return jVar2 == jVar;
        }

        public java.lang.String toString() {
            return ":root";
        }
    }

    public static final class I extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            if (jVar2 instanceof H60.r) {
                return true;
            }
            for (H60.t tVar : jVar2.I2()) {
                H60.r rVar = new H60.r(org.jsoup.parser.h.p(jVar2.F2()), jVar2.l(), jVar2.j());
                tVar.c0(rVar);
                rVar.x0(tVar);
            }
            return false;
        }

        public java.lang.String toString() {
            return ":matchText";
        }
    }

    public static final class J extends J60.d {
        public final java.util.regex.Pattern a;

        public J(java.util.regex.Pattern pattern) {
            this.a = pattern;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return this.a.matcher(jVar2.H2()).find();
        }

        public java.lang.String toString() {
            return java.lang.String.format(":matches(%s)", this.a);
        }
    }

    public static final class K extends J60.d {
        public final java.util.regex.Pattern a;

        public K(java.util.regex.Pattern pattern) {
            this.a = pattern;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return this.a.matcher(jVar2.e2()).find();
        }

        public java.lang.String toString() {
            return java.lang.String.format(":matchesOwn(%s)", this.a);
        }
    }

    public static final class L extends J60.d {
        public final java.util.regex.Pattern a;

        public L(java.util.regex.Pattern pattern) {
            this.a = pattern;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return this.a.matcher(jVar2.N2()).find();
        }

        public java.lang.String toString() {
            return java.lang.String.format(":matchesWholeOwnText(%s)", this.a);
        }
    }

    public static final class M extends J60.d {
        public final java.util.regex.Pattern a;

        public M(java.util.regex.Pattern pattern) {
            this.a = pattern;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return this.a.matcher(jVar2.O2()).find();
        }

        public java.lang.String toString() {
            return java.lang.String.format(":matchesWholeText(%s)", this.a);
        }
    }

    public static final class N extends J60.d {
        public final java.lang.String a;

        public N(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.d2().equals(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s", this.a);
        }
    }

    public static final class O extends J60.d {
        public final java.lang.String a;

        public O(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.d2().endsWith(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s", this.a);
        }
    }

    /* renamed from: J60.d$a, reason: case insensitive filesystem */
    public static final class C0275a extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return true;
        }

        public java.lang.String toString() {
            return R60.h.X1;
        }
    }

    /* renamed from: J60.d$b, reason: case insensitive filesystem */
    public static final class C0276b extends J60.d {
        public final java.lang.String a;

        public C0276b(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s]", this.a);
        }
    }

    /* renamed from: J60.d$c, reason: case insensitive filesystem */
    public static abstract class AbstractC0277c extends J60.d {
        public java.lang.String a;
        public java.lang.String b;

        public AbstractC0277c(java.lang.String str, java.lang.String str2) {
            this(str, str2, true);
        }

        public AbstractC0277c(java.lang.String str, java.lang.String str2, boolean z) {
            F60.f.j(str);
            F60.f.j(str2);
            this.a = G60.d.b(str);
            boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith(q20.g.g) && str2.endsWith(q20.g.g));
            str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
            this.b = z ? G60.d.b(str2) : G60.d.c(str2, z2);
        }
    }

    /* renamed from: J60.d$d, reason: collision with other inner class name */
    public static final class C0042d extends J60.d {
        public final java.lang.String a;

        public C0042d(java.lang.String str) {
            F60.f.j(str);
            this.a = G60.d.a(str);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            java.util.Iterator<H60.a> it = jVar2.j().m().iterator();
            while (it.hasNext()) {
                if (G60.d.a(it.next().getKey()).startsWith(this.a)) {
                    return true;
                }
            }
            return false;
        }

        public java.lang.String toString() {
            return java.lang.String.format("[^%s]", this.a);
        }
    }

    /* renamed from: J60.d$e, reason: case insensitive filesystem */
    public static final class C0278e extends J60.d.AbstractC0277c {
        public C0278e(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a) && this.b.equalsIgnoreCase(jVar2.i(this.a).trim());
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s=%s]", this.a, this.b);
        }
    }

    /* renamed from: J60.d$f, reason: case insensitive filesystem */
    public static final class C0279f extends J60.d.AbstractC0277c {
        public C0279f(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a) && G60.d.a(jVar2.i(this.a)).contains(this.b);
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s*=%s]", this.a, this.b);
        }
    }

    /* renamed from: J60.d$g, reason: case insensitive filesystem */
    public static final class C0280g extends J60.d.AbstractC0277c {
        public C0280g(java.lang.String str, java.lang.String str2) {
            super(str, str2, false);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a) && G60.d.a(jVar2.i(this.a)).endsWith(this.b);
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s$=%s]", this.a, this.b);
        }
    }

    /* renamed from: J60.d$h, reason: case insensitive filesystem */
    public static final class C0281h extends J60.d {
        public java.lang.String a;
        public java.util.regex.Pattern b;

        public C0281h(java.lang.String str, java.util.regex.Pattern pattern) {
            this.a = G60.d.b(str);
            this.b = pattern;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a) && this.b.matcher(jVar2.i(this.a)).find();
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s~=%s]", this.a, this.b.toString());
        }
    }

    /* renamed from: J60.d$i, reason: case insensitive filesystem */
    public static final class C0282i extends J60.d.AbstractC0277c {
        public C0282i(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return !this.b.equalsIgnoreCase(jVar2.i(this.a));
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s!=%s]", this.a, this.b);
        }
    }

    /* renamed from: J60.d$j, reason: case insensitive filesystem */
    public static final class C0283j extends J60.d.AbstractC0277c {
        public C0283j(java.lang.String str, java.lang.String str2) {
            super(str, str2, false);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.D(this.a) && G60.d.a(jVar2.i(this.a)).startsWith(this.b);
        }

        public java.lang.String toString() {
            return java.lang.String.format("[%s^=%s]", this.a, this.b);
        }
    }

    /* renamed from: J60.d$k, reason: case insensitive filesystem */
    public static final class C0284k extends J60.d {
        public final java.lang.String a;

        public C0284k(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.I1(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(".%s", this.a);
        }
    }

    /* renamed from: J60.d$l, reason: case insensitive filesystem */
    public static final class C0285l extends J60.d {
        public final java.lang.String a;

        public C0285l(java.lang.String str) {
            this.a = G60.d.a(str);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return G60.d.a(jVar2.X0()).contains(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":containsData(%s)", this.a);
        }
    }

    /* renamed from: J60.d$m, reason: case insensitive filesystem */
    public static final class C0286m extends J60.d {
        public final java.lang.String a;

        public C0286m(java.lang.String str) {
            this.a = G60.d.a(G60.f.n(str));
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return G60.d.a(jVar2.e2()).contains(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":containsOwn(%s)", this.a);
        }
    }

    /* renamed from: J60.d$n, reason: case insensitive filesystem */
    public static final class C0287n extends J60.d {
        public final java.lang.String a;

        public C0287n(java.lang.String str) {
            this.a = G60.d.a(G60.f.n(str));
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return G60.d.a(jVar2.H2()).contains(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":contains(%s)", this.a);
        }
    }

    /* renamed from: J60.d$o, reason: case insensitive filesystem */
    public static final class C0288o extends J60.d {
        public final java.lang.String a;

        public C0288o(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.N2().contains(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":containsWholeOwnText(%s)", this.a);
        }
    }

    public static final class p extends J60.d {
        public final java.lang.String a;

        public p(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.O2().contains(this.a);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":containsWholeText(%s)", this.a);
        }
    }

    public static final class r extends J60.d {
        public final java.lang.String a;

        public r(java.lang.String str) {
            this.a = str;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return this.a.equals(jVar2.N1());
        }

        public java.lang.String toString() {
            return java.lang.String.format("#%s", this.a);
        }
    }

    public static final class s extends J60.d.t {
        public s(int i) {
            super(i);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.b1() == this.a;
        }

        public java.lang.String toString() {
            return java.lang.String.format(":eq(%d)", java.lang.Integer.valueOf(this.a));
        }
    }

    public static abstract class t extends J60.d {
        public int a;

        public t(int i) {
            this.a = i;
        }
    }

    public static final class u extends J60.d.t {
        public u(int i) {
            super(i);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar2.b1() > this.a;
        }

        public java.lang.String toString() {
            return java.lang.String.format(":gt(%d)", java.lang.Integer.valueOf(this.a));
        }
    }

    public static final class v extends J60.d.t {
        public v(int i) {
            super(i);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar != jVar2 && jVar2.b1() < this.a;
        }

        public java.lang.String toString() {
            return java.lang.String.format(":lt(%d)", java.lang.Integer.valueOf(this.a));
        }
    }

    public static final class w extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            for (H60.p pVar : jVar2.q()) {
                if (!(pVar instanceof H60.d) && !(pVar instanceof H60.u) && !(pVar instanceof H60.g)) {
                    return false;
                }
            }
            return true;
        }

        public java.lang.String toString() {
            return ":empty";
        }
    }

    public static final class x extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT = jVar2.T();
            return (jVarT == null || (jVarT instanceof H60.f) || jVar2.b1() != 0) ? false : true;
        }

        public java.lang.String toString() {
            return ":first-child";
        }
    }

    public static final class y extends J60.d.E {
        public y() {
            super(0, 1);
        }

        @Override // J60.d.q
        public java.lang.String toString() {
            return ":first-of-type";
        }
    }

    public static final class z extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT = jVar2.T();
            return (jVarT == null || (jVarT instanceof H60.f) || jVar2.b1() != jVarT.M0().size() - 1) ? false : true;
        }

        public java.lang.String toString() {
            return ":last-child";
        }
    }

    public abstract boolean a(H60.j jVar, H60.j jVar2);

    public static abstract class q extends J60.d {
        public final int a;
        public final int b;

        public q(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT = jVar2.T();
            if (jVarT == null || (jVarT instanceof H60.f)) {
                return false;
            }
            int iB = b(jVar, jVar2);
            int i = this.a;
            if (i == 0) {
                return iB == this.b;
            }
            int i2 = this.b;
            return (iB - i2) * i >= 0 && (iB - i2) % i == 0;
        }

        public abstract int b(H60.j jVar, H60.j jVar2);

        public abstract java.lang.String c();

        public java.lang.String toString() {
            return this.a == 0 ? java.lang.String.format(":%s(%d)", c(), java.lang.Integer.valueOf(this.b)) : this.b == 0 ? java.lang.String.format(":%s(%dn)", c(), java.lang.Integer.valueOf(this.a)) : java.lang.String.format(":%s(%dn%+d)", c(), java.lang.Integer.valueOf(this.a), java.lang.Integer.valueOf(this.b));
        }

        public q(int i) {
            this(0, i);
        }
    }
}

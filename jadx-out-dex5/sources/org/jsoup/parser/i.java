package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i {
    public static final int d = -1;
    public org.jsoup.parser.i.j a;
    public int b;
    public int c;

    public static final class b extends org.jsoup.parser.i.c {
        public b(java.lang.String str) {
            t(str);
        }

        @Override // org.jsoup.parser.i.c
        public java.lang.String toString() {
            return "<![CDATA[" + u() + "]]>";
        }
    }

    public static class c extends org.jsoup.parser.i {
        public java.lang.String e;

        public c() {
            super();
            this.a = org.jsoup.parser.i.j.Character;
        }

        @Override // org.jsoup.parser.i
        public org.jsoup.parser.i o() {
            super.o();
            this.e = null;
            return this;
        }

        public org.jsoup.parser.i.c t(java.lang.String str) {
            this.e = str;
            return this;
        }

        public java.lang.String toString() {
            return u();
        }

        public java.lang.String u() {
            return this.e;
        }
    }

    public static final class d extends org.jsoup.parser.i {
        public final java.lang.StringBuilder e;
        public java.lang.String f;
        public boolean g;

        public d() {
            super();
            this.e = new java.lang.StringBuilder();
            this.g = false;
            this.a = org.jsoup.parser.i.j.Comment;
        }

        @Override // org.jsoup.parser.i
        public org.jsoup.parser.i o() {
            super.o();
            org.jsoup.parser.i.p(this.e);
            this.f = null;
            this.g = false;
            return this;
        }

        public final org.jsoup.parser.i.d t(char c) {
            v();
            this.e.append(c);
            return this;
        }

        public java.lang.String toString() {
            return "<!--" + w() + "-->";
        }

        public final org.jsoup.parser.i.d u(java.lang.String str) {
            v();
            if (this.e.length() == 0) {
                this.f = str;
            } else {
                this.e.append(str);
            }
            return this;
        }

        public final void v() {
            java.lang.String str = this.f;
            if (str != null) {
                this.e.append(str);
                this.f = null;
            }
        }

        public java.lang.String w() {
            java.lang.String str = this.f;
            return str != null ? str : this.e.toString();
        }
    }

    public static final class e extends org.jsoup.parser.i {
        public final java.lang.StringBuilder e;
        public java.lang.String f;
        public final java.lang.StringBuilder g;
        public final java.lang.StringBuilder h;
        public boolean i;

        public e() {
            super();
            this.e = new java.lang.StringBuilder();
            this.f = null;
            this.g = new java.lang.StringBuilder();
            this.h = new java.lang.StringBuilder();
            this.i = false;
            this.a = org.jsoup.parser.i.j.Doctype;
        }

        @Override // org.jsoup.parser.i
        public org.jsoup.parser.i o() {
            super.o();
            org.jsoup.parser.i.p(this.e);
            this.f = null;
            org.jsoup.parser.i.p(this.g);
            org.jsoup.parser.i.p(this.h);
            this.i = false;
            return this;
        }

        public java.lang.String t() {
            return this.e.toString();
        }

        public java.lang.String toString() {
            return "<!doctype " + t() + ">";
        }

        public java.lang.String u() {
            return this.f;
        }

        public java.lang.String v() {
            return this.g.toString();
        }

        public java.lang.String w() {
            return this.h.toString();
        }

        public boolean x() {
            return this.i;
        }
    }

    public static final class f extends org.jsoup.parser.i {
        public f() {
            super();
            this.a = org.jsoup.parser.i.j.EOF;
        }

        @Override // org.jsoup.parser.i
        public org.jsoup.parser.i o() {
            super.o();
            return this;
        }

        public java.lang.String toString() {
            return "";
        }
    }

    public static final class g extends org.jsoup.parser.i.AbstractC0159i {
        public g() {
            this.a = org.jsoup.parser.i.j.EndTag;
        }

        @Override // org.jsoup.parser.i.AbstractC0159i
        public java.lang.String toString() {
            return "</" + N() + ">";
        }
    }

    public static final class h extends org.jsoup.parser.i.AbstractC0159i {
        public h() {
            this.a = org.jsoup.parser.i.j.StartTag;
        }

        @Override // org.jsoup.parser.i.AbstractC0159i, org.jsoup.parser.i
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public org.jsoup.parser.i.AbstractC0159i o() {
            super.o();
            this.o = null;
            return this;
        }

        public org.jsoup.parser.i.h O(java.lang.String str, H60.b bVar) {
            this.e = str;
            this.o = bVar;
            this.f = org.jsoup.parser.f.a(str);
            return this;
        }

        @Override // org.jsoup.parser.i.AbstractC0159i
        public java.lang.String toString() {
            if (!F() || this.o.size() <= 0) {
                return "<" + N() + ">";
            }
            return "<" + N() + org.eclipse.jgit.transport.M.c + this.o.toString() + ">";
        }
    }

    /* renamed from: org.jsoup.parser.i$i, reason: collision with other inner class name */
    public static abstract class AbstractC0159i extends org.jsoup.parser.i {
        public static final int p = 512;

        @javax.annotation.Nullable
        public java.lang.String e;

        @javax.annotation.Nullable
        public java.lang.String f;
        public final java.lang.StringBuilder g;

        @javax.annotation.Nullable
        public java.lang.String h;
        public boolean i;
        public final java.lang.StringBuilder j;

        @javax.annotation.Nullable
        public java.lang.String k;
        public boolean l;
        public boolean m;
        public boolean n;

        @javax.annotation.Nullable
        public H60.b o;

        public AbstractC0159i() {
            super();
            this.g = new java.lang.StringBuilder();
            this.i = false;
            this.j = new java.lang.StringBuilder();
            this.l = false;
            this.m = false;
            this.n = false;
        }

        public final void A(java.lang.String str) {
            java.lang.String strReplace = str.replace((char) 0, org.jsoup.parser.k.u);
            java.lang.String str2 = this.e;
            if (str2 != null) {
                strReplace = str2.concat(strReplace);
            }
            this.e = strReplace;
            this.f = org.jsoup.parser.f.a(strReplace);
        }

        public final void B() {
            this.i = true;
            java.lang.String str = this.h;
            if (str != null) {
                this.g.append(str);
                this.h = null;
            }
        }

        public final void C() {
            this.l = true;
            java.lang.String str = this.k;
            if (str != null) {
                this.j.append(str);
                this.k = null;
            }
        }

        public final void D() {
            if (this.i) {
                J();
            }
        }

        public final boolean E(java.lang.String str) {
            H60.b bVar = this.o;
            return bVar != null && bVar.B(str);
        }

        public final boolean F() {
            return this.o != null;
        }

        public final boolean G() {
            return this.n;
        }

        public final java.lang.String H() {
            java.lang.String str = this.e;
            F60.f.d(str == null || str.length() == 0);
            return this.e;
        }

        public final org.jsoup.parser.i.AbstractC0159i I(java.lang.String str) {
            this.e = str;
            this.f = org.jsoup.parser.f.a(str);
            return this;
        }

        public final void J() {
            if (this.o == null) {
                this.o = new H60.b();
            }
            if (this.i && this.o.size() < 512) {
                java.lang.String strTrim = (this.g.length() > 0 ? this.g.toString() : this.h).trim();
                if (strTrim.length() > 0) {
                    this.o.i(strTrim, this.l ? this.j.length() > 0 ? this.j.toString() : this.k : this.m ? "" : null);
                }
            }
            org.jsoup.parser.i.p(this.g);
            this.h = null;
            this.i = false;
            org.jsoup.parser.i.p(this.j);
            this.k = null;
            this.l = false;
            this.m = false;
        }

        public final java.lang.String K() {
            return this.f;
        }

        @Override // org.jsoup.parser.i
        /* renamed from: L */
        public org.jsoup.parser.i.AbstractC0159i o() {
            super.o();
            this.e = null;
            this.f = null;
            org.jsoup.parser.i.p(this.g);
            this.h = null;
            this.i = false;
            org.jsoup.parser.i.p(this.j);
            this.k = null;
            this.m = false;
            this.l = false;
            this.n = false;
            this.o = null;
            return this;
        }

        public final void M() {
            this.m = true;
        }

        public final java.lang.String N() {
            java.lang.String str = this.e;
            return str != null ? str : "[unset]";
        }

        public final void t(char c) {
            B();
            this.g.append(c);
        }

        public abstract java.lang.String toString();

        public final void u(java.lang.String str) {
            java.lang.String strReplace = str.replace((char) 0, org.jsoup.parser.k.u);
            B();
            if (this.g.length() == 0) {
                this.h = strReplace;
            } else {
                this.g.append(strReplace);
            }
        }

        public final void v(char c) {
            C();
            this.j.append(c);
        }

        public final void w(java.lang.String str) {
            C();
            if (this.j.length() == 0) {
                this.k = str;
            } else {
                this.j.append(str);
            }
        }

        public final void x(char[] cArr) {
            C();
            this.j.append(cArr);
        }

        public final void y(int[] iArr) {
            C();
            for (int i : iArr) {
                this.j.appendCodePoint(i);
            }
        }

        public final void z(char c) {
            A(java.lang.String.valueOf(c));
        }
    }

    public enum j {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    public static void p(java.lang.StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final org.jsoup.parser.i.c a() {
        return (org.jsoup.parser.i.c) this;
    }

    public final org.jsoup.parser.i.d b() {
        return (org.jsoup.parser.i.d) this;
    }

    public final org.jsoup.parser.i.e c() {
        return (org.jsoup.parser.i.e) this;
    }

    public final org.jsoup.parser.i.g d() {
        return (org.jsoup.parser.i.g) this;
    }

    public final org.jsoup.parser.i.h e() {
        return (org.jsoup.parser.i.h) this;
    }

    public int f() {
        return this.c;
    }

    public void g(int i) {
        this.c = i;
    }

    public final boolean h() {
        return this instanceof org.jsoup.parser.i.b;
    }

    public final boolean i() {
        return this.a == org.jsoup.parser.i.j.Character;
    }

    public final boolean j() {
        return this.a == org.jsoup.parser.i.j.Comment;
    }

    public final boolean k() {
        return this.a == org.jsoup.parser.i.j.Doctype;
    }

    public final boolean l() {
        return this.a == org.jsoup.parser.i.j.EOF;
    }

    public final boolean m() {
        return this.a == org.jsoup.parser.i.j.EndTag;
    }

    public final boolean n() {
        return this.a == org.jsoup.parser.i.j.StartTag;
    }

    public org.jsoup.parser.i o() {
        this.b = -1;
        this.c = -1;
        return this;
    }

    public int q() {
        return this.b;
    }

    public void r(int i) {
        this.b = i;
    }

    public java.lang.String s() {
        return getClass().getSimpleName();
    }

    public i() {
        this.c = -1;
    }
}

package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N implements org.objectweb.asm.ClassVisitor {
    public S20.O a;
    public S20.x b;
    public S20.C0319b c;
    public S20.z d;
    public S20.t e;
    public S20.C0323f f;
    public S20.y g;
    public final S20.N.d h = new S20.N.d();
    public final S20.N.e i = new S20.N.e();
    public S20.F j;
    public S20.I k;
    public boolean l;
    public org.objectweb.asm.Attribute[] m;

    public class a implements org.objectweb.asm.AnnotationVisitor {
        public final int a;
        public final java.util.List b;
        public final java.util.List c;
        public final java.util.List d;
        public final java.util.List e;

        public a(java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4) {
            this.b = list;
            this.e = list2;
            this.d = list3;
            this.c = list4;
            this.a = list.size() - 1;
        }

        public void a(java.lang.String str, java.lang.Object obj) {
            this.b.add(this.a, java.lang.Integer.valueOf(((java.lang.Integer) this.b.remove(this.a)).intValue() + 1));
            S20.N.this.g(obj, this.e, this.c);
        }

        public org.objectweb.asm.AnnotationVisitor b(java.lang.String str, java.lang.String str2) {
            throw new java.lang.RuntimeException("Not yet supported");
        }

        public org.objectweb.asm.AnnotationVisitor c(java.lang.String str) {
            this.e.add("[");
            if (str == null) {
                str = "";
            }
            this.d.add(str);
            this.b.add(0);
            return S20.N.this.new a(this.b, this.e, this.d, this.c);
        }

        public void d() {
        }

        public void e(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            this.b.add(java.lang.Integer.valueOf(((java.lang.Integer) this.b.remove(r2.size() - 1)).intValue() + 1));
            this.e.add("e");
            this.c.add(str2);
            this.c.add(str3);
        }
    }

    public static class b extends java.lang.RuntimeException {
    }

    public class d implements org.objectweb.asm.FieldVisitor {
        public d() {
        }

        public org.objectweb.asm.AnnotationVisitor a(java.lang.String str, boolean z) {
            return S20.N.this.new c(1, str, z);
        }

        public void b(org.objectweb.asm.Attribute attribute) {
            if (attribute.isUnknown()) {
                java.lang.String strL = S20.N.this.k.l();
                if (strL.equals("pass")) {
                    S20.N.this.p();
                    return;
                } else {
                    if (strL.equals("error")) {
                        throw new java.lang.Error("Unknown attribute encountered");
                    }
                    return;
                }
            }
            if (!(attribute instanceof S20.C)) {
                throw new java.lang.RuntimeException("Unexpected attribute encountered: " + attribute.type);
            }
            S20.C c = (S20.C) attribute;
            if (c.k(1)) {
                java.lang.String strP = S20.N.this.k.p(c.type);
                if (strP.equals("pass")) {
                    S20.N.this.p();
                } else if (strP.equals("error")) {
                    throw new java.lang.Error("Unknown attribute encountered");
                }
            }
            S20.N.this.e.A(c);
        }

        public void c() {
        }
    }

    public class e implements org.objectweb.asm.MethodVisitor {
        public e() {
        }

        public org.objectweb.asm.AnnotationVisitor a(java.lang.String str, boolean z) {
            return S20.N.this.new c(2, str, z);
        }

        public org.objectweb.asm.AnnotationVisitor b() {
            return S20.N.this.new c(2);
        }

        public void c(org.objectweb.asm.Attribute attribute) {
            if (attribute.isUnknown()) {
                java.lang.String strL = S20.N.this.k.l();
                if (strL.equals("pass")) {
                    S20.N.this.p();
                    return;
                } else {
                    if (strL.equals("error")) {
                        throw new java.lang.Error("Unknown attribute encountered");
                    }
                    return;
                }
            }
            if (!(attribute instanceof S20.C)) {
                throw new java.lang.RuntimeException("Unexpected attribute encountered: " + attribute.type);
            }
            S20.C c = (S20.C) attribute;
            if (attribute.isCodeAttribute()) {
                if (c.k(3)) {
                    java.lang.String strO = S20.N.this.k.o(c.type);
                    if (strO.equals("pass")) {
                        S20.N.this.p();
                    } else if (strO.equals("error")) {
                        throw new java.lang.Error("Unknown attribute encountered");
                    }
                }
                S20.N.this.e.x(c);
                return;
            }
            if (c.k(2)) {
                java.lang.String strQ = S20.N.this.k.q(c.type);
                if (strQ.equals("pass")) {
                    S20.N.this.p();
                } else if (strQ.equals("error")) {
                    throw new java.lang.Error("Unknown attribute encountered");
                }
            }
            S20.N.this.e.G(c);
        }

        public void d() {
            S20.N.this.e.w();
        }

        public void e() {
            S20.N.this.e.O();
            S20.N.this.f.w();
        }

        public void f(int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
            S20.N.this.f.x(i, str, str2, str3);
        }

        public void g(int i, int i2, java.lang.Object[] objArr, int i3, java.lang.Object[] objArr2) {
        }

        public void h(int i, int i2) {
            S20.N.this.f.y(i, i2);
        }

        public void i(int i) {
            S20.N.this.f.z(i);
        }

        public void j(int i, int i2) {
            S20.N.this.f.A(i, i2);
        }

        public void k(int i, org.objectweb.asm.Label label) {
            S20.N.this.f.B(i, label);
        }

        public void l(org.objectweb.asm.Label label) {
            S20.N.this.f.C(label);
        }

        public void m(java.lang.Object obj) {
            S20.N.this.f.D(obj);
        }

        public void n(int i, org.objectweb.asm.Label label) {
            if (S20.N.this.l) {
                return;
            }
            S20.N.this.e.C(i, label);
        }

        public void o(java.lang.String str, java.lang.String str2, java.lang.String str3, org.objectweb.asm.Label label, org.objectweb.asm.Label label2, int i) {
            if (S20.N.this.l) {
                return;
            }
            S20.N.this.e.D(str, str2, str3, label, label2, i);
        }

        public void p(org.objectweb.asm.Label label, int[] iArr, org.objectweb.asm.Label[] labelArr) {
            S20.N.this.f.E(label, iArr, labelArr);
        }

        public void q(int i, int i2) {
            S20.N.this.e.E(i, i2);
        }

        public void r(int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
            S20.N.this.f.F(i, str, str2, str3);
        }

        public void s(java.lang.String str, int i) {
            S20.N.this.f.G(str, i);
        }

        public org.objectweb.asm.AnnotationVisitor t(int i, java.lang.String str, boolean z) {
            return S20.N.this.new c(2, i, str, z);
        }

        public void u(int i, int i2, org.objectweb.asm.Label label, org.objectweb.asm.Label[] labelArr) {
            S20.N.this.f.H(i, i2, label, labelArr);
        }

        public void v(org.objectweb.asm.Label label, org.objectweb.asm.Label label2, org.objectweb.asm.Label label3, java.lang.String str) {
            S20.N.this.e.B(label, label2, label3, str);
        }

        public void w(int i, java.lang.String str) {
            S20.N.this.f.I(i, str);
        }

        public void x(int i, int i2) {
            S20.N.this.f.J(i, i2);
        }
    }

    public final void g(java.lang.Object obj, java.util.List list, java.util.List list2) {
        if (obj instanceof java.lang.Integer) {
            list.add("I");
            list2.add(obj);
            return;
        }
        if (obj instanceof java.lang.Double) {
            list.add("D");
            list2.add(obj);
            return;
        }
        if (obj instanceof java.lang.Float) {
            list.add("F");
            list2.add(obj);
            return;
        }
        if (obj instanceof java.lang.Long) {
            list.add("J");
            list2.add(obj);
            return;
        }
        if (obj instanceof java.lang.Byte) {
            list.add("B");
            list2.add(java.lang.Integer.valueOf(((java.lang.Byte) obj).intValue()));
            return;
        }
        if (obj instanceof java.lang.Character) {
            list.add("C");
            list2.add(java.lang.Integer.valueOf(((java.lang.Character) obj).charValue()));
            return;
        }
        if (obj instanceof java.lang.Short) {
            list.add("S");
            list2.add(java.lang.Integer.valueOf(((java.lang.Short) obj).intValue()));
            return;
        }
        if (obj instanceof java.lang.Boolean) {
            list.add("Z");
            list2.add(java.lang.Integer.valueOf(((java.lang.Boolean) obj).booleanValue() ? 1 : 0));
        } else if (obj instanceof java.lang.String) {
            list.add(org.chromium.net.AbstractC1305s.a);
            list2.add(obj);
        } else if (obj instanceof org.objectweb.asm.Type) {
            list.add("c");
            list2.add(((org.objectweb.asm.Type) obj).toString());
        }
    }

    public S20.C0319b h() {
        return this.c;
    }

    public S20.t i() {
        return this.e;
    }

    public S20.x j() {
        return this.b;
    }

    public S20.F k() {
        return this.j;
    }

    public S20.z l() {
        return this.d;
    }

    public S20.O m() {
        return this.a;
    }

    public boolean n() {
        return this.j.c();
    }

    public void o(S20.C0318a.b bVar, java.io.OutputStream outputStream, S20.I i) throws S20.G, java.io.IOException {
        this.k = i;
        this.l = i.v();
        int iH = i.h();
        this.m = i.m();
        S20.K.h("Start to pack a new segment with " + bVar.c() + " files including " + bVar.b() + " classes");
        S20.K.h("Initialize a header for the segment");
        S20.O o = new S20.O();
        this.a = o;
        o.T(bVar.c());
        this.a.U(this.l ^ true);
        if (!i.s()) {
            this.a.S("true".equals(i.g()));
        }
        S20.K.h("Setup constant pool bands for the segment");
        this.b = new S20.x(this, iH);
        S20.K.h("Setup attribute definition bands for the segment");
        this.c = new S20.C0319b(this, iH, this.m);
        S20.K.h("Setup internal class bands for the segment");
        this.d = new S20.z(this.a, this.b, iH);
        S20.K.h("Setup class bands for the segment");
        this.e = new S20.t(this, bVar.b(), iH, this.l);
        S20.K.h("Setup byte code bands for the segment");
        this.f = new S20.C0323f(this.b, this, iH);
        S20.K.h("Setup file bands for the segment");
        this.g = new S20.y(this.b, this.a, i, bVar, iH);
        q(bVar, this.m);
        this.b.w();
        this.c.u();
        this.d.t();
        this.e.P();
        this.f.r();
        this.g.r();
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        S20.K.h("Packing...");
        int iX = this.e.X();
        this.a.F(iX);
        this.b.o(byteArrayOutputStream);
        if (iX > 0) {
            this.c.o(byteArrayOutputStream);
            this.d.o(byteArrayOutputStream);
            this.e.o(byteArrayOutputStream);
            this.f.o(byteArrayOutputStream);
        }
        this.g.o(byteArrayOutputStream);
        java.io.ByteArrayOutputStream byteArrayOutputStream2 = new java.io.ByteArrayOutputStream();
        this.a.o(byteArrayOutputStream2);
        byteArrayOutputStream2.writeTo(outputStream);
        byteArrayOutputStream.writeTo(outputStream);
        bVar.a(byteArrayOutputStream2.size());
        bVar.a(byteArrayOutputStream.size());
        S20.K.h("Wrote total of " + bVar.g() + " bytes");
        S20.K.h("Transmitted " + bVar.c() + " files of " + bVar.d() + " input bytes in a segment of " + bVar.g() + " bytes");
    }

    public final void p() {
        throw new S20.N.b();
    }

    public final void q(S20.C0318a.b bVar, org.objectweb.asm.Attribute[] attributeArr) throws S20.G {
        this.a.F(bVar.b());
        for (S20.F f : bVar.e()) {
            this.j = f;
            try {
                f.accept(this, attributeArr, this.l ? 2 : 0);
            } catch (S20.N.b unused) {
                this.e.Y();
                java.lang.String strA = f.a();
                this.k.f(strA);
                this.b.s(strA);
                for (S20.C0318a.C0063a c0063a : bVar.f()) {
                    if (c0063a.e().equals(strA)) {
                        c0063a.h(f.b);
                    }
                }
                throw new S20.G("Error passing file " + strA);
            }
        }
    }

    public void r(int i, int i2, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr) {
        this.f.u(str, str3);
        this.a.r(i);
        this.e.u(i, i2, str, str2, str3, strArr);
    }

    public org.objectweb.asm.AnnotationVisitor s(java.lang.String str, boolean z) {
        return new S20.N.c(0, str, z);
    }

    public void t(org.objectweb.asm.Attribute attribute) {
        if (attribute.isUnknown()) {
            java.lang.String strL = this.k.l();
            if (strL.equals("pass")) {
                p();
                return;
            } else {
                if (strL.equals("error")) {
                    throw new java.lang.Error("Unknown attribute encountered");
                }
                return;
            }
        }
        if (!(attribute instanceof S20.C)) {
            throw new java.lang.RuntimeException("Unexpected attribute encountered: " + attribute.type);
        }
        S20.C c2 = (S20.C) attribute;
        if (c2.k(0)) {
            java.lang.String strN = this.k.n(c2.type);
            if (strN.equals("pass")) {
                p();
            } else if (strN.equals("error")) {
                throw new java.lang.Error("Unknown attribute encountered");
            }
        }
        this.e.v(c2);
    }

    public void u() {
        this.e.N();
    }

    public org.objectweb.asm.FieldVisitor v(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Object obj) {
        this.e.z(i, str, str2, str3, obj);
        return this.h;
    }

    public void w(java.lang.String str, java.lang.String str2, java.lang.String str3, int i) {
        this.d.r(str, str2, str3, i);
    }

    public org.objectweb.asm.MethodVisitor x(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr) {
        this.e.F(i, str, str2, str3, strArr);
        return this.i;
    }

    public void y(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.e.y(str, str2, str3);
    }

    public void z(java.lang.String str, java.lang.String str2) {
        if (this.l) {
            return;
        }
        this.e.I(str);
    }

    public class c implements org.objectweb.asm.AnnotationVisitor {
        public int a;
        public int b;
        public java.lang.String c;
        public boolean d;
        public final java.util.List e;
        public final java.util.List f;
        public final java.util.List g;
        public final java.util.List h;
        public final java.util.List i;
        public final java.util.List j;
        public final java.util.List k;

        public class a implements org.objectweb.asm.AnnotationVisitor {
            public a() {
            }

            public void a(java.lang.String str, java.lang.Object obj) {
                S20.N.c.this.k.add(java.lang.Integer.valueOf(((java.lang.Integer) S20.N.c.this.k.remove(S20.N.c.this.k.size() - 1)).intValue() + 1));
                S20.N.c.this.j.add(str);
                S20.N.c cVar = S20.N.c.this;
                S20.N.this.g(obj, cVar.f, S20.N.c.this.g);
            }

            public org.objectweb.asm.AnnotationVisitor b(java.lang.String str, java.lang.String str2) {
                throw new java.lang.RuntimeException("Not yet supported");
            }

            public org.objectweb.asm.AnnotationVisitor c(java.lang.String str) {
                throw new java.lang.RuntimeException("Not yet supported");
            }

            public void d() {
            }

            public void e(java.lang.String str, java.lang.String str2, java.lang.String str3) {
                S20.N.c.this.k.add(java.lang.Integer.valueOf(((java.lang.Integer) S20.N.c.this.k.remove(S20.N.c.this.k.size() - 1)).intValue() + 1));
                S20.N.c.this.f.add("e");
                S20.N.c.this.j.add(str);
                S20.N.c.this.g.add(str2);
                S20.N.c.this.g.add(str3);
            }
        }

        public c(int i, java.lang.String str, boolean z) {
            this.a = -1;
            this.b = -1;
            this.e = new java.util.ArrayList();
            this.f = new java.util.ArrayList();
            this.g = new java.util.ArrayList();
            this.h = new java.util.ArrayList();
            this.i = new java.util.ArrayList();
            this.j = new java.util.ArrayList();
            this.k = new java.util.ArrayList();
            this.a = i;
            this.c = str;
            this.d = z;
        }

        public void e(java.lang.String str, java.lang.Object obj) {
            if (str == null) {
                str = "";
            }
            this.e.add(str);
            S20.N.this.g(obj, this.f, this.g);
        }

        public org.objectweb.asm.AnnotationVisitor f(java.lang.String str, java.lang.String str2) {
            this.f.add("@");
            if (str == null) {
                str = "";
            }
            this.e.add(str);
            this.i.add(str2);
            this.k.add(0);
            return new S20.N.c.a();
        }

        public org.objectweb.asm.AnnotationVisitor g(java.lang.String str) {
            this.f.add("[");
            if (str == null) {
                str = "";
            }
            this.e.add(str);
            this.h.add(0);
            return S20.N.this.new a(this.h, this.f, this.e, this.g);
        }

        public void h() {
            if (this.c == null) {
                S20.N.this.e.t(this.e, this.f, this.g, this.h, this.i, this.j, this.k);
            } else if (this.b != -1) {
                S20.N.this.e.H(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
            } else {
                S20.N.this.e.s(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
            }
        }

        public void i(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            this.f.add("e");
            if (str == null) {
                str = "";
            }
            this.e.add(str);
            this.g.add(str2);
            this.g.add(str3);
        }

        public c(int i) {
            this.a = -1;
            this.b = -1;
            this.e = new java.util.ArrayList();
            this.f = new java.util.ArrayList();
            this.g = new java.util.ArrayList();
            this.h = new java.util.ArrayList();
            this.i = new java.util.ArrayList();
            this.j = new java.util.ArrayList();
            this.k = new java.util.ArrayList();
            this.a = i;
        }

        public c(int i, int i2, java.lang.String str, boolean z) {
            this.a = -1;
            this.b = -1;
            this.e = new java.util.ArrayList();
            this.f = new java.util.ArrayList();
            this.g = new java.util.ArrayList();
            this.h = new java.util.ArrayList();
            this.i = new java.util.ArrayList();
            this.j = new java.util.ArrayList();
            this.k = new java.util.ArrayList();
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = z;
        }
    }
}

package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class R0 {
    public e60.n0 e;
    public boolean f;
    public boolean h;
    public final java.lang.StringBuilder a = new java.lang.StringBuilder(100);
    public final char[] b = new char[40];
    public final java.util.Set<java.lang.String> c = new java.util.LinkedHashSet();
    public final java.util.Set<e60.M> d = new java.util.HashSet();
    public boolean g = true;
    public final java.util.Map<java.lang.String, java.lang.String> i = new java.util.HashMap();

    public static class a extends org.eclipse.jgit.transport.R0 {
        public final java.nio.charset.CharsetEncoder j = java.nio.charset.StandardCharsets.UTF_8.newEncoder();
        public final org.eclipse.jgit.transport.C1326e0 k;
        public byte[] l;
        public java.nio.ByteBuffer m;
        public char[] n;
        public java.nio.CharBuffer o;

        public a(org.eclipse.jgit.transport.C1326e0 c1326e0) {
            byte[] bArr = new byte[256];
            this.l = bArr;
            this.m = java.nio.ByteBuffer.wrap(bArr);
            char[] cArr = new char[256];
            this.n = cArr;
            this.o = java.nio.CharBuffer.wrap(cArr);
            this.k = c1326e0;
        }

        @Override // org.eclipse.jgit.transport.R0
        public void g(e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
            abstractC0782b.s(this.l, 0);
            this.l[40] = 32;
            this.m.position(41);
            q(str);
            if (this.g) {
                this.g = false;
                if (!this.c.isEmpty()) {
                    p(0);
                    for (java.lang.String str2 : this.c) {
                        p(32);
                        q(str2);
                    }
                }
            }
            p(10);
            this.k.j(this.l, 0, this.m.position());
        }

        @Override // org.eclipse.jgit.transport.R0
        public void h() throws java.io.IOException {
            this.k.a();
        }

        @Override // org.eclipse.jgit.transport.R0
        public void o(java.lang.CharSequence charSequence) throws java.io.IOException {
            this.k.k(charSequence.toString());
        }

        public final void p(int i) {
            if (!this.m.hasRemaining()) {
                r();
            }
            this.m.put((byte) i);
        }

        public final void q(java.lang.String str) throws java.nio.charset.CharacterCodingException {
            int length = str.length();
            if (length > this.n.length) {
                char[] cArr = new char[length + 256];
                this.n = cArr;
                this.o = java.nio.CharBuffer.wrap(cArr);
            }
            str.getChars(0, length, this.n, 0);
            this.o.position(0).limit(length);
            this.j.reset();
            while (true) {
                java.nio.charset.CoderResult coderResultEncode = this.j.encode(this.o, this.m, true);
                if (coderResultEncode.isOverflow()) {
                    r();
                } else if (coderResultEncode.isUnderflow()) {
                    return;
                } else {
                    coderResultEncode.throwException();
                }
            }
        }

        public final void r() {
            int iPosition = this.m.position();
            byte[] bArr = this.l;
            byte[] bArr2 = new byte[bArr.length << 1];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, iPosition);
            this.l = bArr2;
            java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr2);
            this.m = byteBufferWrap;
            byteBufferWrap.position(iPosition);
        }
    }

    public void a(java.lang.String str, java.lang.String str2) {
        if (this.h) {
            this.i.put(str, str2);
            return;
        }
        e(org.eclipse.jgit.transport.K.n, java.lang.String.valueOf(str) + f40.C0860a.d + str2);
    }

    public final void b(e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        this.d.add(abstractC0782b.a0());
        g(abstractC0782b, str);
    }

    public final void c(e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        if (this.d.contains(abstractC0782b)) {
            return;
        }
        b(abstractC0782b, str);
    }

    public void d(java.lang.String str) {
        this.c.add(str);
    }

    public void e(java.lang.String str, java.lang.String str2) {
        if (str2 != null) {
            this.c.add(java.lang.String.valueOf(str) + '=' + str2);
        }
    }

    public void f(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        c(abstractC0782b, ".have");
    }

    public void g(e60.AbstractC0782b abstractC0782b, java.lang.String str) throws java.io.IOException {
        this.a.setLength(0);
        abstractC0782b.v(this.b, this.a);
        this.a.append(' ');
        this.a.append(str);
        if (this.g) {
            this.g = false;
            if (!this.c.isEmpty()) {
                this.a.append((char) 0);
                for (java.lang.String str2 : this.c) {
                    this.a.append(' ');
                    this.a.append(str2);
                }
                this.a.append(' ');
            }
        }
        this.a.append('\n');
        o(this.a);
    }

    public abstract void h() throws java.io.IOException;

    public void i(e60.n0 n0Var) {
        this.e = n0Var;
    }

    public boolean j() {
        return this.g;
    }

    public java.util.Set<e60.M> k(java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        java.lang.String str;
        e60.n0 n0Var;
        java.util.Iterator<e60.InterfaceC0783b0> it = e60.C0785c0.d(collection).iterator();
        while (it.hasNext()) {
            e60.InterfaceC0783b0 next = it.next();
            e60.M mA = next.a();
            if (mA != null) {
                if (this.h) {
                    java.lang.String str2 = "";
                    if (this.i.containsKey(next.getName())) {
                        str = " symref-target:" + this.i.get(next.getName());
                    } else {
                        str = "";
                    }
                    if (this.f) {
                        if (!next.e() && (n0Var = this.e) != null) {
                            next = n0Var.m0().C(next);
                        }
                        e60.M mD = next.d();
                        if (mD != null) {
                            str2 = " peeled:" + mD.getName();
                        }
                    }
                    o(java.lang.String.valueOf(mA.getName()) + org.eclipse.jgit.transport.M.c + next.getName() + str + str2 + b60.C0535b.h);
                } else {
                    b(mA, next.getName());
                    if (this.f) {
                        if (!next.e()) {
                            e60.n0 n0Var2 = this.e;
                            if (n0Var2 != null) {
                                next = n0Var2.m0().C(next);
                            }
                        }
                        if (next.d() != null) {
                            b(next.d(), java.lang.String.valueOf(next.getName()) + "^{}");
                        }
                    }
                }
            }
        }
        return this.d;
    }

    @java.lang.Deprecated
    public java.util.Set<e60.M> l(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map) throws java.io.IOException {
        return k(map.values());
    }

    public void m(boolean z) {
        this.f = z;
    }

    public void n(boolean z) {
        this.h = z;
    }

    public abstract void o(java.lang.CharSequence charSequence) throws java.io.IOException;
}

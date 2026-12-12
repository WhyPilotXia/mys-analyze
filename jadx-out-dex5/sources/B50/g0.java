package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g0 extends B50.C<m60.F> {
    public static final java.lang.String h = "index on {0}: {1} {2}";
    public static final java.lang.String i = "untracked files on {0}: {1} {2}";
    public static final java.lang.String j = "WIP on {0}: {1} {2}";
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public e60.X f;
    public boolean g;

    public class a extends G50.i.c {
        public final /* synthetic */ G50.j d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(G50.j jVar, G50.j jVar2) {
            super(jVar);
            this.d = jVar2;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            jVar.b(this.d);
        }
    }

    public g0(e60.n0 n0Var) {
        super(n0Var);
        this.c = h;
        this.d = j;
        this.e = e60.C0805v.H;
        this.f = new e60.X(n0Var);
    }

    private e60.InterfaceC0783b0 g() throws C50.AbstractC0228i {
        try {
            e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
            if (interfaceC0783b0G == null || interfaceC0783b0G.a() == null) {
                throw new C50.s(P50.a.d().V4);
            }
            return interfaceC0783b0G;
        } catch (java.io.IOException e) {
            throw new C50.p(P50.a.d().Ab, e);
        }
    }

    private void n(e60.M m, e60.X x, java.lang.String str) throws java.io.IOException {
        java.lang.String str2 = this.e;
        if (str2 == null) {
            return;
        }
        e60.InterfaceC0783b0 interfaceC0783b0J = this.a.j(str2);
        e60.i0 i0VarM2 = this.a.M2(this.e);
        i0VarM2.F(m);
        i0VarM2.I(x);
        i0VarM2.J(str, false);
        i0VarM2.D(true);
        if (interfaceC0783b0J != null) {
            i0VarM2.C(interfaceC0783b0J.a());
        } else {
            i0VarM2.C(e60.M.P0());
        }
        i0VarM2.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bf, code lost:
    
        if (r0 != false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c1, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c4, code lost:
    
        if (r7 == null) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c6, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ca, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01cb, code lost:
    
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01cd, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d0, code lost:
    
        r6.O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d3, code lost:
    
        if (r10 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01d5, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01d9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01da, code lost:
    
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01dc, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01e3, code lost:
    
        if (r20.isEmpty() != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e5, code lost:
    
        r22.a.o(new I50.k(null, r20));
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01f3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01f5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01f6, code lost:
    
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01fa, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01fb, code lost:
    
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01fd, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0200, code lost:
    
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0202, code lost:
    
        r0 = e60.n0.I2(r21.getTarget().getName());
        r2 = f();
        r4 = r19;
        r2.p(r4);
        r2.t(r6.S(r7));
        r9 = 7;
        r2.o(java.text.MessageFormat.format(r22.c, r0, r4.a(7).l(), r4.y1()));
        r5 = r7.r(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0240, code lost:
    
        if (r14.isEmpty() != false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0242, code lost:
    
        r11 = G50.d.B();
        r15 = r11.c();
        r16 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0252, code lost:
    
        if (r16.hasNext() != false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0254, code lost:
    
        r15.e();
        r2.s(new e60.M[0]);
        r2.t(r11.S(r7));
        r2.o(java.text.MessageFormat.format(B50.g0.i, r0, r4.a(r9).l(), r4.y1()));
        r9 = r7.r(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0282, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0285, code lost:
    
        r15.k((G50.j) r16.next());
        r9 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0293, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0298, code lost:
    
        if (r12.isEmpty() == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x029e, code lost:
    
        if (r13.isEmpty() != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02a0, code lost:
    
        r11 = r6.i();
        r12 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ac, code lost:
    
        if (r12.hasNext() != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ae, code lost:
    
        r12 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02b6, code lost:
    
        if (r12.hasNext() != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02b8, code lost:
    
        r11.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02bb, code lost:
    
        r2.p(r4);
        r2.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02c1, code lost:
    
        if (r9 == null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02c3, code lost:
    
        r2.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02c6, code lost:
    
        r2.o(java.text.MessageFormat.format(r22.d, r0, r4.a(7).l(), r4.y1()));
        r2.t(r6.S(r7));
        r0 = r7.r(r2);
        r7.flush();
        n(r0, r2.c(), r2.g());
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02fb, code lost:
    
        if (r22.g == false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02fd, code lost:
    
        r2 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0305, code lost:
    
        if (r2.hasNext() != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0308, code lost:
    
        r4 = ((G50.j) r2.next()).p();
        v60.C1758t.g(new java.io.File(r22.a.I0(), r4));
        r3.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0324, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0327, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x032a, code lost:
    
        r6.O();
        new B50.b0(r22.a).s(B50.b0.a.HARD).call();
        r0 = h(r10, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0341, code lost:
    
        if (r10 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0343, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0347, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x034e, code lost:
    
        if (r3.isEmpty() != false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0350, code lost:
    
        r22.a.o(new I50.k(null, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x035b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x035f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0362, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0366, code lost:
    
        r11.l(new G50.i.a((java.lang.String) r12.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0376, code lost:
    
        r11.l((G50.i.c) r12.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03a4, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03a6, code lost:
    
        if (r4 != r0) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03a8, code lost:
    
        r4.addSuppressed(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03ac, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03b0, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03b3, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03bb, code lost:
    
        if (r4 != r0) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03bd, code lost:
    
        r4.addSuppressed(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03c1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03c4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03c5, code lost:
    
        r6.O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03c8, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x03cb, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03d1, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03d8, code lost:
    
        if (r4 != r0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03da, code lost:
    
        r4.addSuppressed(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03de, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03e0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03e3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03ef, code lost:
    
        throw new C50.p(P50.a.d().Ab, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03f4, code lost:
    
        if (r3.isEmpty() == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x03f6, code lost:
    
        r22.a.o(new I50.k(null, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0401, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f2, code lost:
    
        throw new C50.F(new H50.U(r15.L()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f6, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0381 A[LOOP:0: B:32:0x00c1->B:180:0x0381, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03b0 A[Catch: all -> 0x03ac, TryCatch #3 {all -> 0x03ac, blocks: (B:196:0x03b0, B:197:0x03b3, B:192:0x03a8), top: B:237:0x03a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d1 A[Catch: all -> 0x03cf, TRY_LEAVE, TryCatch #17 {all -> 0x03cf, blocks: (B:210:0x03cb, B:213:0x03d1), top: B:265:0x03cb }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x01bf A[EDGE_INSN: B:288:0x01bf->B:100:0x01bf BREAK  A[LOOP:0: B:32:0x00c1->B:180:0x0381], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:? A[Catch: all -> 0x03ac, SYNTHETIC, TRY_LEAVE, TryCatch #3 {all -> 0x03ac, blocks: (B:196:0x03b0, B:197:0x03b3, B:192:0x03a8), top: B:237:0x03a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0199  */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m60.F call() throws C50.AbstractC0228i {
        java.lang.Throwable th;
        e60.V vM1;
        e60.V v;
        java.lang.Throwable th2;
        e60.InterfaceC0783b0 interfaceC0783b0;
        java.util.ArrayList arrayList;
        m60.F f;
        e60.I i2;
        boolean z;
        java.lang.Throwable th3;
        java.io.InputStream inputStreamB0;
        a();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        e60.InterfaceC0783b0 interfaceC0783b0G = g();
        java.util.ArrayList arrayList3 = null;
        try {
            vM1 = this.a.m1();
        } catch (java.lang.Throwable th4) {
            th = th4;
            arrayList3 = arrayList2;
        }
        try {
            try {
                m60.F fH = h(vM1, interfaceC0783b0G.a());
                G50.d dVarG1 = this.a.g1();
                try {
                    e60.T tK1 = this.a.k1();
                    try {
                        t60.C1601g c1601g = new t60.C1601g(this.a, vM1);
                        int i3 = 1;
                        try {
                            c1601g.f2(true);
                            c1601g.a(fH.z1());
                            c1601g.b(new G50.k(dVarG1));
                            c1601g.b(new t60.C1598d(this.a));
                            int i4 = 2;
                            ((t60.C1598d) c1601g.v0(2, t60.C1598d.class)).I0(c1601g, 1);
                            c1601g.Q1(u60.AbstractC1636a.g(new u60.k(1), new u60.C1638c(1, 2)));
                            if (c1601g.k1()) {
                                e60.I i5 = new e60.I();
                                java.util.ArrayList arrayList4 = new java.util.ArrayList();
                                java.util.ArrayList arrayList5 = new java.util.ArrayList();
                                java.util.ArrayList arrayList6 = new java.util.ArrayList();
                                int i6 = 0;
                                boolean z2 = false;
                                while (true) {
                                    t60.AbstractC1595a abstractC1595aV0 = c1601g.v0(i6, t60.AbstractC1595a.class);
                                    G50.k kVar = (G50.k) c1601g.v0(i3, G50.k.class);
                                    t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) c1601g.v0(i4, t60.AbstractC1603i.class);
                                    if (kVar != null && !kVar.L().y()) {
                                        break;
                                    }
                                    try {
                                        if (abstractC1603i != null) {
                                            if (kVar == null && abstractC1595aV0 == null && !this.g) {
                                                interfaceC0783b0 = interfaceC0783b0G;
                                                arrayList = arrayList2;
                                                f = fH;
                                                z = z2;
                                                i2 = i5;
                                            } else {
                                                if ((kVar == null || !abstractC1603i.y(kVar)) && (abstractC1595aV0 == null || !abstractC1603i.y(abstractC1595aV0))) {
                                                    try {
                                                        c1601g.X(i5, 0);
                                                        i2 = i5;
                                                        G50.j jVar = new G50.j(c1601g.p0());
                                                        v = vM1;
                                                        f = fH;
                                                        try {
                                                            jVar.M(abstractC1603i.d0());
                                                            jVar.K(abstractC1603i.c0());
                                                            jVar.I(abstractC1603i.k());
                                                            long jA0 = abstractC1603i.a0();
                                                            arrayList = arrayList2;
                                                            try {
                                                                inputStreamB0 = abstractC1603i.B0();
                                                                interfaceC0783b0 = interfaceC0783b0G;
                                                            } catch (java.lang.Throwable th5) {
                                                                th = th5;
                                                                th3 = null;
                                                            }
                                                            try {
                                                                jVar.N(tK1.g(3, jA0, inputStreamB0));
                                                                if (inputStreamB0 != null) {
                                                                    inputStreamB0.close();
                                                                }
                                                                if (kVar == null && abstractC1595aV0 == null) {
                                                                    try {
                                                                        arrayList6.add(jVar);
                                                                    } catch (java.lang.Throwable th6) {
                                                                        th = th6;
                                                                        th2 = th;
                                                                        arrayList3 = arrayList;
                                                                        try {
                                                                            c1601g.close();
                                                                            throw th2;
                                                                        } catch (java.lang.Throwable th7) {
                                                                            th = th7;
                                                                            if (th2 != null) {
                                                                            }
                                                                            if (tK1 == null) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    arrayList4.add(new B50.g0.a(jVar, jVar));
                                                                }
                                                            } catch (java.lang.Throwable th8) {
                                                                th3 = th8;
                                                                if (inputStreamB0 == null) {
                                                                    throw th3;
                                                                }
                                                                try {
                                                                    inputStreamB0.close();
                                                                    throw th3;
                                                                } catch (java.lang.Throwable th9) {
                                                                    th = th9;
                                                                    if (th3 != null) {
                                                                    }
                                                                }
                                                                th = th9;
                                                                if (th3 != null) {
                                                                    throw th;
                                                                }
                                                                if (th3 == th) {
                                                                    throw th3;
                                                                }
                                                                th3.addSuppressed(th);
                                                                throw th3;
                                                            }
                                                        } catch (java.lang.Throwable th10) {
                                                            th = th10;
                                                            arrayList = arrayList2;
                                                        }
                                                    } catch (java.lang.Throwable th11) {
                                                        th = th11;
                                                        arrayList = arrayList2;
                                                        v = vM1;
                                                    }
                                                }
                                                interfaceC0783b0 = interfaceC0783b0G;
                                                arrayList = arrayList2;
                                                f = fH;
                                                i2 = i5;
                                                z = true;
                                            }
                                            v = vM1;
                                            if (c1601g.k1()) {
                                                break;
                                            }
                                            fH = f;
                                            vM1 = v;
                                            i5 = i2;
                                            arrayList2 = arrayList;
                                            i3 = 1;
                                            i4 = 2;
                                            i6 = 0;
                                            z2 = z;
                                            interfaceC0783b0G = interfaceC0783b0;
                                        } else {
                                            interfaceC0783b0 = interfaceC0783b0G;
                                            arrayList = arrayList2;
                                            f = fH;
                                            i2 = i5;
                                            v = vM1;
                                        }
                                        if (c1601g.k1()) {
                                        }
                                    } catch (java.lang.Throwable th12) {
                                        th = th12;
                                        arrayList3 = arrayList;
                                    }
                                    if (abstractC1603i == null && abstractC1595aV0 != null) {
                                        arrayList5.add(c1601g.m0());
                                    }
                                    z = true;
                                }
                            } else {
                                try {
                                    c1601g.close();
                                    if (tK1 != null) {
                                        try {
                                            tK1.close();
                                        } catch (java.lang.Throwable th13) {
                                            th = th13;
                                            v = vM1;
                                            th2 = null;
                                            arrayList3 = arrayList2;
                                            if (th2 == null) {
                                            }
                                        }
                                    }
                                    dVarG1.O();
                                    if (vM1 != null) {
                                        try {
                                            vM1.close();
                                        } catch (java.lang.Throwable th14) {
                                            th = th14;
                                            th = null;
                                            arrayList3 = arrayList2;
                                            if (th == null) {
                                            }
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        this.a.o(new I50.k(null, arrayList2));
                                    }
                                    return null;
                                } catch (java.lang.Throwable th15) {
                                    th = th15;
                                    v = vM1;
                                    th2 = null;
                                    arrayList3 = arrayList2;
                                    if (th2 != null) {
                                    }
                                    if (tK1 == null) {
                                    }
                                }
                            }
                        } catch (java.lang.Throwable th16) {
                            th = th16;
                            arrayList3 = arrayList2;
                            v = vM1;
                        }
                    } catch (java.lang.Throwable th17) {
                        th = th17;
                        arrayList3 = arrayList2;
                        v = vM1;
                    }
                } catch (java.lang.Throwable th18) {
                    th = th18;
                    arrayList3 = arrayList2;
                    v = vM1;
                }
            } catch (java.lang.Throwable th19) {
                th = th19;
                th = th;
                if (v == null) {
                }
                th = th;
                if (th == null) {
                }
            }
        } catch (java.lang.Throwable th20) {
            th = th20;
            arrayList3 = arrayList2;
            v = vM1;
        }
    }

    public final e60.C0801q f() {
        e60.C0801q c0801q = new e60.C0801q();
        e60.X x = this.f;
        if (x == null) {
            x = new e60.X(this.a);
        }
        c0801q.j(x);
        c0801q.k(x);
        return c0801q;
    }

    public final m60.F h(e60.V v, e60.M m) throws java.io.IOException {
        try {
            m60.O o = new m60.O(v);
            try {
                return o.D2(m);
            } finally {
                o.close();
            }
        } finally {
        }
    }

    public B50.g0 i(boolean z) {
        this.g = z;
        return this;
    }

    public B50.g0 j(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.g0 k(e60.X x) {
        this.f = x;
        return this;
    }

    public B50.g0 l(java.lang.String str) {
        this.e = str;
        return this;
    }

    public B50.g0 m(java.lang.String str) {
        this.d = str;
        return this;
    }
}

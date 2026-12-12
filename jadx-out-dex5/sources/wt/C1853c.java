package wt;

/* renamed from: wt.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1853c extends wt.C1851a implements wt.d {

    @D60.m
    public final wt.h b;

    @D60.l
    public java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.util.List<wt.C1852b>> c;

    @D60.l
    public final java.util.ArrayList<java.lang.Integer> d;
    public volatile boolean e;

    @Zy.f(c = "com.mihoyo.router.core.internal.tables.BootStrapV2Table$doBootStrapV2ByStep$1", f = "BootStrapV2Table.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: wt.c$a */
    public static final class a extends Zy.p implements kotlin.jvm.functions.Function1<Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;
        public final /* synthetic */ int c;

        @Zy.f(c = "com.mihoyo.router.core.internal.tables.BootStrapV2Table$doBootStrapV2ByStep$1$1$1$deferred$1", f = "BootStrapV2Table.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: wt.c$a$a, reason: collision with other inner class name */
        public static final class C0184a extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
            public int a;
            public final /* synthetic */ wt.C1852b b;
            public final /* synthetic */ wt.C1853c c;
            public final /* synthetic */ int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0184a(wt.C1852b c1852b, wt.C1853c c1853c, int i, Wy.f<? super wt.C1853c.a.C0184a> fVar) {
                super(2, fVar);
                this.b = c1852b;
                this.c = c1853c;
                this.d = i;
            }

            @D60.l
            public final Wy.f<Ky.N0> create(@D60.m java.lang.Object obj, @D60.l Wy.f<?> fVar) {
                return new wt.C1853c.a.C0184a(this.b, this.c, this.d, fVar);
            }

            @D60.m
            public final java.lang.Object invoke(@D60.l W00.T t, @D60.m Wy.f<? super Ky.N0> fVar) {
                return create(t, fVar).invokeSuspend(Ky.N0.a);
            }

            @D60.m
            public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) {
                Yy.d.l();
                if (this.a != 0) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(obj);
                this.b.e().a(this.c.d(), this.d);
                return Ky.N0.a;
            }
        }

        /* renamed from: wt.c$a$b */
        public /* synthetic */ class b {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[yt.m.values().length];
                iArr[yt.m.MAIN.ordinal()] = 1;
                iArr[yt.m.BACKGROUND.ordinal()] = 2;
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, Wy.f<? super wt.C1853c.a> fVar) {
            super(1, fVar);
            this.c = i;
        }

        @D60.m
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(@D60.m Wy.f<? super Ky.N0> fVar) {
            return create(fVar).invokeSuspend(Ky.N0.a);
        }

        @D60.l
        public final Wy.f<Ky.N0> create(@D60.l Wy.f<?> fVar) {
            return wt.C1853c.this.new a(this.c, fVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
        @D60.m
        public final java.lang.Object invokeSuspend(@D60.l java.lang.Object obj) throws Ky.J, yt.f {
            Wy.j jVarE;
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            if (i == 0) {
                Ky.f0.n(obj);
                java.util.List<wt.C1852b> list = (java.util.List) wt.C1853c.this.c.get(Zy.b.f(this.c));
                java.util.List<wt.C1852b> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    st.C1575a.a.e("doBootStrapByStep call nothing, because the step(" + this.c + ") is not in store, plz check it!!!");
                    wt.C1853c.this.k(this.c);
                    return Ky.N0.a;
                }
                java.util.List<wt.C1852b> listB = vt.C1768a.a.b(list);
                java.util.ArrayList arrayList = new java.util.ArrayList();
                wt.C1853c c1853c = wt.C1853c.this;
                int i2 = this.c;
                for (wt.C1852b c1852b : listB) {
                    int i3 = wt.C1853c.a.b.a[c1852b.f().j().ordinal()];
                    if (i3 == 1) {
                        jVarE = W00.m0.e();
                    } else {
                        if (i3 != 2) {
                            throw new Ky.J();
                        }
                        jVarE = c1853c.a();
                    }
                    arrayList.add(W00.i.b(nt.j.b(), jVarE, (W00.V) null, new wt.C1853c.a.C0184a(c1852b, c1853c, i2, null), 2, (java.lang.Object) null));
                }
                this.a = 1;
                if (W00.f.a(arrayList, this) == objL) {
                    return objL;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ky.f0.n(obj);
            }
            wt.C1853c.this.k(this.c);
            return Ky.N0.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1853c(@D60.l wt.e eVar, @D60.m wt.h hVar) {
        super(eVar);
        kotlin.jvm.internal.K.p(eVar, "dataProvider");
        this.b = hVar;
        this.c = new java.util.concurrent.ConcurrentHashMap<>();
        this.d = new java.util.ArrayList<>();
    }

    @Override // wt.d
    public void b(int i) {
        l();
        e(new wt.C1853c.a(i, null));
    }

    @Override // wt.d
    public void c(@D60.l yt.h hVar, @D60.l yt.a aVar) throws yt.f {
        java.lang.Object next;
        kotlin.jvm.internal.K.p(hVar, "bootStrapV2");
        kotlin.jvm.internal.K.p(aVar, "meta");
        for (int i : aVar.l()) {
            if (this.c.containsKey(java.lang.Integer.valueOf(i))) {
                java.util.List<wt.C1852b> list = this.c.get(java.lang.Integer.valueOf(i));
                if (list != null) {
                    kotlin.jvm.internal.K.o(list, "this");
                    java.util.Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (kotlin.jvm.internal.K.g(((wt.C1852b) next).f().k(), aVar.k())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (((wt.C1852b) next) != null) {
                        throw new yt.f(aVar + " multiple add.");
                    }
                    list.add(new wt.C1852b(hVar, aVar));
                } else {
                    continue;
                }
            } else {
                this.c.put(java.lang.Integer.valueOf(i), Ny.H.S(new wt.C1852b[]{new wt.C1852b(hVar, aVar)}));
            }
        }
    }

    public final void i(int i) {
        int iJ;
        int iIndexOf = this.d.indexOf(java.lang.Integer.valueOf(i));
        if (iIndexOf == -1) {
            iJ = j(i, -1);
        } else {
            iJ = iIndexOf + 1;
            if (iJ >= this.d.size()) {
                iJ = -1;
            }
        }
        if (iJ != -1) {
            java.lang.Integer num = this.d.get(iJ);
            kotlin.jvm.internal.K.o(num, "orderKey[nextIndex]");
            b(num.intValue());
        } else {
            wt.h hVar = this.b;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    public final int j(int i, int i2) {
        int i3 = 0;
        for (java.lang.Object obj : this.d) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Ny.H.Z();
            }
            if (((java.lang.Number) obj).intValue() > i) {
                return i3;
            }
            i3 = i4;
        }
        return i2;
    }

    public final void k(int i) {
        wt.h hVar = this.b;
        if (hVar == null) {
            i(i);
        } else if (hVar.b(i)) {
            i(i);
        }
    }

    public final void l() {
        if (this.e) {
            return;
        }
        synchronized (wt.C1853c.class) {
            try {
                if (!this.e) {
                    java.util.ArrayList<java.lang.Integer> arrayList = this.d;
                    java.util.Enumeration<java.lang.Integer> enumerationKeys = this.c.keys();
                    kotlin.jvm.internal.K.o(enumerationKeys, "store.keys()");
                    java.util.ArrayList list = java.util.Collections.list(enumerationKeys);
                    kotlin.jvm.internal.K.o(list, "list(this)");
                    arrayList.addAll(list);
                    Ny.L.m0(this.d);
                    this.e = true;
                }
                Ky.N0 n0 = Ky.N0.a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}

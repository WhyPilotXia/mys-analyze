package m60;

/* renamed from: m60.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1144c {
    public final m60.y a;
    public final e60.InterfaceC0794j b;
    public final e60.Y c;
    public long d;
    public e60.AbstractC0782b e;
    public e60.InterfaceC0794j.a f;

    /* renamed from: m60.c$a */
    public static class a extends n60.h {
        public final e60.InterfaceC0794j.b b;

        public a(e60.InterfaceC0794j.b bVar) {
            this.b = bVar;
        }

        @Override // n60.h
        public final boolean a(m60.y yVar, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
            return !this.b.o(abstractC0782b);
        }
    }

    public C1144c(m60.y yVar, e60.InterfaceC0794j interfaceC0794j, e60.Y y) {
        this.a = yVar;
        this.b = interfaceC0794j;
        this.c = y == null ? e60.J.b : y;
    }

    public e60.InterfaceC0794j.b a(java.lang.Iterable<? extends e60.M> iterable, e60.InterfaceC0794j.b bVar, boolean z) throws java.io.IOException {
        if (!z) {
            return b(iterable, bVar, false);
        }
        try {
            return b(iterable, bVar, true);
        } catch (H50.C0260v unused) {
            e60.InterfaceC0794j.b bVarA = this.b.a();
            java.util.Iterator<? extends e60.M> it = iterable.iterator();
            while (it.hasNext()) {
                e60.InterfaceC0794j.a aVarB = this.b.b(it.next());
                if (aVarB != null) {
                    bVarA.a(aVarB);
                }
            }
            for (e60.M m : iterable) {
                if (!bVarA.o(m)) {
                    try {
                        bVarA.a((e60.InterfaceC0794j.a) b(java.util.Arrays.asList(m), bVarA, false));
                    } catch (H50.C0260v unused2) {
                    }
                }
            }
            return bVarA;
        }
    }

    public final e60.InterfaceC0794j.b b(java.lang.Iterable<? extends e60.M> iterable, e60.InterfaceC0794j.b bVar, boolean z) throws java.io.IOException {
        this.a.J2();
        e60.InterfaceC0794j.b bVarA = this.b.a();
        java.util.Iterator<? extends e60.M> it = iterable.iterator();
        while (it.hasNext()) {
            e60.InterfaceC0794j.a aVarB = this.b.b(it.next());
            if (aVarB != null) {
                bVarA.a(aVarB);
            }
        }
        boolean z2 = false;
        for (e60.M m : iterable) {
            try {
                if (!bVarA.o(m)) {
                    m60.y yVar = this.a;
                    yVar.i3(yVar.B2(m));
                    z2 = true;
                }
            } catch (H50.C0260v e) {
                if (!z) {
                    throw e;
                }
            }
        }
        if (z2) {
            if (this.e != null) {
                this.a.R2(new S50.b(this.e, this.f, bVarA));
            } else if (bVar == null) {
                this.a.R2(new S50.a(bVarA));
            } else {
                this.a.R2(new S50.c(bVar, bVarA));
            }
            this.a.p3(new m60.C1144c.a(bVarA));
            while (this.a.y2() != null) {
                this.c.update(1);
                this.d++;
            }
            while (true) {
                m60.J jL3 = this.a.l3();
                if (jL3 == null) {
                    break;
                }
                bVarA.X(jL3, jL3.V0());
                this.c.update(1);
            }
        }
        return bVarA;
    }

    public long c() {
        return this.d;
    }

    public void d(e60.InterfaceC0794j.a aVar) {
        this.f = aVar;
    }

    public void e(e60.AbstractC0782b abstractC0782b) {
        this.e = abstractC0782b;
    }
}

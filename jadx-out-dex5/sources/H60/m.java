package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends H60.j {
    public final J60.c l;

    public m(org.jsoup.parser.h hVar, java.lang.String str, H60.b bVar) {
        super(hVar, str, bVar);
        this.l = new J60.c();
    }

    public H60.m Q2(H60.j jVar) {
        this.l.add(jVar);
        return this;
    }

    @Override // H60.j, H60.p
    /* renamed from: R2, reason: merged with bridge method [inline-methods] */
    public H60.m u() {
        return (H60.m) super.u();
    }

    public J60.c S2() {
        return this.l;
    }

    public java.util.List<E60.a.b> T2() {
        H60.j jVarX2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<H60.j> it = this.l.iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (next.D2().g() && !next.D("disabled")) {
                java.lang.String strI = next.i("name");
                if (strI.length() != 0) {
                    java.lang.String strI2 = next.i("type");
                    if (!strI2.equalsIgnoreCase("button")) {
                        if ("select".equals(next.d2())) {
                            java.util.Iterator<H60.j> it2 = next.v2("option[selected]").iterator();
                            boolean z = false;
                            while (it2.hasNext()) {
                                arrayList.add(F60.e.c.f(strI, it2.next().M2()));
                                z = true;
                            }
                            if (!z && (jVarX2 = next.x2("option")) != null) {
                                arrayList.add(F60.e.c.f(strI, jVarX2.M2()));
                            }
                        } else if (!"checkbox".equalsIgnoreCase(strI2) && !"radio".equalsIgnoreCase(strI2)) {
                            arrayList.add(F60.e.c.f(strI, next.M2()));
                        } else if (next.D("checked")) {
                            arrayList.add(F60.e.c.f(strI, next.M2().length() > 0 ? next.M2() : org.eclipse.jgit.transport.C1336h1.L));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public E60.a U2() {
        java.lang.String strB = D("action") ? b("action") : l();
        F60.f.k(strB, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        E60.a.c cVar = i("method").equalsIgnoreCase("POST") ? E60.a.c.POST : E60.a.c.GET;
        H60.f fVarS = S();
        return (fVarS != null ? fVarS.U2().C() : E60.c.f()).s(strB).B(T2()).h(cVar);
    }

    @Override // H60.p
    public void Z(H60.p pVar) {
        super.Z(pVar);
        this.l.remove(pVar);
    }
}

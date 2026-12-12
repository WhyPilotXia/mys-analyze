package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public final java.util.Map a;
    public final java.util.Map b;
    public final java.util.Map c;
    public final java.util.Map d;
    public final java.util.Map[] e;
    public final java.util.Map f;

    public d() throws S20.G {
        java.util.HashMap map = new java.util.HashMap();
        this.a = map;
        java.util.HashMap map2 = new java.util.HashMap();
        this.b = map2;
        java.util.HashMap map3 = new java.util.HashMap();
        this.c = map3;
        java.util.HashMap map4 = new java.util.HashMap();
        this.d = map4;
        this.e = new java.util.Map[]{map, map2, map3, map4};
        this.f = new java.util.HashMap();
        for (T20.c cVar : g()) {
            a(cVar);
        }
    }

    public static T20.c[] g() throws S20.G {
        return new T20.c[]{new T20.c(T20.c.p, 0, "", 0), new T20.c(T20.c.p, 1, "", 0), new T20.c(T20.c.p, 2, "", 0), new T20.c(T20.c.n, 0, "", 1), new T20.c(T20.c.n, 1, "", 1), new T20.c(T20.c.n, 2, "", 1), new T20.c(T20.c.E, 3, "NH[PHH]", 1), new T20.c(T20.c.o, 0, "", 2), new T20.c(T20.c.o, 1, "", 2), new T20.c(T20.c.o, 2, "", 2), new T20.c(T20.c.F, 3, "NH[PHOHRUHRSHH]", 2), new T20.c(T20.c.q, 0, "", 3), new T20.c(T20.c.q, 1, "", 3), new T20.c(T20.c.q, 2, "", 3), new T20.c(T20.c.G, 3, "NH[PHOHRUHRSHH]", 3), new T20.c(T20.c.k, 0, "", 4), new T20.c(T20.c.k, 1, "", 4), new T20.c(T20.c.k, 2, "", 4), new T20.c(T20.c.s, 0, "", 5), new T20.c(T20.c.s, 1, "", 5), new T20.c(T20.c.s, 2, "", 5), new T20.c(T20.c.v, 0, "", 6), new T20.c(T20.c.v, 1, "", 6), new T20.c(T20.c.v, 2, "", 6), new T20.c(T20.c.u, 0, "", 7), new T20.c(T20.c.u, 1, "", 7), new T20.c(T20.c.u, 2, "", 7), new T20.c(T20.c.m, 0, "", 8), new T20.c(T20.c.m, 1, "", 8), new T20.c(T20.c.m, 2, "", 8), new T20.c(T20.c.l, 0, "", 9), new T20.c(T20.c.l, 1, "", 9), new T20.c(T20.c.l, 2, "", 9), new T20.c(T20.c.h, 0, "", 10), new T20.c(T20.c.h, 1, "", 10), new T20.c(T20.c.h, 2, "", 10), new T20.c(T20.c.r, 0, "", 11), new T20.c(T20.c.r, 1, "", 11), new T20.c(T20.c.r, 2, "", 11), new T20.c(T20.c.t, 0, "", 12), new T20.c(T20.c.t, 1, "", 12), new T20.c(T20.c.t, 2, "", 12), new T20.c(T20.c.i, 0, "", 13), new T20.c(T20.c.i, 1, "", 13), new T20.c(T20.c.i, 2, "", 13), new T20.c(T20.c.j, 0, "", 14), new T20.c(T20.c.j, 1, "", 14), new T20.c(T20.c.j, 2, "", 14), new T20.c(T20.c.M, 0, "RUNH", 17), new T20.c(T20.c.z, 1, "KQH", 17), new T20.c(T20.c.y, 2, "", 17), new T20.c(T20.c.B, 0, "RCHRDNH", 18), new T20.c(T20.c.C, 2, "NH[RCH]", 18), new T20.c(T20.c.L, 0, "RSH", 19), new T20.c(T20.c.L, 1, "RSH", 19), new T20.c(T20.c.L, 2, "RSH", 19), new T20.c(T20.c.A, 0, "", 20), new T20.c(T20.c.A, 1, "", 20), new T20.c(T20.c.A, 2, "", 20), new T20.c(T20.c.J, 0, R60.h.X1, 21), new T20.c(T20.c.J, 1, R60.h.X1, 21), new T20.c(T20.c.J, 2, R60.h.X1, 21), new T20.c(T20.c.H, 0, R60.h.X1, 22), new T20.c(T20.c.H, 1, R60.h.X1, 22), new T20.c(T20.c.H, 2, R60.h.X1, 22), new T20.c(T20.c.D, 0, "", 23), new T20.c(T20.c.K, 2, R60.h.X1, 23), new T20.c(T20.c.x, 0, "", 24), new T20.c(T20.c.I, 2, R60.h.X1, 24), new T20.c(T20.c.w, 2, R60.h.X1, 25)};
    }

    public void a(T20.c cVar) {
        this.e[cVar.c()].put(java.lang.Integer.valueOf(cVar.d()), cVar);
    }

    public void b(T20.c cVar, T20.o oVar) {
        a(cVar);
        this.f.put(cVar, oVar);
    }

    public void c() throws S20.G {
        int i = 0;
        while (true) {
            java.util.Map[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            java.util.Collection collectionValues = mapArr[i].values();
            if (!(collectionValues instanceof java.util.List)) {
                collectionValues = new java.util.ArrayList(collectionValues);
            }
            java.util.List list = (java.util.List) collectionValues;
            int i2 = 0;
            while (i2 < list.size()) {
                T20.c cVar = (T20.c) list.get(i2);
                i2++;
                for (int i3 = i2; i3 < list.size(); i3++) {
                    T20.c cVar2 = (T20.c) list.get(i3);
                    if (cVar.f().equals(cVar2.f()) && cVar.e().equals(cVar2.e())) {
                        throw new S20.G("Same layout/name combination: " + cVar.e() + K50.c.r + cVar.f() + " exists twice for context: " + T20.c.R[cVar.c()]);
                    }
                }
            }
            i++;
        }
    }

    public T20.o d(T20.c cVar) {
        return (T20.o) this.f.get(cVar);
    }

    public T20.c e(int i, int i2) throws S20.G {
        return (T20.c) this.e[i2].get(java.lang.Integer.valueOf(i));
    }

    public T20.c f(java.lang.String str, int i) throws S20.G {
        for (T20.c cVar : this.e[i].values()) {
            if (cVar.f().equals(str)) {
                return cVar;
            }
        }
        return null;
    }
}

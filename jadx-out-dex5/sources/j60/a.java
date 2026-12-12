package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {

    /* renamed from: J60.a$a, reason: collision with other inner class name */
    public static class C0040a implements J60.g {
        public final H60.j a;
        public final J60.c b;
        public final J60.d c;

        public C0040a(H60.j jVar, J60.c cVar, J60.d dVar) {
            this.a = jVar;
            this.b = cVar;
            this.c = dVar;
        }

        @Override // J60.g
        public void a(H60.p pVar, int i) {
            if (pVar instanceof H60.j) {
                H60.j jVar = (H60.j) pVar;
                if (this.c.a(this.a, jVar)) {
                    this.b.add(jVar);
                }
            }
        }

        @Override // J60.g
        public void b(H60.p pVar, int i) {
        }
    }

    public static class b implements J60.e {

        @javax.annotation.Nullable
        public H60.j a = null;

        @javax.annotation.Nullable
        public H60.j b = null;
        public final J60.d c;

        public b(J60.d dVar) {
            this.c = dVar;
        }

        @Override // J60.e
        public J60.e.a a(H60.p pVar, int i) {
            if (pVar instanceof H60.j) {
                H60.j jVar = (H60.j) pVar;
                if (this.c.a(this.a, jVar)) {
                    this.b = jVar;
                    return J60.e.a.STOP;
                }
            }
            return J60.e.a.CONTINUE;
        }

        @Override // J60.e
        public J60.e.a b(H60.p pVar, int i) {
            return J60.e.a.CONTINUE;
        }

        @javax.annotation.Nullable
        public H60.j c(H60.j jVar, H60.j jVar2) {
            this.a = jVar;
            this.b = null;
            J60.f.a(this, jVar2);
            return this.b;
        }
    }

    public static J60.c a(J60.d dVar, H60.j jVar) {
        J60.c cVar = new J60.c();
        J60.f.c(new J60.a.C0040a(jVar, cVar, dVar), jVar);
        return cVar;
    }

    @javax.annotation.Nullable
    public static H60.j b(J60.d dVar, H60.j jVar) {
        return new J60.a.b(dVar).c(jVar, jVar);
    }
}

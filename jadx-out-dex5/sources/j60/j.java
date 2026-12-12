package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j extends J60.d {
    public J60.d a;

    public static class a extends J60.j {
        public final J60.a.b b;

        public a(J60.d dVar) {
            this.a = dVar;
            this.b = new J60.a.b(dVar);
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            for (int i = 0; i < jVar2.p(); i++) {
                H60.p pVarO = jVar2.o(i);
                if ((pVarO instanceof H60.j) && this.b.c(jVar2, (H60.j) pVarO) != null) {
                    return true;
                }
            }
            return false;
        }

        public java.lang.String toString() {
            return java.lang.String.format(":has(%s)", this.a);
        }
    }

    public static class b extends J60.j {
        public b(J60.d dVar) {
            this.a = dVar;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarT;
            return (jVar == jVar2 || (jVarT = jVar2.T()) == null || !this.a.a(jVar, jVarT)) ? false : true;
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s > ", this.a);
        }
    }

    public static class c extends J60.j {
        public c(J60.d dVar) {
            this.a = dVar;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            H60.j jVarO2;
            return (jVar == jVar2 || (jVarO2 = jVar2.o2()) == null || !this.a.a(jVar, jVarO2)) ? false : true;
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s + ", this.a);
        }
    }

    public static class d extends J60.j {
        public d(J60.d dVar) {
            this.a = dVar;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return !this.a.a(jVar, jVar2);
        }

        public java.lang.String toString() {
            return java.lang.String.format(":not(%s)", this.a);
        }
    }

    public static class e extends J60.j {
        public e(J60.d dVar) {
            this.a = dVar;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            if (jVar == jVar2) {
                return false;
            }
            for (H60.j jVarT = jVar2.T(); jVarT != null; jVarT = jVarT.T()) {
                if (this.a.a(jVar, jVarT)) {
                    return true;
                }
                if (jVarT == jVar) {
                    break;
                }
            }
            return false;
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s ", this.a);
        }
    }

    public static class f extends J60.j {
        public f(J60.d dVar) {
            this.a = dVar;
        }

        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            if (jVar == jVar2) {
                return false;
            }
            for (H60.j jVarO2 = jVar2.o2(); jVarO2 != null; jVarO2 = jVarO2.o2()) {
                if (this.a.a(jVar, jVarO2)) {
                    return true;
                }
            }
            return false;
        }

        public java.lang.String toString() {
            return java.lang.String.format("%s ~ ", this.a);
        }
    }

    public static class g extends J60.d {
        @Override // J60.d
        public boolean a(H60.j jVar, H60.j jVar2) {
            return jVar == jVar2;
        }
    }
}

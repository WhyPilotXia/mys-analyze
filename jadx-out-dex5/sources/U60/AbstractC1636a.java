package u60;

/* renamed from: u60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1636a extends u60.l {

    /* renamed from: u60.a$a, reason: collision with other inner class name */
    public static class C0176a extends u60.AbstractC1636a {
        public final u60.l c;
        public final u60.l d;

        public C0176a(u60.l lVar, u60.l lVar2) {
            this.c = lVar;
            this.d = lVar2;
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            return new u60.AbstractC1636a.C0176a(this.c.clone(), this.d.clone());
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) throws java.io.IOException {
            return c(c1601g) <= 0;
        }

        @Override // u60.l
        public int c(t60.C1601g c1601g) throws java.io.IOException {
            int iC;
            int iC2 = this.c.c(c1601g);
            if (iC2 == 1 || (iC = this.d.c(c1601g)) == 1) {
                return 1;
            }
            return (iC2 == -1 || iC == -1) ? -1 : 0;
        }

        @Override // u60.l
        public boolean e() {
            return this.c.e() || this.d.e();
        }

        @Override // u60.l
        public java.lang.String toString() {
            return "(" + this.c.toString() + " AND " + this.d.toString() + ")";
        }
    }

    /* renamed from: u60.a$b */
    public static class b extends u60.AbstractC1636a {
        public final u60.l[] c;

        public b(u60.l[] lVarArr) {
            this.c = lVarArr;
        }

        @Override // u60.l
        /* renamed from: a */
        public u60.l clone() {
            int length = this.c.length;
            u60.l[] lVarArr = new u60.l[length];
            for (int i = 0; i < length; i++) {
                lVarArr[i] = this.c[i].clone();
            }
            return new u60.AbstractC1636a.b(lVarArr);
        }

        @Override // u60.l
        public boolean b(t60.C1601g c1601g) throws java.io.IOException {
            return c(c1601g) <= 0;
        }

        @Override // u60.l
        public int c(t60.C1601g c1601g) throws java.io.IOException {
            int i = 0;
            for (u60.l lVar : this.c) {
                int iC = lVar.c(c1601g);
                if (iC == 1) {
                    return 1;
                }
                if (iC == -1) {
                    i = -1;
                }
            }
            return i;
        }

        @Override // u60.l
        public boolean e() {
            for (u60.l lVar : this.c) {
                if (lVar.e()) {
                    return true;
                }
            }
            return false;
        }

        @Override // u60.l
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("(");
            for (int i = 0; i < this.c.length; i++) {
                if (i > 0) {
                    sb.append(" AND ");
                }
                sb.append(this.c[i].toString());
            }
            sb.append(")");
            return sb.toString();
        }
    }

    public static u60.l f(java.util.Collection<u60.l> collection) {
        if (collection.size() < 2) {
            throw new java.lang.IllegalArgumentException(P50.a.d().v);
        }
        int size = collection.size();
        u60.l[] lVarArr = new u60.l[size];
        collection.toArray(lVarArr);
        return size == 2 ? g(lVarArr[0], lVarArr[1]) : new u60.AbstractC1636a.b(lVarArr);
    }

    public static u60.l g(u60.l lVar, u60.l lVar2) {
        u60.l lVar3 = u60.l.a;
        return lVar == lVar3 ? lVar2 : lVar2 == lVar3 ? lVar : new u60.AbstractC1636a.C0176a(lVar, lVar2);
    }

    public static u60.l h(u60.l[] lVarArr) {
        if (lVarArr.length == 2) {
            return g(lVarArr[0], lVarArr[1]);
        }
        if (lVarArr.length < 2) {
            throw new java.lang.IllegalArgumentException(P50.a.d().v);
        }
        u60.l[] lVarArr2 = new u60.l[lVarArr.length];
        java.lang.System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
        return new u60.AbstractC1636a.b(lVarArr2);
    }
}

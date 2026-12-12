package n60;

/* renamed from: n60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1209a extends n60.k {

    /* renamed from: n60.a$a, reason: collision with other inner class name */
    public static class C0148a extends n60.AbstractC1209a {
        public final n60.k f;
        public final n60.k g;
        public final boolean h;

        public C0148a(n60.k kVar, n60.k kVar2) {
            this.f = kVar;
            this.g = kVar2;
            this.h = kVar.d() || kVar2.d();
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return new n60.AbstractC1209a.C0148a(this.f.clone(), this.g.clone());
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException {
            return this.f.b(o, f) && this.g.b(o, f);
        }

        @Override // n60.k
        public boolean d() {
            return this.h;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return "(" + this.f.toString() + " AND " + this.g.toString() + ")";
        }
    }

    /* renamed from: n60.a$b */
    public static class b extends n60.AbstractC1209a {
        public final n60.k[] f;
        public final boolean g;

        public b(n60.k[] kVarArr) {
            this.f = kVarArr;
            boolean zD = false;
            for (n60.k kVar : kVarArr) {
                zD |= kVar.d();
            }
            this.g = zD;
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            int length = this.f.length;
            n60.k[] kVarArr = new n60.k[length];
            for (int i = 0; i < length; i++) {
                kVarArr[i] = this.f[i].clone();
            }
            return new n60.AbstractC1209a.b(kVarArr);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException {
            for (n60.k kVar : this.f) {
                if (!kVar.b(o, f)) {
                    return false;
                }
            }
            return true;
        }

        @Override // n60.k
        public boolean d() {
            return this.g;
        }

        @Override // n60.k
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("(");
            for (int i = 0; i < this.f.length; i++) {
                if (i > 0) {
                    sb.append(" AND ");
                }
                sb.append(this.f[i].toString());
            }
            sb.append(")");
            return sb.toString();
        }
    }

    public static n60.k e(java.util.Collection<n60.k> collection) {
        if (collection.size() < 2) {
            throw new java.lang.IllegalArgumentException(P50.a.d().v);
        }
        int size = collection.size();
        n60.k[] kVarArr = new n60.k[size];
        collection.toArray(kVarArr);
        return size == 2 ? f(kVarArr[0], kVarArr[1]) : new n60.AbstractC1209a.b(kVarArr);
    }

    public static n60.k f(n60.k kVar, n60.k kVar2) {
        n60.k kVar3 = n60.k.a;
        return kVar == kVar3 ? kVar2 : kVar2 == kVar3 ? kVar : new n60.AbstractC1209a.C0148a(kVar, kVar2);
    }

    public static n60.k g(n60.k[] kVarArr) {
        if (kVarArr.length == 2) {
            return f(kVarArr[0], kVarArr[1]);
        }
        if (kVarArr.length < 2) {
            throw new java.lang.IllegalArgumentException(P50.a.d().v);
        }
        n60.k[] kVarArr2 = new n60.k[kVarArr.length];
        java.lang.System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
        return new n60.AbstractC1209a.b(kVarArr2);
    }
}

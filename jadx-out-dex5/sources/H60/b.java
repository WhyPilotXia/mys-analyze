package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b implements java.lang.Iterable<H60.a>, java.lang.Cloneable {
    public static final java.lang.String d = "data-";
    public static final char e = '/';
    public static final int f = 3;
    public static final int g = 2;
    public static final int h = -1;
    public static final java.lang.String i = "";
    public int a = 0;
    public java.lang.String[] b = new java.lang.String[3];
    public java.lang.Object[] c = new java.lang.Object[3];

    public class a implements java.util.Iterator<H60.a> {
        public int a = 0;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public H60.a next() {
            H60.b bVar = H60.b.this;
            java.lang.String[] strArr = bVar.b;
            int i = this.a;
            H60.a aVar = new H60.a(strArr[i], (java.lang.String) bVar.c[i], bVar);
            this.a++;
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < H60.b.this.a) {
                H60.b bVar = H60.b.this;
                if (!bVar.I(bVar.b[this.a])) {
                    break;
                }
                this.a++;
            }
            return this.a < H60.b.this.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            H60.b bVar = H60.b.this;
            int i = this.a - 1;
            this.a = i;
            bVar.P(i);
        }
    }

    /* renamed from: H60.b$b, reason: collision with other inner class name */
    public static class C0026b extends java.util.AbstractMap<java.lang.String, java.lang.String> {
        public final H60.b a;

        /* renamed from: H60.b$b$b, reason: collision with other inner class name */
        public class C0027b extends java.util.AbstractSet<java.util.Map.Entry<java.lang.String, java.lang.String>> {
            public C0027b() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> iterator() {
                return new H60.b.C0026b.a(H60.b.C0026b.this, null);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                while (new H60.b.C0026b.a(H60.b.C0026b.this, null).hasNext()) {
                    i++;
                }
                return i;
            }

            public /* synthetic */ C0027b(H60.b.C0026b c0026b, H60.b.a aVar) {
                this();
            }
        }

        public /* synthetic */ C0026b(H60.b bVar, H60.b.a aVar) {
            this(bVar);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.lang.String put(java.lang.String str, java.lang.String str2) {
            java.lang.String strR = H60.b.r(str);
            java.lang.String strV = this.a.B(strR) ? this.a.v(strR) : null;
            this.a.L(strR, str2);
            return strV;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<java.util.Map.Entry<java.lang.String, java.lang.String>> entrySet() {
            return new H60.b.C0026b.C0027b(this, null);
        }

        /* renamed from: H60.b$b$a */
        public class a implements java.util.Iterator<java.util.Map.Entry<java.lang.String, java.lang.String>> {
            public java.util.Iterator<H60.a> a;
            public H60.a b;

            public a() {
                this.a = H60.b.C0026b.this.a.iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public java.util.Map.Entry<java.lang.String, java.lang.String> next() {
                return new H60.a(this.b.getKey().substring(5), this.b.getValue());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.a.hasNext()) {
                    H60.a next = this.a.next();
                    this.b = next;
                    if (next.l()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                H60.b.C0026b.this.a.R(this.b.getKey());
            }

            public /* synthetic */ a(H60.b.C0026b c0026b, H60.b.a aVar) {
                this();
            }
        }

        public C0026b(H60.b bVar) {
            this.a = bVar;
        }
    }

    public static java.lang.String H(java.lang.String str) {
        return '/' + str;
    }

    public static java.lang.String p(@javax.annotation.Nullable java.lang.Object obj) {
        return obj == null ? "" : (java.lang.String) obj;
    }

    public static java.lang.String r(java.lang.String str) {
        return d + str;
    }

    public boolean A(java.lang.String str) {
        int iG = G(str);
        return (iG == -1 || this.c[iG] == null) ? false : true;
    }

    public boolean B(java.lang.String str) {
        return F(str) != -1;
    }

    public boolean C(java.lang.String str) {
        return G(str) != -1;
    }

    public java.lang.String D() {
        java.lang.StringBuilder sbB = G60.f.b();
        try {
            E(sbB, new H60.f("").g3());
            return G60.f.q(sbB);
        } catch (java.io.IOException e2) {
            throw new E60.d(e2);
        }
    }

    public final void E(java.lang.Appendable appendable, H60.f.a aVar) throws java.io.IOException {
        java.lang.String strD;
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (!I(this.b[i3]) && (strD = H60.a.d(this.b[i3], aVar.q())) != null) {
                H60.a.j(strD, (java.lang.String) this.c[i3], appendable.append(' '), aVar);
            }
        }
    }

    public int F(java.lang.String str) {
        F60.f.m(str);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (str.equals(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final int G(java.lang.String str) {
        F60.f.m(str);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (str.equalsIgnoreCase(this.b[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean I(java.lang.String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    public void J() {
        for (int i2 = 0; i2 < this.a; i2++) {
            java.lang.String[] strArr = this.b;
            strArr[i2] = G60.d.a(strArr[i2]);
        }
    }

    public H60.b K(H60.a aVar) {
        F60.f.m(aVar);
        L(aVar.getKey(), aVar.getValue());
        aVar.c = this;
        return this;
    }

    public H60.b L(java.lang.String str, @javax.annotation.Nullable java.lang.String str2) {
        F60.f.m(str);
        int iF = F(str);
        if (iF != -1) {
            this.c[iF] = str2;
        } else {
            i(str, str2);
        }
        return this;
    }

    public H60.b M(java.lang.String str, boolean z) {
        if (z) {
            N(str, null);
        } else {
            R(str);
        }
        return this;
    }

    public void N(java.lang.String str, @javax.annotation.Nullable java.lang.String str2) {
        int iG = G(str);
        if (iG == -1) {
            i(str, str2);
            return;
        }
        this.c[iG] = str2;
        if (this.b[iG].equals(str)) {
            return;
        }
        this.b[iG] = str;
    }

    public H60.b O(java.lang.String str, java.lang.Object obj) {
        F60.f.m(str);
        if (!I(str)) {
            str = H(str);
        }
        F60.f.m(obj);
        int iF = F(str);
        if (iF != -1) {
            this.c[iF] = obj;
        } else {
            l(str, obj);
        }
        return this;
    }

    public final void P(int i2) {
        F60.f.d(i2 >= this.a);
        int i3 = (this.a - i2) - 1;
        if (i3 > 0) {
            java.lang.String[] strArr = this.b;
            int i4 = i2 + 1;
            java.lang.System.arraycopy(strArr, i4, strArr, i2, i3);
            java.lang.Object[] objArr = this.c;
            java.lang.System.arraycopy(objArr, i4, objArr, i2, i3);
        }
        int i5 = this.a - 1;
        this.a = i5;
        this.b[i5] = null;
        this.c[i5] = null;
    }

    public void R(java.lang.String str) {
        int iF = F(str);
        if (iF != -1) {
            P(iF);
        }
    }

    public void S(java.lang.String str) {
        int iG = G(str);
        if (iG != -1) {
            P(iG);
        }
    }

    public boolean equals(@javax.annotation.Nullable java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        H60.b bVar = (H60.b) obj;
        if (this.a != bVar.a) {
            return false;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            int iF = bVar.F(this.b[i2]);
            if (iF == -1) {
                return false;
            }
            java.lang.Object obj2 = this.c[i2];
            java.lang.Object obj3 = bVar.c[iF];
            if (obj2 == null) {
                if (obj3 != null) {
                    return false;
                }
            } else if (!obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + java.util.Arrays.hashCode(this.b)) * 31) + java.util.Arrays.hashCode(this.c);
    }

    public H60.b i(java.lang.String str, @javax.annotation.Nullable java.lang.String str2) {
        l(str, str2);
        return this;
    }

    public boolean isEmpty() {
        return this.a == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<H60.a> iterator() {
        return new H60.b.a();
    }

    public void k(H60.b bVar) {
        if (bVar.size() == 0) {
            return;
        }
        n(this.a + bVar.a);
        boolean z = this.a != 0;
        java.util.Iterator<H60.a> it = bVar.iterator();
        while (it.hasNext()) {
            H60.a next = it.next();
            if (z) {
                K(next);
            } else {
                i(next.getKey(), next.getValue());
            }
        }
    }

    public final void l(java.lang.String str, @javax.annotation.Nullable java.lang.Object obj) {
        n(this.a + 1);
        java.lang.String[] strArr = this.b;
        int i2 = this.a;
        strArr[i2] = str;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public java.util.List<H60.a> m() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.a);
        for (int i2 = 0; i2 < this.a; i2++) {
            if (!I(this.b[i2])) {
                arrayList.add(new H60.a(this.b[i2], (java.lang.String) this.c[i2], this));
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public final void n(int i2) {
        F60.f.f(i2 >= this.a);
        java.lang.String[] strArr = this.b;
        int length = strArr.length;
        if (length >= i2) {
            return;
        }
        int i3 = length >= 3 ? this.a * 2 : 3;
        if (i2 <= i3) {
            i2 = i3;
        }
        this.b = (java.lang.String[]) java.util.Arrays.copyOf(strArr, i2);
        this.c = java.util.Arrays.copyOf(this.c, i2);
    }

    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public H60.b clone() {
        try {
            H60.b bVar = (H60.b) super.clone();
            bVar.a = this.a;
            bVar.b = (java.lang.String[]) java.util.Arrays.copyOf(this.b, this.a);
            bVar.c = java.util.Arrays.copyOf(this.c, this.a);
            return bVar;
        } catch (java.lang.CloneNotSupportedException e2) {
            throw new java.lang.RuntimeException(e2);
        }
    }

    public int size() {
        return this.a;
    }

    public java.util.Map<java.lang.String, java.lang.String> t() {
        return new H60.b.C0026b(this, null);
    }

    public java.lang.String toString() {
        return D();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int u(org.jsoup.parser.f fVar) {
        java.lang.String str;
        int i2 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zE = fVar.e();
        int i3 = 0;
        while (i2 < this.b.length) {
            int i4 = i2 + 1;
            int i5 = i4;
            while (true) {
                java.lang.String[] strArr = this.b;
                if (i5 >= strArr.length || (str = strArr[i5]) == null) {
                    break;
                }
                if (!zE || !strArr[i2].equals(str)) {
                    if (!zE) {
                        java.lang.String[] strArr2 = this.b;
                        if (strArr2[i2].equalsIgnoreCase(strArr2[i5])) {
                            i3++;
                            P(i5);
                            i5--;
                        }
                    }
                }
                i5++;
            }
            i2 = i4;
        }
        return i3;
    }

    public java.lang.String v(java.lang.String str) {
        int iF = F(str);
        return iF == -1 ? "" : p(this.c[iF]);
    }

    public java.lang.String w(java.lang.String str) {
        int iG = G(str);
        return iG == -1 ? "" : p(this.c[iG]);
    }

    @javax.annotation.Nullable
    public java.lang.Object y(java.lang.String str) {
        F60.f.m(str);
        if (!I(str)) {
            str = H(str);
        }
        int iG = G(str);
        if (iG == -1) {
            return null;
        }
        return this.c[iG];
    }

    public boolean z(java.lang.String str) {
        int iF = F(str);
        return (iF == -1 || this.c[iF] == null) ? false : true;
    }
}

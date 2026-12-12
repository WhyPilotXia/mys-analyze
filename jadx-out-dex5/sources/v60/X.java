package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class X extends java.util.AbstractMap<java.lang.String, e60.InterfaceC0783b0> {
    public final java.lang.String a;
    public v60.V<e60.InterfaceC0783b0> b;
    public v60.V<e60.InterfaceC0783b0> c;
    public v60.V<e60.InterfaceC0783b0> d;
    public int e;
    public boolean f;
    public java.util.Set<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> g;

    public class a extends java.util.AbstractSet<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            v60.X.this.b = v60.V.m();
            v60.X.this.c = v60.V.m();
            v60.X.this.d = v60.V.m();
            v60.X x = v60.X.this;
            x.e = 0;
            x.f = true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            v60.X x = v60.X.this;
            return x.f ? x.e == 0 : !iterator().hasNext();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> iterator() {
            return v60.X.this.new c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            v60.X x = v60.X.this;
            if (!x.f) {
                x.e = 0;
                java.util.Iterator<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> it = x.entrySet().iterator();
                while (it.hasNext()) {
                    v60.X.this.e++;
                    it.next();
                }
                v60.X.this.f = true;
            }
            return v60.X.this.e;
        }
    }

    public class b implements java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> {
        public e60.InterfaceC0783b0 a;

        public b(e60.InterfaceC0783b0 interfaceC0783b0) {
            this.a = interfaceC0783b0;
        }

        @Override // java.util.Map.Entry
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.String getKey() {
            return v60.X.this.h(this.a);
        }

        @Override // java.util.Map.Entry
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e60.InterfaceC0783b0 getValue() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public e60.InterfaceC0783b0 setValue(e60.InterfaceC0783b0 interfaceC0783b0) {
            e60.InterfaceC0783b0 interfaceC0783b0Put = v60.X.this.put(getKey(), interfaceC0783b0);
            this.a = interfaceC0783b0;
            return interfaceC0783b0Put;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (!(key instanceof java.lang.String) || !(value instanceof e60.InterfaceC0783b0)) {
                return false;
            }
            e60.InterfaceC0783b0 interfaceC0783b0 = (e60.InterfaceC0783b0) value;
            if (!interfaceC0783b0.getName().equals(this.a.getName())) {
                return false;
            }
            e60.M mA = interfaceC0783b0.a();
            e60.M mA2 = this.a.a();
            return (mA == null || mA2 == null || !e60.AbstractC0782b.C(mA, mA2)) ? false : true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode();
        }

        public java.lang.String toString() {
            return this.a.toString();
        }
    }

    public class c implements java.util.Iterator<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> {
        public int a;
        public int b;
        public int c;
        public java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> d;

        public c() {
            if (v60.X.this.a.length() > 0) {
                this.a = -(v60.X.this.b.n(v60.X.this.a) + 1);
                this.b = -(v60.X.this.c.n(v60.X.this.a) + 1);
                this.c = -(v60.X.this.d.n(v60.X.this.a) + 1);
            }
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> entry = this.d;
            this.d = b();
            return entry;
        }

        public java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0> b() {
            if (this.a < v60.X.this.b.size() && this.b < v60.X.this.c.size()) {
                e60.InterfaceC0783b0 interfaceC0783b0P = v60.X.this.b.p(this.a);
                e60.InterfaceC0783b0 interfaceC0783b0P2 = v60.X.this.c.p(this.b);
                int iB = e60.C0785c0.b(interfaceC0783b0P, interfaceC0783b0P2);
                if (iB < 0) {
                    this.a++;
                    return d(interfaceC0783b0P);
                }
                if (iB == 0) {
                    this.a++;
                }
                this.b++;
                return d(c(interfaceC0783b0P2));
            }
            if (this.b < v60.X.this.c.size()) {
                v60.V<e60.InterfaceC0783b0> v = v60.X.this.c;
                int i = this.b;
                this.b = i + 1;
                return d(c(v.p(i)));
            }
            if (this.a >= v60.X.this.b.size()) {
                return null;
            }
            v60.V<e60.InterfaceC0783b0> v2 = v60.X.this.b;
            int i2 = this.a;
            this.a = i2 + 1;
            return d(v2.p(i2));
        }

        public final e60.InterfaceC0783b0 c(e60.InterfaceC0783b0 interfaceC0783b0) {
            if (this.c < v60.X.this.d.size()) {
                e60.InterfaceC0783b0 interfaceC0783b0P = v60.X.this.d.p(this.c);
                int iB = e60.C0785c0.b(interfaceC0783b0, interfaceC0783b0P);
                if (iB == 0) {
                    this.c++;
                    return interfaceC0783b0P;
                }
                if (iB > 0) {
                    throw new java.lang.IllegalStateException();
                }
            }
            return interfaceC0783b0;
        }

        public final v60.X.b d(e60.InterfaceC0783b0 interfaceC0783b0) {
            if (interfaceC0783b0.getName().startsWith(v60.X.this.a)) {
                return v60.X.this.new b(interfaceC0783b0);
            }
            this.a = v60.X.this.b.size();
            this.b = v60.X.this.c.size();
            this.c = v60.X.this.d.size();
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.d == null) {
                this.d = b();
            }
            return this.d != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public X() {
        this.a = "";
        this.b = v60.V.m();
        this.c = v60.V.m();
        this.d = v60.V.m();
    }

    public static /* synthetic */ v60.X e(v60.V v) {
        return new v60.X("", v, v60.V.m(), v60.V.m());
    }

    public static java.util.stream.Collector<e60.InterfaceC0783b0, ?, v60.X> i(java.util.function.BinaryOperator<e60.InterfaceC0783b0> binaryOperator) {
        return java.util.stream.Collectors.collectingAndThen(v60.V.z(binaryOperator), new java.util.function.Function() { // from class: v60.W
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return v60.X.e((v60.V) obj);
            }
        });
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 get(java.lang.Object obj) {
        java.lang.String strJ = j((java.lang.String) obj);
        e60.InterfaceC0783b0 interfaceC0783b0Q = this.d.q(strJ);
        if (interfaceC0783b0Q == null) {
            interfaceC0783b0Q = this.c.q(strJ);
        }
        return interfaceC0783b0Q == null ? this.b.q(strJ) : interfaceC0783b0Q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<java.lang.String, e60.InterfaceC0783b0>> entrySet() {
        if (this.g == null) {
            this.g = new v60.X.a();
        }
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 put(java.lang.String str, e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String strJ = j(str);
        if (!strJ.equals(interfaceC0783b0.getName())) {
            throw new java.lang.IllegalArgumentException();
        }
        if (!this.d.isEmpty()) {
            java.util.Iterator<e60.InterfaceC0783b0> it = this.d.iterator();
            while (it.hasNext()) {
                this.c = this.c.v(it.next());
            }
            this.d = v60.V.m();
        }
        int iN = this.c.n(strJ);
        if (iN >= 0) {
            e60.InterfaceC0783b0 interfaceC0783b0Q = this.c.q(strJ);
            this.c = this.c.y(iN, interfaceC0783b0);
            return interfaceC0783b0Q;
        }
        e60.InterfaceC0783b0 interfaceC0783b02 = get(str);
        this.c = this.c.h(iN, interfaceC0783b0);
        this.f = false;
        return interfaceC0783b02;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 remove(java.lang.Object obj) {
        e60.InterfaceC0783b0 interfaceC0783b0Q;
        java.lang.String strJ = j((java.lang.String) obj);
        int iN = this.b.n(strJ);
        if (iN >= 0) {
            interfaceC0783b0Q = this.b.q(strJ);
            this.b = this.b.w(iN);
            this.f = false;
        } else {
            interfaceC0783b0Q = null;
        }
        int iN2 = this.c.n(strJ);
        if (iN2 >= 0) {
            interfaceC0783b0Q = this.c.q(strJ);
            this.c = this.c.w(iN2);
            this.f = false;
        }
        int iN3 = this.d.n(strJ);
        if (iN3 < 0) {
            return interfaceC0783b0Q;
        }
        e60.InterfaceC0783b0 interfaceC0783b0Q2 = this.d.q(strJ);
        this.d = this.d.w(iN3);
        this.f = false;
        return interfaceC0783b0Q2;
    }

    public java.lang.String h(e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String name = interfaceC0783b0.getName();
        return this.a.length() > 0 ? name.substring(this.a.length()) : name;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    public final java.lang.String j(java.lang.String str) {
        if (this.a.length() <= 0) {
            return str;
        }
        return java.lang.String.valueOf(this.a) + str;
    }

    @Override // java.util.AbstractMap
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        boolean z = true;
        for (e60.InterfaceC0783b0 interfaceC0783b0 : values()) {
            if (z) {
                z = false;
            } else {
                sb.append(org.slf4j.helpers.c.f);
            }
            sb.append(interfaceC0783b0);
        }
        sb.append(']');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X(java.lang.String str, v60.V<? extends e60.InterfaceC0783b0> v, v60.V<? extends e60.InterfaceC0783b0> v2, v60.V<? extends e60.InterfaceC0783b0> v3) {
        this.a = str;
        this.b = v;
        this.c = v2;
        this.d = v3;
    }
}

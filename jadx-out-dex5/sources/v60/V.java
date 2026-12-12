package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class V<T extends e60.InterfaceC0783b0> implements java.lang.Iterable<e60.InterfaceC0783b0> {
    public static final v60.V<e60.InterfaceC0783b0> c = new v60.V<>(new e60.InterfaceC0783b0[0], 0);
    public final e60.InterfaceC0783b0[] a;
    public final int b;

    public class a implements java.util.Iterator<e60.InterfaceC0783b0> {
        public int a;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e60.InterfaceC0783b0 next() {
            int i = this.a;
            v60.V v = v60.V.this;
            if (i >= v.b) {
                throw new java.util.NoSuchElementException();
            }
            e60.InterfaceC0783b0[] interfaceC0783b0Arr = v.a;
            this.a = i + 1;
            return interfaceC0783b0Arr[i];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < v60.V.this.b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static class b<T extends e60.InterfaceC0783b0> {
        public e60.InterfaceC0783b0[] a;
        public int b;

        public b() {
            this(16);
        }

        public void a(T t) {
            e60.InterfaceC0783b0[] interfaceC0783b0Arr = this.a;
            int length = interfaceC0783b0Arr.length;
            int i = this.b;
            if (length == i) {
                e60.InterfaceC0783b0[] interfaceC0783b0Arr2 = new e60.InterfaceC0783b0[i * 2];
                java.lang.System.arraycopy(interfaceC0783b0Arr, 0, interfaceC0783b0Arr2, 0, i);
                this.a = interfaceC0783b0Arr2;
            }
            e60.InterfaceC0783b0[] interfaceC0783b0Arr3 = this.a;
            int i2 = this.b;
            this.b = i2 + 1;
            interfaceC0783b0Arr3[i2] = t;
        }

        public void b(v60.V.b bVar) {
            c(bVar.a, 0, bVar.b);
        }

        public void c(e60.InterfaceC0783b0[] interfaceC0783b0Arr, int i, int i2) {
            int length = this.a.length;
            int i3 = this.b;
            if (length < i3 + i2) {
                e60.InterfaceC0783b0[] interfaceC0783b0Arr2 = new e60.InterfaceC0783b0[java.lang.Math.max(i3 * 2, i3 + i2)];
                java.lang.System.arraycopy(this.a, 0, interfaceC0783b0Arr2, 0, this.b);
                this.a = interfaceC0783b0Arr2;
            }
            java.lang.System.arraycopy(interfaceC0783b0Arr, i, this.a, this.b, i2);
            this.b += i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void d(java.util.function.BinaryOperator<T> binaryOperator) {
            if (this.b == 0) {
                return;
            }
            int i = 0;
            for (int i2 = 1; i2 < this.b; i2++) {
                e60.C0785c0 c0785c0 = e60.C0785c0.a;
                e60.InterfaceC0783b0[] interfaceC0783b0Arr = this.a;
                if (c0785c0.compare(interfaceC0783b0Arr[i], interfaceC0783b0Arr[i2]) == 0) {
                    e60.InterfaceC0783b0[] interfaceC0783b0Arr2 = this.a;
                    interfaceC0783b0Arr2[i] = (e60.InterfaceC0783b0) binaryOperator.apply(interfaceC0783b0Arr2[i], interfaceC0783b0Arr2[i2]);
                } else {
                    e60.InterfaceC0783b0[] interfaceC0783b0Arr3 = this.a;
                    i++;
                    interfaceC0783b0Arr3[i] = interfaceC0783b0Arr3[i2];
                }
            }
            int i3 = i + 1;
            this.b = i3;
            e60.InterfaceC0783b0[] interfaceC0783b0Arr4 = this.a;
            java.util.Arrays.fill(interfaceC0783b0Arr4, i3, interfaceC0783b0Arr4.length, (java.lang.Object) null);
        }

        public T e(int i) {
            return (T) this.a[i];
        }

        public void f(int i) {
            e60.InterfaceC0783b0[] interfaceC0783b0Arr = this.a;
            int i2 = i + 1;
            java.lang.System.arraycopy(interfaceC0783b0Arr, i2, interfaceC0783b0Arr, i, this.b - i2);
            this.b--;
        }

        public void g(int i, T t) {
            this.a[i] = t;
        }

        public int h() {
            return this.b;
        }

        public void i() {
            java.util.Arrays.sort(this.a, 0, this.b, e60.C0785c0.a);
        }

        public v60.V<T> j() {
            return new v60.V<>(this.a, this.b);
        }

        public java.lang.String toString() {
            return j().toString();
        }

        public b(int i) {
            this.a = new e60.InterfaceC0783b0[java.lang.Math.max(i, 16)];
        }
    }

    public V(e60.InterfaceC0783b0[] interfaceC0783b0Arr, int i) {
        this.a = interfaceC0783b0Arr;
        this.b = i;
    }

    public static <T extends e60.InterfaceC0783b0> v60.V<T> m() {
        return (v60.V<T>) c;
    }

    public static /* synthetic */ v60.V.b r() {
        return new v60.V.b();
    }

    public static /* synthetic */ v60.V.b t(v60.V.b bVar, v60.V.b bVar2) {
        v60.V.b bVar3 = new v60.V.b();
        bVar3.b(bVar);
        bVar3.b(bVar2);
        return bVar3;
    }

    public static /* synthetic */ v60.V u(java.util.function.BinaryOperator binaryOperator, v60.V.b bVar) {
        if (binaryOperator != null) {
            bVar.i();
            bVar.d(binaryOperator);
        }
        return bVar.j();
    }

    public static <T extends e60.InterfaceC0783b0> java.util.stream.Collector<T, ?, v60.V<T>> z(@A50.b final java.util.function.BinaryOperator<T> binaryOperator) {
        return java.util.stream.Collector.of(new java.util.function.Supplier() { // from class: v60.Q
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return v60.V.r();
            }
        }, new java.util.function.BiConsumer() { // from class: v60.S
            @Override // java.util.function.BiConsumer
            public final void accept(java.lang.Object obj, java.lang.Object obj2) {
                ((v60.V.b) obj).a((e60.InterfaceC0783b0) obj2);
            }
        }, new java.util.function.BinaryOperator() { // from class: v60.T
            @Override // java.util.function.BiFunction
            public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                return v60.V.t((v60.V.b) obj, (v60.V.b) obj2);
            }
        }, new java.util.function.Function() { // from class: v60.U
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return v60.V.u(binaryOperator, (v60.V.b) obj);
            }
        }, new java.util.stream.Collector.Characteristics[0]);
    }

    public final v60.V<T> h(int i, T t) {
        if (i < 0) {
            i = -(i + 1);
        }
        e60.InterfaceC0783b0[] interfaceC0783b0Arr = new e60.InterfaceC0783b0[this.b + 1];
        if (i > 0) {
            java.lang.System.arraycopy(this.a, 0, interfaceC0783b0Arr, 0, i);
        }
        interfaceC0783b0Arr[i] = t;
        int i2 = this.b;
        if (i < i2) {
            java.lang.System.arraycopy(this.a, i, interfaceC0783b0Arr, i + 1, i2 - i);
        }
        return new v60.V<>(interfaceC0783b0Arr, this.b + 1);
    }

    public final java.util.List<e60.InterfaceC0783b0> i() {
        return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.a).subList(0, this.b));
    }

    public final boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<e60.InterfaceC0783b0> iterator() {
        return new v60.V.a();
    }

    public final boolean k(java.lang.String str) {
        return n(str) >= 0;
    }

    public final v60.V.b<T> l(int i) {
        v60.V.b<T> bVar = new v60.V.b<>(java.lang.Math.max(16, i));
        bVar.c(this.a, 0, i);
        return bVar;
    }

    public final int n(java.lang.String str) {
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        int i2 = 0;
        do {
            int i3 = (i2 + i) >>> 1;
            int iC = e60.C0785c0.c(this.a[i3], str);
            if (iC < 0) {
                i2 = i3 + 1;
            } else {
                if (iC == 0) {
                    return i3;
                }
                i = i3;
            }
        } while (i2 < i);
        return -(i2 + 1);
    }

    public final T p(int i) {
        return (T) this.a[i];
    }

    public final T q(java.lang.String str) {
        int iN = n(str);
        if (iN >= 0) {
            return (T) p(iN);
        }
        return null;
    }

    public final int size() {
        return this.b;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        if (this.b > 0) {
            sb.append(this.a[0]);
            for (int i = 1; i < this.b; i++) {
                sb.append(org.slf4j.helpers.c.f);
                sb.append(this.a[i]);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    public final v60.V<T> v(T t) {
        int iN = n(t.getName());
        return iN >= 0 ? y(iN, t) : h(iN, t);
    }

    public final v60.V<T> w(int i) {
        int i2 = this.b;
        if (i2 == 1) {
            return m();
        }
        e60.InterfaceC0783b0[] interfaceC0783b0Arr = new e60.InterfaceC0783b0[i2 - 1];
        if (i > 0) {
            java.lang.System.arraycopy(this.a, 0, interfaceC0783b0Arr, 0, i);
        }
        int i3 = i + 1;
        int i4 = this.b;
        if (i3 < i4) {
            java.lang.System.arraycopy(this.a, i3, interfaceC0783b0Arr, i, i4 - i3);
        }
        return new v60.V<>(interfaceC0783b0Arr, this.b - 1);
    }

    public final v60.V<T> y(int i, T t) {
        int i2 = this.b;
        e60.InterfaceC0783b0[] interfaceC0783b0Arr = new e60.InterfaceC0783b0[i2];
        java.lang.System.arraycopy(this.a, 0, interfaceC0783b0Arr, 0, i2);
        interfaceC0783b0Arr[i] = t;
        return new v60.V<>(interfaceC0783b0Arr, this.b);
    }

    public V(v60.V<T> v) {
        this.a = v.a;
        this.b = v.b;
    }
}

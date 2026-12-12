package h60;

/* renamed from: h60.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0996h<S extends F50.t> implements java.lang.Iterable<h60.C0991c> {
    public static final h60.C0991c.a[] d = h60.C0991c.a.valuesCustom();
    public final java.util.List<S> a;
    public final v60.B b = new v60.B();
    public boolean c = false;

    /* renamed from: h60.h$a */
    public class a implements java.util.Iterator<h60.C0991c> {
        public int a;

        public a() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h60.C0991c next() {
            h60.C0991c.a[] aVarArr = h60.C0996h.d;
            v60.B b = h60.C0996h.this.b;
            int i = this.a;
            this.a = i + 1;
            h60.C0991c.a aVar = aVarArr[b.e(i)];
            v60.B b2 = h60.C0996h.this.b;
            int i2 = this.a;
            this.a = i2 + 1;
            int iE = b2.e(i2);
            v60.B b3 = h60.C0996h.this.b;
            int i3 = this.a;
            this.a = i3 + 1;
            int iE2 = b3.e(i3);
            v60.B b4 = h60.C0996h.this.b;
            int i4 = this.a;
            this.a = i4 + 1;
            return new h60.C0991c(iE, iE2, b4.e(i4), aVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < h60.C0996h.this.b.h();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public C0996h(java.util.List<S> list) {
        this.a = list;
    }

    public void c(int i, int i2, int i3, h60.C0991c.a aVar) {
        this.b.a(aVar.ordinal());
        this.b.a(i);
        this.b.a(i2);
        this.b.a(i3);
        if (aVar != h60.C0991c.a.NO_CONFLICT) {
            this.c = true;
        }
    }

    public boolean d() {
        return this.c;
    }

    public java.util.List<S> g() {
        return this.a;
    }

    public void h(boolean z) {
        this.c = z;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<h60.C0991c> iterator() {
        return new h60.C0996h.a();
    }
}

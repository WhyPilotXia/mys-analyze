package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends java.util.AbstractSet<m60.H> {
    public int a;
    public final java.util.List<m60.H> b;

    public class a implements java.util.Iterator<m60.H> {
        public m60.H a;
        public final /* synthetic */ java.util.Iterator c;

        public a(java.util.Iterator it) {
            this.c = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m60.H next() {
            m60.H h = (m60.H) this.c.next();
            this.a = h;
            return h;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            m60.I.this.a &= ~this.a.c;
            this.c.remove();
        }
    }

    public I() {
        this.b = new java.util.ArrayList();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(m60.H h) {
        int i = this.a;
        int i2 = h.c;
        int i3 = 0;
        if ((i & i2) != 0) {
            return false;
        }
        this.a = i | i2;
        while (i3 < this.b.size() && this.b.get(i3).c < h.c) {
            i3++;
        }
        this.b.add(i3, h);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object obj) {
        if (obj instanceof m60.H) {
            if ((((m60.H) obj).c & this.a) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(java.util.Collection<?> collection) {
        if (!(collection instanceof m60.I)) {
            return super.containsAll(collection);
        }
        int i = ((m60.I) collection).a;
        return (this.a & i) == i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<m60.H> iterator() {
        return new m60.I.a(this.b.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object obj) {
        m60.H h = (m60.H) obj;
        int i = this.a;
        int i2 = h.c;
        if ((i & i2) == 0) {
            return false;
        }
        this.a = i & (~i2);
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            if (this.b.get(i3).c == h.c) {
                this.b.remove(i3);
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.b.size();
    }

    public I(m60.I i) {
        this.a = i.a;
        this.b = new java.util.ArrayList(i.b);
    }

    public I(java.util.Collection<m60.H> collection) {
        this();
        addAll(collection);
    }
}

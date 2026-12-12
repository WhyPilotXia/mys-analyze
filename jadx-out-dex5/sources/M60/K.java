package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K<E extends m60.J> extends java.util.AbstractList<E> {
    public static final int c = 8;
    public static final int d = 256;
    public m60.K.a a = new m60.K.a(0);
    public int b = 0;

    public static class a {
        public final java.lang.Object[] a = new java.lang.Object[256];
        public final int b;

        public a(int i) {
            this.b = i;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i, E e) {
        if (i != this.b) {
            throw new java.lang.UnsupportedOperationException(java.text.MessageFormat.format(P50.a.d().pd, java.lang.Integer.valueOf(i)));
        }
        set(i, e);
        this.b++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.a = new m60.K.a(0);
        this.b = 0;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public E get(int i) {
        m60.K.a aVar = this.a;
        if ((i >> aVar.b) >= 1024) {
            return null;
        }
        while (aVar != null) {
            int i2 = aVar.b;
            if (i2 <= 0) {
                break;
            }
            int i3 = i >> i2;
            i -= i3 << i2;
            aVar = (m60.K.a) aVar.a[i3];
        }
        if (aVar != null) {
            return (E) aVar.a[i];
        }
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public E set(int i, E e) {
        m60.K.a aVar = this.a;
        while (true) {
            int i2 = aVar.b;
            if ((i >> i2) < 256) {
                break;
            }
            aVar = new m60.K.a(i2 + 8);
            aVar.a[0] = this.a;
            this.a = aVar;
        }
        while (true) {
            int i3 = aVar.b;
            if (i3 <= 0) {
                java.lang.Object[] objArr = aVar.a;
                java.lang.Object obj = objArr[i];
                objArr[i] = e;
                return (E) obj;
            }
            int i4 = i >> i3;
            i -= i4 << i3;
            java.lang.Object[] objArr2 = aVar.a;
            if (objArr2[i4] == null) {
                objArr2[i4] = new m60.K.a(i3 - 8);
            }
            aVar = (m60.K.a) aVar.a[i4];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b;
    }
}

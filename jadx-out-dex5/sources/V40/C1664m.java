package v40;

@Q30.c
/* renamed from: v40.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1664m implements P30.InterfaceC0309i {
    public final java.util.List<P30.InterfaceC0306f> a;
    public int b;
    public int c;
    public java.lang.String d;

    public C1664m(java.util.List<P30.InterfaceC0306f> list, java.lang.String str) {
        if (list == null) {
            throw new java.lang.IllegalArgumentException("Header list must not be null.");
        }
        this.a = list;
        this.d = str;
        this.b = b(-1);
        this.c = -1;
    }

    public boolean a(int i) {
        if (this.d == null) {
            return true;
        }
        return this.d.equalsIgnoreCase(this.a.get(i).getName());
    }

    @Override // P30.InterfaceC0309i
    public P30.InterfaceC0306f a0() throws java.util.NoSuchElementException {
        int i = this.b;
        if (i < 0) {
            throw new java.util.NoSuchElementException("Iteration already finished.");
        }
        this.c = i;
        this.b = b(i);
        return this.a.get(i);
    }

    public int b(int i) {
        if (i < -1) {
            return -1;
        }
        int size = this.a.size() - 1;
        boolean zA = false;
        while (!zA && i < size) {
            i++;
            zA = a(i);
        }
        if (zA) {
            return i;
        }
        return -1;
    }

    @Override // P30.InterfaceC0309i, java.util.Iterator
    public boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() throws java.util.NoSuchElementException {
        return a0();
    }

    @Override // java.util.Iterator
    public void remove() throws java.lang.UnsupportedOperationException {
        int i = this.c;
        if (i < 0) {
            throw new java.lang.IllegalStateException("No header to remove.");
        }
        this.a.remove(i);
        this.c = -1;
        this.b--;
    }
}

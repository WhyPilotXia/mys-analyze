package v40;

@Q30.c
/* renamed from: v40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1656e implements P30.InterfaceC0309i {
    public final P30.InterfaceC0306f[] a;
    public int b;
    public java.lang.String c;

    public C1656e(P30.InterfaceC0306f[] interfaceC0306fArr, java.lang.String str) {
        if (interfaceC0306fArr == null) {
            throw new java.lang.IllegalArgumentException("Header array must not be null.");
        }
        this.a = interfaceC0306fArr;
        this.c = str;
        this.b = b(-1);
    }

    public boolean a(int i) {
        java.lang.String str = this.c;
        return str == null || str.equalsIgnoreCase(this.a[i].getName());
    }

    @Override // P30.InterfaceC0309i
    public P30.InterfaceC0306f a0() throws java.util.NoSuchElementException {
        int i = this.b;
        if (i < 0) {
            throw new java.util.NoSuchElementException("Iteration already finished.");
        }
        this.b = b(i);
        return this.a[i];
    }

    public int b(int i) {
        if (i < -1) {
            return -1;
        }
        int length = this.a.length - 1;
        boolean zA = false;
        while (!zA && i < length) {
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
        throw new java.lang.UnsupportedOperationException("Removing headers is not supported.");
    }
}

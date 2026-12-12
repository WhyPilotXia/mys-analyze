package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y<E> implements java.util.Iterator<E> {
    public E a;
    public final java.lang.Class<E> b;
    public final java.util.Iterator<E> c;

    public y(java.lang.Class<E> cls) {
        this(cls, java.lang.ClassLoader.getSystemClassLoader());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.a == null) {
            try {
            } catch (java.util.ServiceConfigurationError e) {
                if (!(e.getCause() instanceof java.lang.SecurityException)) {
                    throw e;
                }
            }
            if (!this.c.hasNext()) {
                return false;
            }
            this.a = this.c.next();
        }
        return true;
    }

    @Override // java.util.Iterator
    public E next() {
        if (hasNext()) {
            E e = this.a;
            this.a = null;
            return e;
        }
        throw new java.util.NoSuchElementException("No more elements for service " + this.b.getName());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException("service=" + this.b.getName());
    }

    public y(java.lang.Class<E> cls, java.lang.ClassLoader classLoader) {
        this.b = cls;
        this.c = java.util.ServiceLoader.load(cls, classLoader).iterator();
    }
}

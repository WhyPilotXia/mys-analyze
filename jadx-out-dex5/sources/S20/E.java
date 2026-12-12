package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class E {
    public static final int A = 8192;
    public final java.beans.PropertyChangeSupport y = new java.beans.PropertyChangeSupport(this);
    public final java.util.SortedMap<java.lang.String, java.lang.String> z = new java.util.TreeMap();

    public void a(java.beans.PropertyChangeListener propertyChangeListener) {
        this.y.removePropertyChangeListener(propertyChangeListener);
    }

    public void b(java.beans.PropertyChangeListener propertyChangeListener) {
        this.y.addPropertyChangeListener(propertyChangeListener);
    }

    public java.util.SortedMap<java.lang.String, java.lang.String> c() {
        return this.z;
    }

    public void h(double d) {
        i(W20.a.c.o, null, java.lang.String.valueOf((int) (d * 100.0d)));
    }

    public void i(java.lang.String str, java.lang.Object obj, java.lang.Object obj2) {
        this.y.firePropertyChange(str, obj, obj2);
    }
}

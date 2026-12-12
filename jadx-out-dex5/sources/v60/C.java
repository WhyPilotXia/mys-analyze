package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C<K, V> extends java.util.LinkedHashMap<K, V> {
    public static final long b = 4329609127403759486L;
    public final int a;

    public C(int i, int i2) {
        super(i, 0.75f, true);
        this.a = i2;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(java.util.Map.Entry<K, V> entry) {
        return size() > this.a;
    }
}

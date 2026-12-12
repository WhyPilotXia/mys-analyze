package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t {
    public static <T> boolean a(java.util.Collection<T> collection, java.util.Iterator<? extends T> it) {
        java.util.Objects.requireNonNull(collection);
        java.util.Objects.requireNonNull(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }
}

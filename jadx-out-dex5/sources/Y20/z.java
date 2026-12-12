package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z {
    @java.lang.SafeVarargs
    public static <E> java.util.HashSet<E> a(E... eArr) {
        java.util.HashSet<E> hashSet = new java.util.HashSet<>(eArr.length);
        java.util.Collections.addAll(hashSet, eArr);
        return hashSet;
    }
}

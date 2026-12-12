package x50;

/* renamed from: x50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final /* synthetic */ class C1867c {
    public static /* synthetic */ java.util.Set a(java.lang.Object[] objArr) {
        java.util.HashSet hashSet = new java.util.HashSet(objArr.length);
        for (java.lang.Object obj : objArr) {
            java.util.Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new java.lang.IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return java.util.Collections.unmodifiableSet(hashSet);
    }
}

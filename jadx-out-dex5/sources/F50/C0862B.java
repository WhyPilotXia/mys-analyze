package f50;

@Lw.m
/* renamed from: f50.B, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0862B {
    public static <T> java.util.List<T> a(java.util.Collection<? extends java.util.Collection<T>> input) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<? extends java.util.Collection<T>> it = input.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next());
        }
        return arrayList;
    }

    public static int[] b(java.util.Collection<java.lang.Integer> collection) {
        int[] iArr = new int[collection.size()];
        java.util.Iterator<java.lang.Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    public static <T> java.util.List<T> c(java.util.Collection<java.lang.ref.WeakReference<T>> weakRefs) {
        java.util.ArrayList arrayList = new java.util.ArrayList(weakRefs.size());
        java.util.Iterator<java.lang.ref.WeakReference<T>> it = weakRefs.iterator();
        while (it.hasNext()) {
            T t = it.next().get();
            if (t == null) {
                it.remove();
            } else {
                arrayList.add(t);
            }
        }
        return arrayList;
    }
}

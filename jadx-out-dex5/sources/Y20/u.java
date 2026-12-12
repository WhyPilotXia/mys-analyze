package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u {
    public static <E> java.util.ArrayList<E> a() {
        return new java.util.ArrayList<>();
    }

    public static <E> java.util.ArrayList<E> b(java.util.Iterator<? extends E> it) {
        java.util.ArrayList<E> arrayListA = a();
        Y20.t.a(arrayListA, it);
        return arrayListA;
    }
}

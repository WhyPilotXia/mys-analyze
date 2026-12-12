package As;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.l
    public static final As.e a = new As.e();

    @D60.l
    public static final java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> b = new java.util.HashMap<>();
    public static final int c = 8;

    public final void a(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "pageHash");
        java.util.ArrayList<java.lang.String> arrayList = b.get(str);
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> b(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "pageHash");
        java.util.ArrayList<java.lang.String> arrayList = b.get(str);
        return arrayList == null ? new java.util.ArrayList<>() : arrayList;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> c() {
        return b;
    }

    public final boolean d(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "pageHash");
        kotlin.jvm.internal.K.p(str2, "messageName");
        java.util.ArrayList<java.lang.String> arrayList = b.get(str);
        if (arrayList != null) {
            return arrayList.contains(str2);
        }
        return false;
    }

    public final void e(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "pageHash");
        kotlin.jvm.internal.K.p(str2, "messageName");
        java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> map = b;
        java.util.ArrayList<java.lang.String> arrayList = map.get(str);
        if (arrayList == null || !arrayList.contains(str2)) {
            if (map.get(str) == null) {
                map.put(str, new java.util.ArrayList<>());
            }
            java.util.ArrayList<java.lang.String> arrayList2 = map.get(str);
            if (arrayList2 != null) {
                arrayList2.add(str2);
            }
        }
    }

    public final void f(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        java.util.ArrayList<java.lang.String> arrayList;
        kotlin.jvm.internal.K.p(str, "pageHash");
        kotlin.jvm.internal.K.p(str2, "messageName");
        java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> map = b;
        java.util.ArrayList<java.lang.String> arrayList2 = map.get(str);
        if ((arrayList2 == null || !arrayList2.contains(str2)) && (arrayList = map.get(str)) != null) {
            arrayList.remove(str2);
        }
    }
}

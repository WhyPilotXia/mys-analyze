package Et;

@kotlin.jvm.internal.r0({"SMAP\nHoYoVersionComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoVersionComparator.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoVersionComparator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1563#2:27\n1634#2,3:28\n1563#2:31\n1634#2,3:32\n1#3:35\n*S KotlinDebug\n*F\n+ 1 HoYoVersionComparator.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoVersionComparator\n*L\n15#1:27\n15#1:28,3\n16#1:31\n16#1:32,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Et.c a = new Et.c();

    public final int a(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "v1");
        kotlin.jvm.internal.K.p(str2, "v2");
        java.util.List listO5 = JA.P.o5(str, new java.lang.String[]{"."}, false, 0, 6, (java.lang.Object) null);
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(listO5, 10));
        java.util.Iterator it = listO5.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            java.lang.Integer numP1 = JA.J.p1((java.lang.String) it.next());
            if (numP1 != null) {
                iIntValue = numP1.intValue();
            }
            arrayList.add(java.lang.Integer.valueOf(iIntValue));
        }
        java.util.List listO52 = JA.P.o5(str2, new java.lang.String[]{"."}, false, 0, 6, (java.lang.Object) null);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(listO52, 10));
        java.util.Iterator it2 = listO52.iterator();
        while (it2.hasNext()) {
            java.lang.Integer numP12 = JA.J.p1((java.lang.String) it2.next());
            arrayList2.add(java.lang.Integer.valueOf(numP12 != null ? numP12.intValue() : 0));
        }
        int iMax = java.lang.Math.max(arrayList.size(), arrayList2.size());
        int i = 0;
        while (i < iMax) {
            int iIntValue2 = ((java.lang.Number) ((i < 0 || i >= arrayList.size()) ? 0 : arrayList.get(i))).intValue();
            int iIntValue3 = ((java.lang.Number) ((i < 0 || i >= arrayList2.size()) ? 0 : arrayList2.get(i))).intValue();
            if (iIntValue2 != iIntValue3) {
                return kotlin.jvm.internal.K.t(iIntValue2, iIntValue3);
            }
            i++;
        }
        return 0;
    }
}

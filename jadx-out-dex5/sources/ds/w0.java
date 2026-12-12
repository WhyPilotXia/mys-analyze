package ds;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPublishTimePickerTimeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishTimePickerTimeHelper.kt\ncom/mihoyo/hyperion/views/PublishTimePickerTimeHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1#2:188\n1878#3,3:189\n*S KotlinDebug\n*F\n+ 1 PublishTimePickerTimeHelper.kt\ncom/mihoyo/hyperion/views/PublishTimePickerTimeHelper\n*L\n170#1:189,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class w0 {

    @D60.l
    public static final ds.w0 a = new ds.w0();

    @D60.l
    public static final java.text.SimpleDateFormat b = new java.text.SimpleDateFormat("MM月dd日", java.util.Locale.CHINA);
    public static final int c = 8;

    @D60.l
    public final Ky.V<java.util.List<java.util.Calendar>, java.util.List<java.lang.String>> a(long j, long j2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.Calendar calendarE = e(j);
        java.util.Calendar calendarE2 = e(j2);
        java.lang.Object objClone = calendarE.clone();
        kotlin.jvm.internal.K.n(objClone, "null cannot be cast to non-null type java.util.Calendar");
        java.util.Calendar calendar = (java.util.Calendar) objClone;
        while (!calendar.after(calendarE2)) {
            java.lang.Object objClone2 = calendar.clone();
            kotlin.jvm.internal.K.n(objClone2, "null cannot be cast to non-null type java.util.Calendar");
            java.util.Calendar calendar2 = (java.util.Calendar) objClone2;
            arrayList.add(calendar2);
            arrayList2.add(f(calendar2));
            calendar.add(5, 1);
        }
        return Ky.r0.a(arrayList, arrayList2);
    }

    @D60.l
    public final java.util.Calendar b(boolean z, @D60.l java.util.List<? extends java.util.Calendar> list, int i, int i2, int i3, long j, long j2) {
        kotlin.jvm.internal.K.p(list, "dateList");
        java.util.List<? extends java.util.Calendar> list2 = list;
        java.lang.Object objClone = ((list2.isEmpty() || i < 0 || i >= list2.size()) ? e(j) : list.get(i)).clone();
        kotlin.jvm.internal.K.n(objClone, "null cannot be cast to non-null type java.util.Calendar");
        java.util.Calendar calendar = (java.util.Calendar) objClone;
        calendar.set(11, i2);
        calendar.set(12, i3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return !z ? calendar : c(calendar, j, j2);
    }

    @D60.l
    public final java.util.Calendar c(@D60.l java.util.Calendar calendar, long j, long j2) {
        kotlin.jvm.internal.K.p(calendar, "calendar");
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.setTimeInMillis(j2);
        if (calendar.getTimeInMillis() < calendar2.getTimeInMillis()) {
            kotlin.jvm.internal.K.m(calendar2);
            return calendar2;
        }
        if (calendar.getTimeInMillis() <= calendar3.getTimeInMillis()) {
            return calendar;
        }
        kotlin.jvm.internal.K.m(calendar3);
        return calendar3;
    }

    public final int d(@D60.l java.util.List<? extends java.util.Calendar> list, long j) {
        kotlin.jvm.internal.K.p(list, "dateList");
        int i = 0;
        if (list.isEmpty()) {
            return 0;
        }
        java.util.Calendar calendarE = e(j);
        long j2 = Long.MAX_VALUE;
        int i2 = 0;
        for (java.lang.Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Ny.H.Z();
            }
            long jAbs = java.lang.Math.abs(((java.util.Calendar) obj).getTimeInMillis() - calendarE.getTimeInMillis());
            if (jAbs < j2) {
                i = i2;
                j2 = jAbs;
            }
            i2 = i3;
        }
        return i;
    }

    public final java.util.Calendar e(long j) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        kotlin.jvm.internal.K.m(calendar);
        return calendar;
    }

    public final java.lang.String f(java.util.Calendar calendar) {
        java.lang.String str = b.format(calendar.getTime());
        kotlin.jvm.internal.K.o(str, "format(...)");
        return str;
    }

    @D60.l
    public final java.lang.String g(int i) {
        java.lang.String str = new java.text.SimpleDateFormat("M月d日 HH:mm", java.util.Locale.getDefault()).format(new java.util.Date(i * 1000));
        kotlin.jvm.internal.K.o(str, "format(...)");
        return str;
    }

    @D60.l
    public final java.lang.String h(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "dateString");
        return "将于" + str + "发布";
    }

    public final long i() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(java.lang.System.currentTimeMillis());
        calendar.add(5, 30);
        return calendar.getTimeInMillis();
    }

    public final long j() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(java.lang.System.currentTimeMillis());
        calendar.add(11, 2);
        calendar.set(13, 0);
        return (calendar.getTimeInMillis() / 1000) * 1000;
    }

    public final boolean k(int i, long j, long j2) {
        long j3 = i * 1000;
        return j <= j3 && j3 <= j2;
    }

    public final boolean l(int i) {
        return (((long) i) * 1000) - java.lang.System.currentTimeMillis() >= 5400000;
    }
}

package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPublishTimePickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishTimePickerView.kt\ncom/mihoyo/hyperion/views/PublishTimePickerView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1563#2:214\n1634#2,3:215\n1563#2:218\n1634#2,3:219\n*S KotlinDebug\n*F\n+ 1 PublishTimePickerView.kt\ncom/mihoyo/hyperion/views/PublishTimePickerView\n*L\n158#1:214\n158#1:215,3\n160#1:218\n160#1:219,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PublishTimePickerView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int l = 8;

    @D60.m
    public kotlin.jvm.functions.Function1<? super java.lang.Long, Ky.N0> a;
    public long b;
    public long c;

    @D60.l
    public final java.util.List<java.util.Calendar> d;

    @D60.l
    public final java.util.List<java.lang.String> e;

    @D60.l
    public final java.util.List<java.lang.Integer> f;

    @D60.l
    public final java.util.List<java.lang.Integer> g;
    public int h;
    public int i;
    public int j;

    @D60.l
    public final cl.G8 k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PublishTimePickerView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ java.util.Calendar H(com.mihoyo.hyperion.views.PublishTimePickerView publishTimePickerView, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return publishTimePickerView.G(z);
    }

    public static final Ky.N0 L(com.mihoyo.hyperion.views.PublishTimePickerView publishTimePickerView, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        publishTimePickerView.h = i;
        publishTimePickerView.E();
        return Ky.N0.a;
    }

    public static final Ky.N0 M(com.mihoyo.hyperion.views.PublishTimePickerView publishTimePickerView, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        java.lang.Integer num = (java.lang.Integer) Ny.S.Z2(publishTimePickerView.f, i);
        publishTimePickerView.i = num != null ? num.intValue() : 0;
        publishTimePickerView.E();
        return Ky.N0.a;
    }

    public static final Ky.N0 N(com.mihoyo.hyperion.views.PublishTimePickerView publishTimePickerView, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<unused var>");
        java.lang.Integer num = (java.lang.Integer) Ny.S.Z2(publishTimePickerView.g, i);
        publishTimePickerView.j = num != null ? num.intValue() : 0;
        publishTimePickerView.E();
        return Ky.N0.a;
    }

    public static /* synthetic */ void P(com.mihoyo.hyperion.views.PublishTimePickerView publishTimePickerView, java.util.Calendar calendar, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        publishTimePickerView.O(calendar, z);
    }

    public final void E() {
        java.util.Calendar calendarH = H(this, false, 1, null);
        java.util.Calendar calendarC = ds.w0.a.c(calendarH, this.b, this.c);
        if (calendarC.getTimeInMillis() != calendarH.getTimeInMillis()) {
            P(this, calendarC, false, 2, null);
        }
        F();
    }

    public final void F() {
        kotlin.jvm.functions.Function1<? super java.lang.Long, Ky.N0> function1 = this.a;
        if (function1 != null) {
            function1.invoke(java.lang.Long.valueOf(getSelectedTimeInMillis()));
        }
    }

    public final java.util.Calendar G(boolean z) {
        if (this.d.isEmpty()) {
            I();
        }
        return ds.w0.a.b(z, this.d, this.h, this.i, this.j, this.b, this.c);
    }

    public final void I() {
        this.d.clear();
        this.e.clear();
        Ky.V<java.util.List<java.util.Calendar>, java.util.List<java.lang.String>> vA = ds.w0.a.a(this.b, this.c);
        java.util.List list = (java.util.List) vA.a();
        java.util.List list2 = (java.util.List) vA.b();
        this.d.addAll(list);
        this.e.addAll(list2);
    }

    public final void J(long j, long j2, long j3) {
        if (j > j2) {
            j = j2;
            j2 = j;
        }
        this.b = j;
        this.c = j2;
        if (j3 > j2 || j > j3) {
            j3 = j;
        }
        I();
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(j3);
        ds.w0 w0Var = ds.w0.a;
        kotlin.jvm.internal.K.m(calendar);
        O(w0Var.c(calendar, this.b, this.c), true);
        F();
    }

    public final void K() {
        this.k.f.setOnItemSelectedListener(new kotlin.jvm.functions.Function2() { // from class: ds.x0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.mihoyo.hyperion.views.PublishTimePickerView.L(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2);
            }
        });
        this.k.g.setOnItemSelectedListener(new kotlin.jvm.functions.Function2() { // from class: ds.y0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.mihoyo.hyperion.views.PublishTimePickerView.M(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2);
            }
        });
        this.k.h.setOnItemSelectedListener(new kotlin.jvm.functions.Function2() { // from class: ds.z0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.mihoyo.hyperion.views.PublishTimePickerView.N(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2);
            }
        });
    }

    public final void O(java.util.Calendar calendar, boolean z) {
        if (this.d.isEmpty()) {
            I();
        }
        this.h = ds.w0.a.d(this.d, calendar.getTimeInMillis());
        this.i = calendar.get(11);
        this.j = calendar.get(12);
        if (!z) {
            this.k.f.setCurrentIndex(this.h);
            this.k.g.setCurrentIndex(this.i);
            this.k.h.setCurrentIndex(this.j);
            return;
        }
        this.k.f.i(this.e, this.h);
        java.util.List<java.lang.Integer> list = this.f;
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list, 10));
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((java.lang.Number) it.next()).intValue();
            kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
            java.lang.String str = java.lang.String.format(java.util.Locale.CHINA, "%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.K.o(str, "format(...)");
            arrayList.add(str);
        }
        this.k.g.i(arrayList, this.i);
        java.util.List<java.lang.Integer> list2 = this.g;
        java.util.ArrayList arrayList2 = new java.util.ArrayList(Ny.I.b0(list2, 10));
        java.util.Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((java.lang.Number) it2.next()).intValue();
            kotlin.jvm.internal.t0 t0Var2 = kotlin.jvm.internal.t0.a;
            java.lang.String str2 = java.lang.String.format(java.util.Locale.CHINA, "%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(iIntValue2)}, 1));
            kotlin.jvm.internal.K.o(str2, "format(...)");
            arrayList2.add(str2);
        }
        this.k.h.i(arrayList2, this.j);
    }

    @D60.m
    public final kotlin.jvm.functions.Function1<java.lang.Long, Ky.N0> getOnTimeChanged() {
        return this.a;
    }

    public final long getSelectedTimeInMillis() {
        return G(false).getTimeInMillis();
    }

    public final void setOnTimeChanged(@D60.m kotlin.jvm.functions.Function1<? super java.lang.Long, Ky.N0> function1) {
        this.a = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PublishTimePickerView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ PublishTimePickerView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public PublishTimePickerView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.d = new java.util.ArrayList();
        this.e = new java.util.ArrayList();
        this.f = Ny.S.Y5(new uz.l(0, 23));
        this.g = Ny.S.Y5(new uz.l(0, 59));
        cl.G8 g8B = cl.G8.b(android.view.LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.K.o(g8B, "inflate(...)");
        this.k = g8B;
        K();
    }
}

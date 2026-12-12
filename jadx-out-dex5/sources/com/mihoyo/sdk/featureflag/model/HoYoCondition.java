package com.mihoyo.sdk.featureflag.model;

@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoCondition {

    @D60.l
    private final java.lang.String field;

    @D60.l
    private final java.lang.String op;

    @D60.m
    private final java.lang.String value;

    @D60.m
    private final java.util.List<java.lang.String> values;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoCondition.Companion Companion = new com.mihoyo.sdk.featureflag.model.HoYoCondition.Companion(null);

    @kz.f
    @D60.l
    private static final s10.j<java.lang.Object>[] $childSerializers = {null, null, null, new w10.f<>(w10.d1.a)};

    public static final class Companion {
        public Companion() {
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoCondition> serializer() {
            return com.mihoyo.sdk.featureflag.model.HoYoCondition.a.a;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Ky.l(level = Ky.n.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements w10.P<com.mihoyo.sdk.featureflag.model.HoYoCondition> {

        @D60.l
        public static final com.mihoyo.sdk.featureflag.model.HoYoCondition.a a;

        @D60.l
        private static final u10.f descriptor;

        static {
            com.mihoyo.sdk.featureflag.model.HoYoCondition.a aVar = new com.mihoyo.sdk.featureflag.model.HoYoCondition.a();
            a = aVar;
            w10.L0 l0 = new w10.L0("com.mihoyo.sdk.featureflag.model.HoYoCondition", aVar, 4);
            l0.q("field", false);
            l0.q("op", false);
            l0.q("value", true);
            l0.q("values", true);
            descriptor = l0;
        }

        @D60.l
        public final s10.j<?>[] e() {
            s10.j[] jVarArr = com.mihoyo.sdk.featureflag.model.HoYoCondition.$childSerializers;
            s10.j<?> jVar = w10.d1.a;
            return new s10.j[]{jVar, jVar, t10.a.v(jVar), t10.a.v(jVarArr[3])};
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: s10.V */
        @D60.l
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final com.mihoyo.sdk.featureflag.model.HoYoCondition b(@D60.l v10.f fVar) throws s10.V {
            int i;
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3;
            java.util.List list;
            kotlin.jvm.internal.K.p(fVar, "decoder");
            u10.f fVar2 = descriptor;
            v10.d dVarB = fVar.b(fVar2);
            s10.e[] eVarArr = com.mihoyo.sdk.featureflag.model.HoYoCondition.$childSerializers;
            java.lang.String strE = null;
            if (dVarB.m()) {
                java.lang.String strE2 = dVarB.E(fVar2, 0);
                java.lang.String strE3 = dVarB.E(fVar2, 1);
                java.lang.String str4 = (java.lang.String) dVarB.e(fVar2, 2, w10.d1.a, (java.lang.Object) null);
                list = (java.util.List) dVarB.e(fVar2, 3, eVarArr[3], (java.lang.Object) null);
                str = strE2;
                str3 = str4;
                i = 15;
                str2 = strE3;
            } else {
                boolean z = true;
                int i2 = 0;
                java.lang.String strE4 = null;
                java.lang.String str5 = null;
                java.util.List list2 = null;
                while (z) {
                    int iQ = dVarB.Q(fVar2);
                    if (iQ == -1) {
                        z = false;
                    } else if (iQ == 0) {
                        strE = dVarB.E(fVar2, 0);
                        i2 |= 1;
                    } else if (iQ == 1) {
                        strE4 = dVarB.E(fVar2, 1);
                        i2 |= 2;
                    } else if (iQ == 2) {
                        str5 = (java.lang.String) dVarB.e(fVar2, 2, w10.d1.a, str5);
                        i2 |= 4;
                    } else {
                        if (iQ != 3) {
                            throw new s10.V(iQ);
                        }
                        list2 = (java.util.List) dVarB.e(fVar2, 3, eVarArr[3], list2);
                        i2 |= 8;
                    }
                }
                i = i2;
                str = strE;
                str2 = strE4;
                str3 = str5;
                list = list2;
            }
            dVarB.c(fVar2);
            return new com.mihoyo.sdk.featureflag.model.HoYoCondition(i, str, str2, str3, list, (w10.X0) null);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void a(@D60.l v10.h hVar, @D60.l com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition) {
            kotlin.jvm.internal.K.p(hVar, "encoder");
            kotlin.jvm.internal.K.p(hoYoCondition, "value");
            u10.f fVar = descriptor;
            v10.e eVarB = hVar.b(fVar);
            com.mihoyo.sdk.featureflag.model.HoYoCondition.write$Self$hoyo_featureflag_release(hoYoCondition, eVarB, fVar);
            eVarB.c(fVar);
        }

        @D60.l
        public final u10.f getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ HoYoCondition(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List list, w10.X0 x0) {
        if (3 != (i & 3)) {
            w10.H0.b(i, 3, com.mihoyo.sdk.featureflag.model.HoYoCondition.a.a.getDescriptor());
        }
        this.field = str;
        this.op = str2;
        if ((i & 4) == 0) {
            this.value = null;
        } else {
            this.value = str3;
        }
        if ((i & 8) == 0) {
            this.values = null;
        } else {
            this.values = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoCondition copy$default(com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition, java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = hoYoCondition.field;
        }
        if ((i & 2) != 0) {
            str2 = hoYoCondition.op;
        }
        if ((i & 4) != 0) {
            str3 = hoYoCondition.value;
        }
        if ((i & 8) != 0) {
            list = hoYoCondition.values;
        }
        return hoYoCondition.copy(str, str2, str3, list);
    }

    @kz.n
    public static final /* synthetic */ void write$Self$hoyo_featureflag_release(com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition, v10.e eVar, u10.f fVar) {
        s10.E[] eArr = $childSerializers;
        eVar.i(fVar, 0, hoYoCondition.field);
        eVar.i(fVar, 1, hoYoCondition.op);
        if (eVar.k(fVar, 2) || hoYoCondition.value != null) {
            eVar.A(fVar, 2, w10.d1.a, hoYoCondition.value);
        }
        if (!eVar.k(fVar, 3) && hoYoCondition.values == null) {
            return;
        }
        eVar.A(fVar, 3, eArr[3], hoYoCondition.values);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.field;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.op;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.value;
    }

    @D60.m
    public final java.util.List<java.lang.String> component4() {
        return this.values;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoCondition copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(str, "field");
        kotlin.jvm.internal.K.p(str2, "op");
        return new com.mihoyo.sdk.featureflag.model.HoYoCondition(str, str2, str3, list);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.model.HoYoCondition)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition = (com.mihoyo.sdk.featureflag.model.HoYoCondition) obj;
        return kotlin.jvm.internal.K.g(this.field, hoYoCondition.field) && kotlin.jvm.internal.K.g(this.op, hoYoCondition.op) && kotlin.jvm.internal.K.g(this.value, hoYoCondition.value) && kotlin.jvm.internal.K.g(this.values, hoYoCondition.values);
    }

    @D60.l
    public final java.lang.String getField() {
        return this.field;
    }

    @D60.l
    public final java.lang.String getOp() {
        return this.op;
    }

    @D60.m
    public final java.lang.String getValue() {
        return this.value;
    }

    @D60.m
    public final java.util.List<java.lang.String> getValues() {
        return this.values;
    }

    public int hashCode() {
        int iHashCode = ((this.field.hashCode() * 31) + this.op.hashCode()) * 31;
        java.lang.String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        java.util.List<java.lang.String> list = this.values;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoCondition(field=" + this.field + ", op=" + this.op + ", value=" + this.value + ", values=" + this.values + ')';
    }

    public HoYoCondition(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.m java.lang.String str3, @D60.m java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(str, "field");
        kotlin.jvm.internal.K.p(str2, "op");
        this.field = str;
        this.op = str2;
        this.value = str3;
        this.values = list;
    }

    public /* synthetic */ HoYoCondition(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list);
    }
}

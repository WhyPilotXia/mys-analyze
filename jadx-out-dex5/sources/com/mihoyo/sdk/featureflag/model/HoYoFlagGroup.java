package com.mihoyo.sdk.featureflag.model;

@kotlin.jvm.internal.r0({"SMAP\nHoYoFlagConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFlagConfig.kt\ncom/mihoyo/sdk/featureflag/model/HoYoFlagGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1761#2,3:99\n*S KotlinDebug\n*F\n+ 1 HoYoFlagConfig.kt\ncom/mihoyo/sdk/featureflag/model/HoYoFlagGroup\n*L\n54#1:99,3\n*E\n"})
@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagGroup {

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.Companion Companion = new com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.Companion(null);

    @kz.f
    @D60.l
    public static final s10.j<java.lang.Object>[] g = {null, null, null, null, new w10.f<>(w10.d1.a), new w10.f<>(new w10.f(w10.Z.a))};

    @D60.l
    public final java.lang.String a;
    public final int b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final java.lang.String d;

    @D60.l
    public final java.util.List<java.lang.String> e;

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> f;

    public static final class Companion {
        public Companion() {
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> serializer() {
            return com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a.a;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Ky.l(level = Ky.n.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements w10.P<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> {

        @D60.l
        public static final com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a a;

        @D60.l
        private static final u10.f descriptor;

        static {
            com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a aVar = new com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a();
            a = aVar;
            w10.L0 l0 = new w10.L0("com.mihoyo.sdk.featureflag.model.HoYoFlagGroup", aVar, 6);
            l0.q("key", false);
            l0.q("group_index", false);
            l0.q("value", false);
            l0.q("ab_value", true);
            l0.q("whitelist", true);
            l0.q("buckets", true);
            descriptor = l0;
        }

        @D60.l
        public final s10.j<?>[] e() {
            s10.j<?>[] jVarArr = com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.g;
            s10.j<?> jVar = jVarArr[4];
            s10.j<?> jVar2 = jVarArr[5];
            w10.d1 d1Var = w10.d1.a;
            return new s10.j[]{d1Var, w10.Z.a, d1Var, d1Var, jVar, jVar2};
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: s10.V */
        @D60.l
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final com.mihoyo.sdk.featureflag.model.HoYoFlagGroup b(@D60.l v10.f fVar) throws s10.V {
            int i;
            int i2;
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3;
            java.util.List list;
            java.util.List list2;
            kotlin.jvm.internal.K.p(fVar, "decoder");
            u10.f fVar2 = descriptor;
            v10.d dVarB = fVar.b(fVar2);
            s10.e[] eVarArr = com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.g;
            if (dVarB.m()) {
                java.lang.String strE = dVarB.E(fVar2, 0);
                int iS = dVarB.S(fVar2, 1);
                java.lang.String strE2 = dVarB.E(fVar2, 2);
                java.lang.String strE3 = dVarB.E(fVar2, 3);
                java.util.List list3 = (java.util.List) dVarB.v(fVar2, 4, eVarArr[4], (java.lang.Object) null);
                list2 = (java.util.List) dVarB.v(fVar2, 5, eVarArr[5], (java.lang.Object) null);
                str = strE;
                str3 = strE3;
                str2 = strE2;
                i = 63;
                list = list3;
                i2 = iS;
            } else {
                boolean z = true;
                int i3 = 0;
                java.lang.String strE4 = null;
                java.lang.String strE5 = null;
                java.lang.String strE6 = null;
                java.util.List list4 = null;
                java.util.List list5 = null;
                int iS2 = 0;
                while (z) {
                    int iQ = dVarB.Q(fVar2);
                    switch (iQ) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            strE4 = dVarB.E(fVar2, 0);
                            i3 |= 1;
                            continue;
                        case 1:
                            iS2 = dVarB.S(fVar2, 1);
                            i3 |= 2;
                            break;
                        case 2:
                            strE5 = dVarB.E(fVar2, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            strE6 = dVarB.E(fVar2, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            list4 = (java.util.List) dVarB.v(fVar2, 4, eVarArr[4], list4);
                            i3 |= 16;
                            break;
                        case 5:
                            list5 = (java.util.List) dVarB.v(fVar2, 5, eVarArr[5], list5);
                            i3 |= 32;
                            break;
                        default:
                            throw new s10.V(iQ);
                    }
                }
                i = i3;
                i2 = iS2;
                str = strE4;
                str2 = strE5;
                str3 = strE6;
                list = list4;
                list2 = list5;
            }
            dVarB.c(fVar2);
            return new com.mihoyo.sdk.featureflag.model.HoYoFlagGroup(i, str, i2, str2, str3, list, list2, (w10.X0) null);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void a(@D60.l v10.h hVar, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup) {
            kotlin.jvm.internal.K.p(hVar, "encoder");
            kotlin.jvm.internal.K.p(hoYoFlagGroup, "value");
            u10.f fVar = descriptor;
            v10.e eVarB = hVar.b(fVar);
            com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.t(hoYoFlagGroup, eVarB, fVar);
            eVarB.c(fVar);
        }

        @D60.l
        public final u10.f getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ HoYoFlagGroup(int i, java.lang.String str, int i2, java.lang.String str2, java.lang.String str3, java.util.List list, java.util.List list2, w10.X0 x0) {
        if (7 != (i & 7)) {
            w10.H0.b(i, 7, com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a.a.getDescriptor());
        }
        this.a = str;
        this.b = i2;
        this.c = str2;
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = Ny.H.H();
        } else {
            this.e = list;
        }
        if ((i & 32) == 0) {
            this.f = Ny.H.H();
        } else {
            this.f = list2;
        }
    }

    public static /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoFlagGroup j(com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup, java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.util.List list, java.util.List list2, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = hoYoFlagGroup.a;
        }
        if ((i2 & 2) != 0) {
            i = hoYoFlagGroup.b;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = hoYoFlagGroup.c;
        }
        java.lang.String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = hoYoFlagGroup.d;
        }
        java.lang.String str5 = str3;
        if ((i2 & 16) != 0) {
            list = hoYoFlagGroup.e;
        }
        java.util.List list3 = list;
        if ((i2 & 32) != 0) {
            list2 = hoYoFlagGroup.f;
        }
        return hoYoFlagGroup.i(str, i3, str4, str5, list3, list2);
    }

    @s10.B("ab_value")
    public static /* synthetic */ void l() {
    }

    @s10.B("group_index")
    public static /* synthetic */ void o() {
    }

    @kz.n
    public static final /* synthetic */ void t(com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup, v10.e eVar, u10.f fVar) {
        s10.E[] eArr = g;
        eVar.i(fVar, 0, hoYoFlagGroup.a);
        eVar.O(fVar, 1, hoYoFlagGroup.b);
        eVar.i(fVar, 2, hoYoFlagGroup.c);
        if (eVar.k(fVar, 3) || !kotlin.jvm.internal.K.g(hoYoFlagGroup.d, "")) {
            eVar.i(fVar, 3, hoYoFlagGroup.d);
        }
        if (eVar.k(fVar, 4) || !kotlin.jvm.internal.K.g(hoYoFlagGroup.e, Ny.H.H())) {
            eVar.w(fVar, 4, eArr[4], hoYoFlagGroup.e);
        }
        if (!eVar.k(fVar, 5) && kotlin.jvm.internal.K.g(hoYoFlagGroup.f, Ny.H.H())) {
            return;
        }
        eVar.w(fVar, 5, eArr[5], hoYoFlagGroup.f);
    }

    @D60.l
    public final java.lang.String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @D60.l
    public final java.lang.String d() {
        return this.c;
    }

    @D60.l
    public final java.lang.String e() {
        return this.d;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.model.HoYoFlagGroup)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup = (com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) obj;
        return kotlin.jvm.internal.K.g(this.a, hoYoFlagGroup.a) && this.b == hoYoFlagGroup.b && kotlin.jvm.internal.K.g(this.c, hoYoFlagGroup.c) && kotlin.jvm.internal.K.g(this.d, hoYoFlagGroup.d) && kotlin.jvm.internal.K.g(this.e, hoYoFlagGroup.e) && kotlin.jvm.internal.K.g(this.f, hoYoFlagGroup.f);
    }

    @D60.l
    public final java.util.List<java.lang.String> f() {
        return this.e;
    }

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> g() {
        return this.f;
    }

    public final boolean h(int i) {
        java.util.List<java.util.List<java.lang.Integer>> list = this.f;
        if ((list instanceof java.util.Collection) && list.isEmpty()) {
            return false;
        }
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            java.util.List list2 = (java.util.List) it.next();
            if (list2.size() >= 2 && i >= ((java.lang.Number) list2.get(0)).intValue() && i <= ((java.lang.Number) list2.get(1)).intValue()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + java.lang.Integer.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagGroup i(@D60.l java.lang.String str, int i, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.util.List<java.lang.String> list, @D60.l java.util.List<? extends java.util.List<java.lang.Integer>> list2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        kotlin.jvm.internal.K.p(str3, "abValue");
        kotlin.jvm.internal.K.p(list, "whitelist");
        kotlin.jvm.internal.K.p(list2, "buckets");
        return new com.mihoyo.sdk.featureflag.model.HoYoFlagGroup(str, i, str2, str3, list, list2);
    }

    @D60.l
    public final java.lang.String k() {
        return this.d;
    }

    @D60.l
    public final java.util.List<java.util.List<java.lang.Integer>> m() {
        return this.f;
    }

    public final int n() {
        return this.b;
    }

    @D60.l
    public final java.lang.String p() {
        return this.a;
    }

    public final int q() {
        java.util.Iterator<T> it = this.f.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            java.util.List list = (java.util.List) it.next();
            iIntValue += list.size() >= 2 ? (((java.lang.Number) list.get(1)).intValue() - ((java.lang.Number) list.get(0)).intValue()) + 1 : 0;
        }
        return iIntValue;
    }

    @D60.l
    public final java.lang.String r() {
        return this.c;
    }

    @D60.l
    public final java.util.List<java.lang.String> s() {
        return this.e;
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagGroup(key=" + this.a + ", groupIndex=" + this.b + ", value=" + this.c + ", abValue=" + this.d + ", whitelist=" + this.e + ", buckets=" + this.f + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HoYoFlagGroup(@D60.l java.lang.String str, int i, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.util.List<java.lang.String> list, @D60.l java.util.List<? extends java.util.List<java.lang.Integer>> list2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str2, "value");
        kotlin.jvm.internal.K.p(str3, "abValue");
        kotlin.jvm.internal.K.p(list, "whitelist");
        kotlin.jvm.internal.K.p(list2, "buckets");
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = list;
        this.f = list2;
    }

    public /* synthetic */ HoYoFlagGroup(java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.util.List list, java.util.List list2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? Ny.H.H() : list, (i2 & 32) != 0 ? Ny.H.H() : list2);
    }
}

package com.mihoyo.sdk.featureflag.model;

@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagConfig {

    @D60.l
    private final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> conditions;

    @D60.l
    private final java.lang.String defaultValue;

    @D60.l
    private final java.lang.String flagId;

    @D60.l
    private final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> groups;

    @D60.l
    private final java.lang.String key;
    private final int percentage;

    @D60.l
    private final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus status;

    @D60.l
    private final com.mihoyo.sdk.featureflag.model.HoYoValueType type;

    @D60.l
    private final java.lang.String value;

    @D60.l
    private final java.util.List<java.lang.String> whitelist;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.Companion Companion = new com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.Companion(null);

    @kz.f
    @D60.l
    private static final s10.j<java.lang.Object>[] $childSerializers = {null, null, com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.Companion.serializer(), com.mihoyo.sdk.featureflag.model.HoYoValueType.Companion.serializer(), null, null, null, new w10.f<>(w10.d1.a), new w10.f<>(com.mihoyo.sdk.featureflag.model.HoYoCondition.a.a), new w10.f<>(com.mihoyo.sdk.featureflag.model.HoYoFlagGroup.a.a)};

    public static final class Companion {
        public Companion() {
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> serializer() {
            return com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a.a;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Ky.l(level = Ky.n.HIDDEN, message = "This synthesized declaration should not be used directly")
    public /* synthetic */ class a implements w10.P<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> {

        @D60.l
        public static final com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a a;

        @D60.l
        private static final u10.f descriptor;

        static {
            com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a aVar = new com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a();
            a = aVar;
            w10.L0 l0 = new w10.L0("com.mihoyo.sdk.featureflag.model.HoYoFlagConfig", aVar, 10);
            l0.q("flag_id", true);
            l0.q("key", false);
            l0.q("status", true);
            l0.q("type", false);
            l0.q("value", true);
            l0.q("default_value", true);
            l0.q("percentage", true);
            l0.q("whitelist", true);
            l0.q("conditions", true);
            l0.q("groups", true);
            descriptor = l0;
        }

        @D60.l
        public final s10.j<?>[] e() {
            s10.j<?>[] jVarArr = com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.$childSerializers;
            s10.j<?> jVar = jVarArr[2];
            s10.j<?> jVar2 = jVarArr[3];
            s10.j<?> jVar3 = jVarArr[7];
            s10.j<?> jVar4 = jVarArr[8];
            s10.j<?> jVar5 = jVarArr[9];
            w10.d1 d1Var = w10.d1.a;
            return new s10.j[]{d1Var, d1Var, jVar, jVar2, d1Var, d1Var, w10.Z.a, jVar3, jVar4, jVar5};
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: s10.V */
        @D60.l
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final com.mihoyo.sdk.featureflag.model.HoYoFlagConfig b(@D60.l v10.f fVar) throws s10.V {
            int i;
            java.util.List list;
            java.util.List list2;
            java.util.List list3;
            com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType;
            com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus;
            int i2;
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3;
            java.lang.String str4;
            kotlin.jvm.internal.K.p(fVar, "decoder");
            u10.f fVar2 = descriptor;
            v10.d dVarB = fVar.b(fVar2);
            s10.e[] eVarArr = com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.$childSerializers;
            int i3 = 6;
            if (dVarB.m()) {
                java.lang.String strE = dVarB.E(fVar2, 0);
                java.lang.String strE2 = dVarB.E(fVar2, 1);
                com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus2 = (com.mihoyo.sdk.featureflag.model.HoYoFlagStatus) dVarB.v(fVar2, 2, eVarArr[2], (java.lang.Object) null);
                com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType2 = (com.mihoyo.sdk.featureflag.model.HoYoValueType) dVarB.v(fVar2, 3, eVarArr[3], (java.lang.Object) null);
                java.lang.String strE3 = dVarB.E(fVar2, 4);
                java.lang.String strE4 = dVarB.E(fVar2, 5);
                int iS = dVarB.S(fVar2, 6);
                java.util.List list4 = (java.util.List) dVarB.v(fVar2, 7, eVarArr[7], (java.lang.Object) null);
                java.util.List list5 = (java.util.List) dVarB.v(fVar2, 8, eVarArr[8], (java.lang.Object) null);
                list = (java.util.List) dVarB.v(fVar2, 9, eVarArr[9], (java.lang.Object) null);
                str = strE;
                i = iS;
                str4 = strE4;
                str3 = strE3;
                i2 = 1023;
                list3 = list4;
                hoYoValueType = hoYoValueType2;
                list2 = list5;
                hoYoFlagStatus = hoYoFlagStatus2;
                str2 = strE2;
            } else {
                boolean z = true;
                int iS2 = 0;
                java.util.List list6 = null;
                java.util.List list7 = null;
                java.util.List list8 = null;
                com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType3 = null;
                java.lang.String strE5 = null;
                java.lang.String strE6 = null;
                java.lang.String strE7 = null;
                java.lang.String strE8 = null;
                com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus3 = null;
                int i4 = 0;
                while (z) {
                    int iQ = dVarB.Q(fVar2);
                    switch (iQ) {
                        case -1:
                            z = false;
                            i3 = 6;
                        case 0:
                            i4 |= 1;
                            strE5 = dVarB.E(fVar2, 0);
                            i3 = 6;
                        case 1:
                            strE6 = dVarB.E(fVar2, 1);
                            i4 |= 2;
                            i3 = 6;
                        case 2:
                            hoYoFlagStatus3 = (com.mihoyo.sdk.featureflag.model.HoYoFlagStatus) dVarB.v(fVar2, 2, eVarArr[2], hoYoFlagStatus3);
                            i4 |= 4;
                            i3 = 6;
                        case 3:
                            hoYoValueType3 = (com.mihoyo.sdk.featureflag.model.HoYoValueType) dVarB.v(fVar2, 3, eVarArr[3], hoYoValueType3);
                            i4 |= 8;
                            i3 = 6;
                        case 4:
                            strE7 = dVarB.E(fVar2, 4);
                            i4 |= 16;
                            i3 = 6;
                        case 5:
                            strE8 = dVarB.E(fVar2, 5);
                            i4 |= 32;
                        case 6:
                            iS2 = dVarB.S(fVar2, i3);
                            i4 |= 64;
                        case 7:
                            list8 = (java.util.List) dVarB.v(fVar2, 7, eVarArr[7], list8);
                            i4 |= 128;
                        case 8:
                            list7 = (java.util.List) dVarB.v(fVar2, 8, eVarArr[8], list7);
                            i4 |= 256;
                        case 9:
                            list6 = (java.util.List) dVarB.v(fVar2, 9, eVarArr[9], list6);
                            i4 |= 512;
                        default:
                            throw new s10.V(iQ);
                    }
                }
                i = iS2;
                list = list6;
                list2 = list7;
                list3 = list8;
                hoYoValueType = hoYoValueType3;
                hoYoFlagStatus = hoYoFlagStatus3;
                i2 = i4;
                str = strE5;
                str2 = strE6;
                str3 = strE7;
                str4 = strE8;
            }
            dVarB.c(fVar2);
            return new com.mihoyo.sdk.featureflag.model.HoYoFlagConfig(i2, str, str2, hoYoFlagStatus, hoYoValueType, str3, str4, i, list3, list2, list, (w10.X0) null);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void a(@D60.l v10.h hVar, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig) {
            kotlin.jvm.internal.K.p(hVar, "encoder");
            kotlin.jvm.internal.K.p(hoYoFlagConfig, "value");
            u10.f fVar = descriptor;
            v10.e eVarB = hVar.b(fVar);
            com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.write$Self$hoyo_featureflag_release(hoYoFlagConfig, eVarB, fVar);
            eVarB.c(fVar);
        }

        @D60.l
        public final u10.f getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ HoYoFlagConfig(int i, java.lang.String str, java.lang.String str2, com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, java.lang.String str3, java.lang.String str4, int i2, java.util.List list, java.util.List list2, java.util.List list3, w10.X0 x0) {
        if (10 != (i & 10)) {
            w10.H0.b(i, 10, com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.flagId = "";
        } else {
            this.flagId = str;
        }
        this.key = str2;
        if ((i & 4) == 0) {
            this.status = com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.ACTIVE;
        } else {
            this.status = hoYoFlagStatus;
        }
        this.type = hoYoValueType;
        if ((i & 16) == 0) {
            this.value = "";
        } else {
            this.value = str3;
        }
        if ((i & 32) == 0) {
            this.defaultValue = "";
        } else {
            this.defaultValue = str4;
        }
        if ((i & 64) == 0) {
            this.percentage = 0;
        } else {
            this.percentage = i2;
        }
        if ((i & 128) == 0) {
            this.whitelist = Ny.H.H();
        } else {
            this.whitelist = list;
        }
        if ((i & 256) == 0) {
            this.conditions = Ny.H.H();
        } else {
            this.conditions = list2;
        }
        if ((i & 512) == 0) {
            this.groups = Ny.H.H();
        } else {
            this.groups = list3;
        }
    }

    @s10.B("default_value")
    public static /* synthetic */ void getDefaultValue$annotations() {
    }

    @s10.B("flag_id")
    public static /* synthetic */ void getFlagId$annotations() {
    }

    @kz.n
    public static final /* synthetic */ void write$Self$hoyo_featureflag_release(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, v10.e eVar, u10.f fVar) {
        s10.E[] eArr = $childSerializers;
        if (eVar.k(fVar, 0) || !kotlin.jvm.internal.K.g(hoYoFlagConfig.flagId, "")) {
            eVar.i(fVar, 0, hoYoFlagConfig.flagId);
        }
        eVar.i(fVar, 1, hoYoFlagConfig.key);
        if (eVar.k(fVar, 2) || hoYoFlagConfig.status != com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.ACTIVE) {
            eVar.w(fVar, 2, eArr[2], hoYoFlagConfig.status);
        }
        eVar.w(fVar, 3, eArr[3], hoYoFlagConfig.type);
        if (eVar.k(fVar, 4) || !kotlin.jvm.internal.K.g(hoYoFlagConfig.value, "")) {
            eVar.i(fVar, 4, hoYoFlagConfig.value);
        }
        if (eVar.k(fVar, 5) || !kotlin.jvm.internal.K.g(hoYoFlagConfig.defaultValue, "")) {
            eVar.i(fVar, 5, hoYoFlagConfig.defaultValue);
        }
        if (eVar.k(fVar, 6) || hoYoFlagConfig.percentage != 0) {
            eVar.O(fVar, 6, hoYoFlagConfig.percentage);
        }
        if (eVar.k(fVar, 7) || !kotlin.jvm.internal.K.g(hoYoFlagConfig.whitelist, Ny.H.H())) {
            eVar.w(fVar, 7, eArr[7], hoYoFlagConfig.whitelist);
        }
        if (eVar.k(fVar, 8) || !kotlin.jvm.internal.K.g(hoYoFlagConfig.conditions, Ny.H.H())) {
            eVar.w(fVar, 8, eArr[8], hoYoFlagConfig.conditions);
        }
        if (!eVar.k(fVar, 9) && kotlin.jvm.internal.K.g(hoYoFlagConfig.groups, Ny.H.H())) {
            return;
        }
        eVar.w(fVar, 9, eArr[9], hoYoFlagConfig.groups);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.flagId;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> component10() {
        return this.groups;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.key;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus component3() {
        return this.status;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoValueType component4() {
        return this.type;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.value;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.defaultValue;
    }

    public final int component7() {
        return this.percentage;
    }

    @D60.l
    public final java.util.List<java.lang.String> component8() {
        return this.whitelist;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> component9() {
        return this.conditions;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagConfig copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, @D60.l com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, @D60.l java.lang.String str3, @D60.l java.lang.String str4, int i, @D60.l java.util.List<java.lang.String> list, @D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list2, @D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> list3) {
        kotlin.jvm.internal.K.p(str, "flagId");
        kotlin.jvm.internal.K.p(str2, "key");
        kotlin.jvm.internal.K.p(hoYoFlagStatus, "status");
        kotlin.jvm.internal.K.p(hoYoValueType, "type");
        kotlin.jvm.internal.K.p(str3, "value");
        kotlin.jvm.internal.K.p(str4, "defaultValue");
        kotlin.jvm.internal.K.p(list, "whitelist");
        kotlin.jvm.internal.K.p(list2, "conditions");
        kotlin.jvm.internal.K.p(list3, "groups");
        return new com.mihoyo.sdk.featureflag.model.HoYoFlagConfig(str, str2, hoYoFlagStatus, hoYoValueType, str3, str4, i, list, list2, list3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.model.HoYoFlagConfig)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig = (com.mihoyo.sdk.featureflag.model.HoYoFlagConfig) obj;
        return kotlin.jvm.internal.K.g(this.flagId, hoYoFlagConfig.flagId) && kotlin.jvm.internal.K.g(this.key, hoYoFlagConfig.key) && this.status == hoYoFlagConfig.status && this.type == hoYoFlagConfig.type && kotlin.jvm.internal.K.g(this.value, hoYoFlagConfig.value) && kotlin.jvm.internal.K.g(this.defaultValue, hoYoFlagConfig.defaultValue) && this.percentage == hoYoFlagConfig.percentage && kotlin.jvm.internal.K.g(this.whitelist, hoYoFlagConfig.whitelist) && kotlin.jvm.internal.K.g(this.conditions, hoYoFlagConfig.conditions) && kotlin.jvm.internal.K.g(this.groups, hoYoFlagConfig.groups);
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> getConditions() {
        return this.conditions;
    }

    @D60.l
    public final java.lang.String getDefaultValue() {
        return this.defaultValue;
    }

    @D60.l
    public final java.lang.String getFlagId() {
        return this.flagId;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> getGroups() {
        return this.groups;
    }

    @D60.l
    public final java.lang.String getKey() {
        return this.key;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus getStatus() {
        return this.status;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoValueType getType() {
        return this.type;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }

    @D60.l
    public final java.util.List<java.lang.String> getWhitelist() {
        return this.whitelist;
    }

    public int hashCode() {
        return (((((((((((((((((this.flagId.hashCode() * 31) + this.key.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + this.value.hashCode()) * 31) + this.defaultValue.hashCode()) * 31) + java.lang.Integer.hashCode(this.percentage)) * 31) + this.whitelist.hashCode()) * 31) + this.conditions.hashCode()) * 31) + this.groups.hashCode();
    }

    public final boolean isFullLaunch() {
        return this.status == com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.FULLLAUNCH;
    }

    public final boolean isGroupedProtocol() {
        return !this.groups.isEmpty();
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagConfig(flagId=" + this.flagId + ", key=" + this.key + ", status=" + this.status + ", type=" + this.type + ", value=" + this.value + ", defaultValue=" + this.defaultValue + ", percentage=" + this.percentage + ", whitelist=" + this.whitelist + ", conditions=" + this.conditions + ", groups=" + this.groups + ')';
    }

    public HoYoFlagConfig(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, @D60.l com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, @D60.l java.lang.String str3, @D60.l java.lang.String str4, int i, @D60.l java.util.List<java.lang.String> list, @D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list2, @D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagGroup> list3) {
        kotlin.jvm.internal.K.p(str, "flagId");
        kotlin.jvm.internal.K.p(str2, "key");
        kotlin.jvm.internal.K.p(hoYoFlagStatus, "status");
        kotlin.jvm.internal.K.p(hoYoValueType, "type");
        kotlin.jvm.internal.K.p(str3, "value");
        kotlin.jvm.internal.K.p(str4, "defaultValue");
        kotlin.jvm.internal.K.p(list, "whitelist");
        kotlin.jvm.internal.K.p(list2, "conditions");
        kotlin.jvm.internal.K.p(list3, "groups");
        this.flagId = str;
        this.key = str2;
        this.status = hoYoFlagStatus;
        this.type = hoYoValueType;
        this.value = str3;
        this.defaultValue = str4;
        this.percentage = i;
        this.whitelist = list;
        this.conditions = list2;
        this.groups = list3;
    }

    public /* synthetic */ HoYoFlagConfig(java.lang.String str, java.lang.String str2, com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, java.lang.String str3, java.lang.String str4, int i, java.util.List list, java.util.List list2, java.util.List list3, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, str2, (i2 & 4) != 0 ? com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.ACTIVE : hoYoFlagStatus, hoYoValueType, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? Ny.H.H() : list, (i2 & 256) != 0 ? Ny.H.H() : list2, (i2 & 512) != 0 ? Ny.H.H() : list3);
    }
}

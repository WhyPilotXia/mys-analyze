package com.mihoyo.reactlibrary.bean;

@androidx.annotation.Keep
@kotlin.jvm.internal.r0({"SMAP\nMHYReactDataEntities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactDataEntities.kt\ncom/mihoyo/reactlibrary/bean/MHYPreRequestInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1#2:306\n1863#3,2:307\n1863#3,2:309\n1863#3,2:311\n*S KotlinDebug\n*F\n+ 1 MHYReactDataEntities.kt\ncom/mihoyo/reactlibrary/bean/MHYPreRequestInfo\n*L\n233#1:307,2\n247#1:309,2\n258#1:311,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYPreRequestInfo {

    @D60.l
    private final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig> constantParams;

    @D60.l
    private final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> customParams;

    @D60.l
    private final com.mihoyo.reactlibrary.bean.RequestMethod method;

    @D60.l
    private final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> runtimeParams;

    @D60.l
    private final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig> url;

    @androidx.annotation.Keep
    public static final class ConstantParamConfig {

        @com.google.gson.annotations.SerializedName("key")
        @D60.l
        private final java.lang.String key;

        @com.google.gson.annotations.SerializedName("type")
        @D60.l
        private final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType paramsType;

        @D60.l
        private final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition position;

        @com.google.gson.annotations.SerializedName("value")
        @D60.m
        private final java.lang.Object value;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.values().length];
                try {
                    iArr[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.STRING.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.JSON_ARRAY.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ConstantParamConfig() {
            this(null, null, null, null, 15, null);
        }

        private final org.json.JSONArray convertToJSONArray(java.lang.Object obj) {
            org.json.JSONArray jSONArray;
            if (obj == null) {
                return null;
            }
            try {
                if (obj instanceof org.json.JSONArray) {
                    return (org.json.JSONArray) obj;
                }
                if (obj instanceof java.lang.String) {
                    jSONArray = new org.json.JSONArray((java.lang.String) obj);
                } else if (obj instanceof java.util.List) {
                    jSONArray = new org.json.JSONArray((java.util.Collection) obj);
                } else {
                    if (!(obj instanceof java.lang.Object[])) {
                        return new org.json.JSONArray(new com.google.gson.Gson().toJson(obj));
                    }
                    jSONArray = new org.json.JSONArray((java.util.Collection) Ny.A.Ty((java.lang.Object[]) obj));
                }
                return jSONArray;
            } catch (java.lang.Exception e) {
                android.util.Log.e("ConstantParamConfig", "Failed to convert value to JSONArray: value=" + obj + ", error=" + e.getMessage(), e);
                return null;
            }
        }

        public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig copy$default(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig constantParamConfig, java.lang.String str, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType paramType, java.lang.Object obj, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition, int i, java.lang.Object obj2) {
            if ((i & 1) != 0) {
                str = constantParamConfig.key;
            }
            if ((i & 2) != 0) {
                paramType = constantParamConfig.paramsType;
            }
            if ((i & 4) != 0) {
                obj = constantParamConfig.value;
            }
            if ((i & 8) != 0) {
                paramPosition = constantParamConfig.position;
            }
            return constantParamConfig.copy(str, paramType, obj, paramPosition);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.key;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType component2() {
            return this.paramsType;
        }

        @D60.m
        public final java.lang.Object component3() {
            return this.value;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition component4() {
            return this.position;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig copy(@D60.l java.lang.String str, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType paramType, @D60.m java.lang.Object obj, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition) {
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(paramType, "paramsType");
            kotlin.jvm.internal.K.p(paramPosition, "position");
            return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig(str, paramType, obj, paramPosition);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig)) {
                return false;
            }
            com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig constantParamConfig = (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig) obj;
            return kotlin.jvm.internal.K.g(this.key, constantParamConfig.key) && this.paramsType == constantParamConfig.paramsType && kotlin.jvm.internal.K.g(this.value, constantParamConfig.value) && this.position == constantParamConfig.position;
        }

        @D60.m
        public final org.json.JSONArray getJSONArrayValue() {
            if (this.paramsType == com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.JSON_ARRAY) {
                return convertToJSONArray(this.value);
            }
            return null;
        }

        @D60.l
        public final java.lang.String getKey() {
            return this.key;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType getParamsType() {
            return this.paramsType;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition getPosition() {
            return this.position;
        }

        @D60.m
        public final java.lang.String getStringValue() {
            java.lang.Object obj;
            if (this.paramsType != com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.STRING || (obj = this.value) == null) {
                return null;
            }
            return obj.toString();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
        @D60.m
        public final java.lang.Object getTypedValue() throws Ky.J {
            int i = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig.WhenMappings.$EnumSwitchMapping$0[this.paramsType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return convertToJSONArray(this.value);
                }
                throw new Ky.J();
            }
            java.lang.Object obj = this.value;
            if (obj != null) {
                return obj.toString();
            }
            return null;
        }

        @D60.m
        public final java.lang.Object getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = ((this.key.hashCode() * 31) + this.paramsType.hashCode()) * 31;
            java.lang.Object obj = this.value;
            return ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.position.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "ConstantParamConfig(key=" + this.key + ", paramsType=" + this.paramsType + ", value=" + this.value + ", position=" + this.position + ")";
        }

        public ConstantParamConfig(@D60.l java.lang.String str, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType paramType, @D60.m java.lang.Object obj, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition) {
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(paramType, "paramsType");
            kotlin.jvm.internal.K.p(paramPosition, "position");
            this.key = str;
            this.paramsType = paramType;
            this.value = obj;
            this.position = paramPosition;
        }

        public /* synthetic */ ConstantParamConfig(java.lang.String str, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType paramType, java.lang.Object obj, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.STRING : paramType, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.PARAMS : paramPosition);
        }
    }

    @androidx.annotation.Keep
    public static final class DynamicParamConfig {

        @D60.l
        private final java.lang.String originKey;

        @D60.l
        private final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition position;

        @D60.l
        private final java.lang.String requestKey;

        public DynamicParamConfig() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig copy$default(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig dynamicParamConfig, java.lang.String str, java.lang.String str2, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = dynamicParamConfig.originKey;
            }
            if ((i & 2) != 0) {
                str2 = dynamicParamConfig.requestKey;
            }
            if ((i & 4) != 0) {
                paramPosition = dynamicParamConfig.position;
            }
            return dynamicParamConfig.copy(str, str2, paramPosition);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.originKey;
        }

        @D60.l
        public final java.lang.String component2() {
            return this.requestKey;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition component3() {
            return this.position;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition) {
            kotlin.jvm.internal.K.p(str, "originKey");
            kotlin.jvm.internal.K.p(str2, "requestKey");
            kotlin.jvm.internal.K.p(paramPosition, "position");
            return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig(str, str2, paramPosition);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig)) {
                return false;
            }
            com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig dynamicParamConfig = (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig) obj;
            return kotlin.jvm.internal.K.g(this.originKey, dynamicParamConfig.originKey) && kotlin.jvm.internal.K.g(this.requestKey, dynamicParamConfig.requestKey) && this.position == dynamicParamConfig.position;
        }

        @D60.l
        public final java.lang.String getOriginKey() {
            return this.originKey;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition getPosition() {
            return this.position;
        }

        @D60.l
        public final java.lang.String getRequestKey() {
            return this.requestKey;
        }

        public int hashCode() {
            return (((this.originKey.hashCode() * 31) + this.requestKey.hashCode()) * 31) + this.position.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "DynamicParamConfig(originKey=" + this.originKey + ", requestKey=" + this.requestKey + ", position=" + this.position + ")";
        }

        public DynamicParamConfig(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition) {
            kotlin.jvm.internal.K.p(str, "originKey");
            kotlin.jvm.internal.K.p(str2, "requestKey");
            kotlin.jvm.internal.K.p(paramPosition, "position");
            this.originKey = str;
            this.requestKey = str2;
            this.position = paramPosition;
        }

        public /* synthetic */ DynamicParamConfig(java.lang.String str, java.lang.String str2, com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition paramPosition, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.PARAMS : paramPosition);
        }
    }

    @androidx.annotation.Keep
    public static final class EnvConfig {

        @D60.l
        private final java.lang.String key;

        @D60.l
        private final java.lang.String value;

        /* JADX WARN: Illegal instructions before constructor call */
        public EnvConfig() {
            java.lang.String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig copy$default(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig envConfig, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = envConfig.key;
            }
            if ((i & 2) != 0) {
                str2 = envConfig.value;
            }
            return envConfig.copy(str, str2);
        }

        @D60.l
        public final java.lang.String component1() {
            return this.key;
        }

        @D60.l
        public final java.lang.String component2() {
            return this.value;
        }

        @D60.l
        public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig copy(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(str2, "value");
            return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig(str, str2);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig)) {
                return false;
            }
            com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig envConfig = (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig) obj;
            return kotlin.jvm.internal.K.g(this.key, envConfig.key) && kotlin.jvm.internal.K.g(this.value, envConfig.value);
        }

        @D60.l
        public final java.lang.String getKey() {
            return this.key;
        }

        @D60.l
        public final java.lang.String getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "EnvConfig(key=" + this.key + ", value=" + this.value + ")";
        }

        public EnvConfig(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "key");
            kotlin.jvm.internal.K.p(str2, "value");
            this.key = str;
            this.value = str2;
        }

        public /* synthetic */ EnvConfig(java.lang.String str, java.lang.String str2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ParamPosition {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[] $VALUES;

        @com.google.gson.annotations.SerializedName("PARAMS")
        public static final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition PARAMS = new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition("PARAMS", 0);

        @com.google.gson.annotations.SerializedName("HEADER")
        public static final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition HEADER = new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition("HEADER", 1);

        private static final /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[] $values() {
            return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[]{PARAMS, HEADER};
        }

        static {
            com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[] paramPositionArr$values = $values();
            $VALUES = paramPositionArr$values;
            $ENTRIES = az.b.c(paramPositionArr$values);
        }

        private ParamPosition(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition valueOf(java.lang.String str) {
            return (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition) java.lang.Enum.valueOf(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.class, str);
        }

        public static com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[] values() {
            return (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ParamType {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[] $VALUES;

        @com.google.gson.annotations.SerializedName("String")
        public static final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType STRING = new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType("STRING", 0);

        @com.google.gson.annotations.SerializedName("JSONArray")
        public static final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType JSON_ARRAY = new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType("JSON_ARRAY", 1);

        private static final /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[] $values() {
            return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[]{STRING, JSON_ARRAY};
        }

        static {
            com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[] paramTypeArr$values = $values();
            $VALUES = paramTypeArr$values;
            $ENTRIES = az.b.c(paramTypeArr$values);
        }

        private ParamType(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType valueOf(java.lang.String str) {
            return (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType) java.lang.Enum.valueOf(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.class, str);
        }

        public static com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[] values() {
            return (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.values().length];
            try {
                iArr[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.PARAMS.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamPosition.HEADER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.values().length];
            try {
                iArr2[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.STRING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ParamType.JSON_ARRAY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public MHYPreRequestInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYPreRequestInfo copy$default(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, java.util.List list, com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, java.util.List list2, java.util.List list3, java.util.List list4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = mHYPreRequestInfo.url;
        }
        if ((i & 2) != 0) {
            requestMethod = mHYPreRequestInfo.method;
        }
        com.mihoyo.reactlibrary.bean.RequestMethod requestMethod2 = requestMethod;
        if ((i & 4) != 0) {
            list2 = mHYPreRequestInfo.customParams;
        }
        java.util.List list5 = list2;
        if ((i & 8) != 0) {
            list3 = mHYPreRequestInfo.runtimeParams;
        }
        java.util.List list6 = list3;
        if ((i & 16) != 0) {
            list4 = mHYPreRequestInfo.constantParams;
        }
        return mHYPreRequestInfo.copy(list, requestMethod2, list5, list6, list4);
    }

    public static /* synthetic */ com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo toNetWorkRequestInfo$default(com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo, java.lang.String str, gt.InterfaceC0977a interfaceC0977a, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return mHYPreRequestInfo.toNetWorkRequestInfo(str, interfaceC0977a, str2);
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig> component1() {
        return this.url;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.RequestMethod component2() {
        return this.method;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> component3() {
        return this.customParams;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> component4() {
        return this.runtimeParams;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig> component5() {
        return this.constantParams;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYPreRequestInfo copy(@D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig> list, @D60.l com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> list2, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> list3, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig> list4) {
        kotlin.jvm.internal.K.p(list, "url");
        kotlin.jvm.internal.K.p(requestMethod, "method");
        kotlin.jvm.internal.K.p(list2, "customParams");
        kotlin.jvm.internal.K.p(list3, "runtimeParams");
        kotlin.jvm.internal.K.p(list4, "constantParams");
        return new com.mihoyo.reactlibrary.bean.MHYPreRequestInfo(list, requestMethod, list2, list3, list4);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.reactlibrary.bean.MHYPreRequestInfo)) {
            return false;
        }
        com.mihoyo.reactlibrary.bean.MHYPreRequestInfo mHYPreRequestInfo = (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo) obj;
        return kotlin.jvm.internal.K.g(this.url, mHYPreRequestInfo.url) && this.method == mHYPreRequestInfo.method && kotlin.jvm.internal.K.g(this.customParams, mHYPreRequestInfo.customParams) && kotlin.jvm.internal.K.g(this.runtimeParams, mHYPreRequestInfo.runtimeParams) && kotlin.jvm.internal.K.g(this.constantParams, mHYPreRequestInfo.constantParams);
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig> getConstantParams() {
        return this.constantParams;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> getCustomParams() {
        return this.customParams;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.RequestMethod getMethod() {
        return this.method;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> getRuntimeParams() {
        return this.runtimeParams;
    }

    @D60.l
    public final java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig> getUrl() {
        return this.url;
    }

    @D60.m
    public final java.lang.String getUrlByEnv(@D60.l java.lang.String str) {
        java.lang.Object next;
        kotlin.jvm.internal.K.p(str, "envKey");
        java.util.Iterator<T> it = this.url.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.K.g(((com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig) next).getKey(), str)) {
                break;
            }
        }
        com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig envConfig = (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig) next;
        if (envConfig != null) {
            return envConfig.getValue();
        }
        return null;
    }

    public int hashCode() {
        return (((((((this.url.hashCode() * 31) + this.method.hashCode()) * 31) + this.customParams.hashCode()) * 31) + this.runtimeParams.hashCode()) * 31) + this.constantParams.hashCode();
    }

    public final boolean isValid() {
        return !this.url.isEmpty();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    @D60.m
    public final com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo toNetWorkRequestInfo(@D60.l java.lang.String str, @D60.l gt.InterfaceC0977a interfaceC0977a, @D60.l java.lang.String str2) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "envKey");
        kotlin.jvm.internal.K.p(interfaceC0977a, "transformer");
        kotlin.jvm.internal.K.p(str2, ht.c.c);
        java.lang.String urlByEnv = getUrlByEnv(str);
        if (urlByEnv == null) {
            return null;
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        for (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig dynamicParamConfig : this.customParams) {
            java.lang.String strO3 = interfaceC0977a.o3(dynamicParamConfig.getOriginKey());
            if (strO3 != null) {
                int i = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.WhenMappings.$EnumSwitchMapping$0[dynamicParamConfig.getPosition().ordinal()];
                if (i == 1) {
                    linkedHashMap.put(dynamicParamConfig.getRequestKey(), strO3);
                } else {
                    if (i != 2) {
                        throw new Ky.J();
                    }
                    linkedHashMap2.put(dynamicParamConfig.getRequestKey(), strO3);
                }
            }
        }
        for (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig dynamicParamConfig2 : this.runtimeParams) {
            java.lang.String strM2 = interfaceC0977a.m2(dynamicParamConfig2.getOriginKey());
            if (strM2 != null) {
                int i2 = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.WhenMappings.$EnumSwitchMapping$0[dynamicParamConfig2.getPosition().ordinal()];
                if (i2 == 1) {
                    linkedHashMap.put(dynamicParamConfig2.getRequestKey(), strM2);
                } else {
                    if (i2 != 2) {
                        throw new Ky.J();
                    }
                    linkedHashMap2.put(dynamicParamConfig2.getRequestKey(), strM2.toString());
                }
            }
        }
        for (com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig constantParamConfig : this.constantParams) {
            int i3 = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.WhenMappings.$EnumSwitchMapping$0[constantParamConfig.getPosition().ordinal()];
            if (i3 == 1) {
                int i4 = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.WhenMappings.$EnumSwitchMapping$1[constantParamConfig.getParamsType().ordinal()];
                if (i4 == 1) {
                    java.lang.String stringValue = constantParamConfig.getStringValue();
                    linkedHashMap.put(constantParamConfig.getKey(), stringValue != null ? stringValue : "");
                } else {
                    if (i4 != 2) {
                        throw new Ky.J();
                    }
                    org.json.JSONArray jSONArrayValue = constantParamConfig.getJSONArrayValue();
                    if (jSONArrayValue == null) {
                        jSONArrayValue = new org.json.JSONArray();
                    }
                    linkedHashMap.put(constantParamConfig.getKey(), jSONArrayValue);
                }
            } else {
                if (i3 != 2) {
                    throw new Ky.J();
                }
                int i5 = com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.WhenMappings.$EnumSwitchMapping$1[constantParamConfig.getParamsType().ordinal()];
                if (i5 == 1) {
                    java.lang.String stringValue2 = constantParamConfig.getStringValue();
                    linkedHashMap2.put(constantParamConfig.getKey(), stringValue2 != null ? stringValue2 : "");
                } else {
                    if (i5 != 2) {
                        throw new Ky.J();
                    }
                    org.json.JSONArray jSONArrayValue2 = constantParamConfig.getJSONArrayValue();
                    if (jSONArrayValue2 == null) {
                        jSONArrayValue2 = new org.json.JSONArray();
                    }
                    linkedHashMap2.put(constantParamConfig.getKey(), jSONArrayValue2.toString());
                }
            }
        }
        return new com.mihoyo.reactlibrary.bean.MHYNetWorkRequestInfo(urlByEnv, linkedHashMap, linkedHashMap2, str2, this.method);
    }

    @D60.l
    public java.lang.String toString() {
        return "MHYPreRequestInfo(url=" + this.url + ", method=" + this.method + ", customParams=" + this.customParams + ", runtimeParams=" + this.runtimeParams + ", constantParams=" + this.constantParams + ")";
    }

    public MHYPreRequestInfo(@D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.EnvConfig> list, @D60.l com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> list2, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.DynamicParamConfig> list3, @D60.l java.util.List<com.mihoyo.reactlibrary.bean.MHYPreRequestInfo.ConstantParamConfig> list4) {
        kotlin.jvm.internal.K.p(list, "url");
        kotlin.jvm.internal.K.p(requestMethod, "method");
        kotlin.jvm.internal.K.p(list2, "customParams");
        kotlin.jvm.internal.K.p(list3, "runtimeParams");
        kotlin.jvm.internal.K.p(list4, "constantParams");
        this.url = list;
        this.method = requestMethod;
        this.customParams = list2;
        this.runtimeParams = list3;
        this.constantParams = list4;
    }

    public /* synthetic */ MHYPreRequestInfo(java.util.List list, com.mihoyo.reactlibrary.bean.RequestMethod requestMethod, java.util.List list2, java.util.List list3, java.util.List list4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Ny.H.H() : list, (i & 2) != 0 ? com.mihoyo.reactlibrary.bean.RequestMethod.GET : requestMethod, (i & 4) != 0 ? Ny.H.H() : list2, (i & 8) != 0 ? Ny.H.H() : list3, (i & 16) != 0 ? Ny.H.H() : list4);
    }
}

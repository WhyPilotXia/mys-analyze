package Et;

@kotlin.jvm.internal.r0({"SMAP\nHoYoFlagEvaluator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoFlagEvaluator.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoFlagEvaluator\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n384#2,7:182\n384#2,7:189\n295#3,2:196\n295#3,2:198\n1#4:200\n*S KotlinDebug\n*F\n+ 1 HoYoFlagEvaluator.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoFlagEvaluator\n*L\n57#1:182,7\n84#1:189,7\n89#1:196,2\n98#1:198,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public final java.lang.Object a = new java.lang.Object();

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Integer> b = new java.util.HashMap<>();

    public final void a() {
        synchronized (this.a) {
            this.b.clear();
            Ky.N0 n0 = Ky.N0.a;
        }
    }

    public final int b(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "bucketKey");
        kotlin.jvm.internal.K.p(str2, "flagKey");
        Et.d dVar = Et.d.a;
        return (int) ((Et.d.c(dVar, JA.K.X1(str + str2), 0, 2, null) & 4294967295L) % 100);
    }

    @D60.m
    public final java.lang.String c(@D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        kotlin.jvm.internal.K.p(hoYoFlagConfig, "flag");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        return e(hoYoFlagConfig, hoYoEvaluationContext).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail d(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        int iIntValue;
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup;
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup next;
        java.lang.String strResolveBucketKey$hoyo_featureflag_release = hoYoEvaluationContext.resolveBucketKey$hoyo_featureflag_release();
        synchronized (this.a) {
            try {
                java.util.HashMap<java.lang.String, java.lang.Integer> map = this.b;
                java.lang.String key = hoYoFlagConfig.getKey();
                java.lang.Integer numValueOf = map.get(key);
                if (numValueOf == null) {
                    numValueOf = java.lang.Integer.valueOf(b(strResolveBucketKey$hoyo_featureflag_release, hoYoFlagConfig.getKey()));
                    map.put(key, numValueOf);
                }
                iIntValue = numValueOf.intValue();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        java.util.Iterator it = hoYoFlagConfig.getGroups().iterator();
        while (true) {
            hoYoFlagGroup = null;
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            if (((com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) next).s().contains(strResolveBucketKey$hoyo_featureflag_release)) {
                break;
            }
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup2 = next;
        if (hoYoFlagGroup2 != null) {
            return h(hoYoFlagConfig, hoYoFlagGroup2, iIntValue, strResolveBucketKey$hoyo_featureflag_release, com.mihoyo.sdk.featureflag.HoYoMatchReason.WHITELIST_HIT);
        }
        if (!Et.a.a.b(hoYoFlagConfig.getConditions(), hoYoEvaluationContext)) {
            return i(hoYoFlagConfig, iIntValue, strResolveBucketKey$hoyo_featureflag_release, com.mihoyo.sdk.featureflag.HoYoMatchReason.CONDITION_NOT_MET);
        }
        java.util.Iterator it2 = hoYoFlagConfig.getGroups().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ?? next2 = it2.next();
            if (((com.mihoyo.sdk.featureflag.model.HoYoFlagGroup) next2).h(iIntValue)) {
                hoYoFlagGroup = next2;
                break;
            }
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup3 = hoYoFlagGroup;
        return hoYoFlagGroup3 != null ? h(hoYoFlagConfig, hoYoFlagGroup3, iIntValue, strResolveBucketKey$hoyo_featureflag_release, com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_HIT) : i(hoYoFlagConfig, iIntValue, strResolveBucketKey$hoyo_featureflag_release, com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_MISS);
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail e(@D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        int iIntValue;
        kotlin.jvm.internal.K.p(hoYoFlagConfig, "flag");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        if (hoYoFlagConfig.isGroupedProtocol()) {
            return d(hoYoFlagConfig, hoYoEvaluationContext);
        }
        if (hoYoFlagConfig.isFullLaunch()) {
            return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(hoYoFlagConfig.getKey(), hoYoFlagConfig.getValue(), -1, "", com.mihoyo.sdk.featureflag.HoYoMatchReason.FULLLAUNCH, 100, null, null, null, null, 960, null);
        }
        java.lang.String strResolveBucketKey$hoyo_featureflag_release = hoYoEvaluationContext.resolveBucketKey$hoyo_featureflag_release();
        synchronized (this.a) {
            try {
                java.util.HashMap<java.lang.String, java.lang.Integer> map = this.b;
                java.lang.String key = hoYoFlagConfig.getKey();
                java.lang.Integer numValueOf = map.get(key);
                if (numValueOf == null) {
                    numValueOf = java.lang.Integer.valueOf(b(strResolveBucketKey$hoyo_featureflag_release, hoYoFlagConfig.getKey()));
                    map.put(key, numValueOf);
                }
                iIntValue = numValueOf.intValue();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (hoYoFlagConfig.getWhitelist().contains(strResolveBucketKey$hoyo_featureflag_release)) {
            return g(hoYoFlagConfig, iIntValue, strResolveBucketKey$hoyo_featureflag_release, hoYoFlagConfig.getValue(), com.mihoyo.sdk.featureflag.HoYoMatchReason.WHITELIST_HIT);
        }
        if (!Et.a.a.b(hoYoFlagConfig.getConditions(), hoYoEvaluationContext)) {
            return g(hoYoFlagConfig, iIntValue, strResolveBucketKey$hoyo_featureflag_release, null, com.mihoyo.sdk.featureflag.HoYoMatchReason.CONDITION_NOT_MET);
        }
        boolean z = iIntValue < hoYoFlagConfig.getPercentage();
        return g(hoYoFlagConfig, iIntValue, strResolveBucketKey$hoyo_featureflag_release, z ? hoYoFlagConfig.getValue() : null, z ? com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_HIT : com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_MISS);
    }

    public final java.lang.String f(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup) {
        java.lang.String flagId = hoYoFlagConfig.getFlagId();
        if (flagId.length() == 0 || hoYoFlagGroup.n() <= 0) {
            return null;
        }
        return "ff_" + flagId + '_' + hoYoFlagGroup.n();
    }

    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail g(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, int i, java.lang.String str, java.lang.String str2, com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason) {
        return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(hoYoFlagConfig.getKey(), str2, i, str, hoYoMatchReason, hoYoFlagConfig.getPercentage(), null, null, null, null, 960, null);
    }

    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail h(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, com.mihoyo.sdk.featureflag.model.HoYoFlagGroup hoYoFlagGroup, int i, java.lang.String str, com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason) {
        java.lang.String key = hoYoFlagConfig.getKey();
        java.lang.String strR = hoYoFlagGroup.r();
        int iQ = hoYoFlagGroup.q();
        java.lang.String flagId = hoYoFlagConfig.getFlagId();
        if (flagId.length() == 0) {
            flagId = null;
        }
        return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(key, strR, i, str, hoYoMatchReason, iQ, flagId, hoYoFlagGroup.p(), java.lang.Integer.valueOf(hoYoFlagGroup.n()), f(hoYoFlagConfig, hoYoFlagGroup));
    }

    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail i(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig hoYoFlagConfig, int i, java.lang.String str, com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason) {
        java.lang.String key = hoYoFlagConfig.getKey();
        java.lang.String flagId = hoYoFlagConfig.getFlagId();
        if (flagId.length() == 0) {
            flagId = null;
        }
        return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(key, null, i, str, hoYoMatchReason, 0, flagId, null, null, null, 896, null);
    }
}

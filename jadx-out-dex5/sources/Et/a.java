package Et;

@kotlin.jvm.internal.r0({"SMAP\nHoYoConditionMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoConditionMatcher.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoConditionMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1740#2,3:68\n1563#2:71\n1634#2,3:72\n*S KotlinDebug\n*F\n+ 1 HoYoConditionMatcher.kt\ncom/mihoyo/sdk/featureflag/evaluator/HoYoConditionMatcher\n*L\n19#1:68,3\n29#1:71\n29#1:72,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {

    @D60.l
    public static final Et.a a = new Et.a();

    public final boolean a(@D60.l com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        java.util.List<java.lang.String> values;
        kotlin.jvm.internal.K.p(hoYoCondition, "condition");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        java.lang.String strResolveField$hoyo_featureflag_release = hoYoEvaluationContext.resolveField$hoyo_featureflag_release(hoYoCondition.getField());
        if (strResolveField$hoyo_featureflag_release == null) {
            return false;
        }
        java.lang.String op = hoYoCondition.getOp();
        switch (op.hashCode()) {
            case -1039699439:
                if (!op.equals("not_in")) {
                    return false;
                }
                java.util.List<java.lang.String> values2 = hoYoCondition.getValues();
                if (values2 != null && values2.contains(strResolveField$hoyo_featureflag_release)) {
                    return false;
                }
                break;
            case 3244:
                if (op.equals("eq")) {
                    return kotlin.jvm.internal.K.g(strResolveField$hoyo_featureflag_release, hoYoCondition.getValue());
                }
                return false;
            case 3309:
                if (!op.equals("gt")) {
                    return false;
                }
                Et.c cVar = Et.c.a;
                java.lang.String value = hoYoCondition.getValue();
                if (cVar.a(strResolveField$hoyo_featureflag_release, value != null ? value : "") <= 0) {
                    return false;
                }
                break;
            case 3365:
                if (!op.equals("in") || (values = hoYoCondition.getValues()) == null || !values.contains(strResolveField$hoyo_featureflag_release)) {
                    return false;
                }
                break;
            case 3464:
                if (!op.equals("lt")) {
                    return false;
                }
                Et.c cVar2 = Et.c.a;
                java.lang.String value2 = hoYoCondition.getValue();
                if (cVar2.a(strResolveField$hoyo_featureflag_release, value2 != null ? value2 : "") >= 0) {
                    return false;
                }
                break;
            case 102680:
                if (!op.equals("gte")) {
                    return false;
                }
                Et.c cVar3 = Et.c.a;
                java.lang.String value3 = hoYoCondition.getValue();
                if (cVar3.a(strResolveField$hoyo_featureflag_release, value3 != null ? value3 : "") < 0) {
                    return false;
                }
                break;
            case 107485:
                if (!op.equals("lte")) {
                    return false;
                }
                Et.c cVar4 = Et.c.a;
                java.lang.String value4 = hoYoCondition.getValue();
                if (cVar4.a(strResolveField$hoyo_featureflag_release, value4 != null ? value4 : "") > 0) {
                    return false;
                }
                break;
            case 108954:
                if (!op.equals("neq") || kotlin.jvm.internal.K.g(strResolveField$hoyo_featureflag_release, hoYoCondition.getValue())) {
                    return false;
                }
                break;
            default:
                return false;
        }
        return true;
    }

    public final boolean b(@D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        kotlin.jvm.internal.K.p(list, "conditions");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list2 = list;
        if ((list2 instanceof java.util.Collection) && list2.isEmpty()) {
            return true;
        }
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (!a.a((com.mihoyo.sdk.featureflag.model.HoYoCondition) it.next(), hoYoEvaluationContext)) {
                return false;
            }
        }
        return true;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> c(@D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list, @D60.l com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext) {
        java.lang.String value;
        kotlin.jvm.internal.K.p(list, "conditions");
        kotlin.jvm.internal.K.p(hoYoEvaluationContext, "context");
        java.util.List<com.mihoyo.sdk.featureflag.model.HoYoCondition> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
        for (com.mihoyo.sdk.featureflag.model.HoYoCondition hoYoCondition : list2) {
            java.lang.String strResolveField$hoyo_featureflag_release = hoYoEvaluationContext.resolveField$hoyo_featureflag_release(hoYoCondition.getField());
            boolean zA = a.a(hoYoCondition, hoYoEvaluationContext);
            if (hoYoCondition.getValues() != null) {
                java.util.List<java.lang.String> values = hoYoCondition.getValues();
                kotlin.jvm.internal.K.m(values);
                value = Ny.S.p3(values, org.slf4j.helpers.c.f, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
            } else if (hoYoCondition.getValue() != null) {
                value = hoYoCondition.getValue();
                kotlin.jvm.internal.K.m(value);
            } else {
                value = "";
            }
            arrayList.add(new com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult(hoYoCondition.getField(), hoYoCondition.getOp(), value, strResolveField$hoyo_featureflag_release, zA));
        }
        return arrayList;
    }
}

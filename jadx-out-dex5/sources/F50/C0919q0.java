package f50;

@Lw.m
/* renamed from: f50.q0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0919q0 extends f50.AbstractC0925t0<java.lang.Boolean> {
    public C0919q0(org.chromium.base.FeatureMap featureMap, java.lang.String featureName, java.lang.String paramName, boolean defaultValue) {
        super(featureMap, featureName, paramName, java.lang.Boolean.valueOf(defaultValue));
    }

    public boolean c() {
        return a().booleanValue();
    }

    @Override // f50.AbstractC0925t0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public java.lang.Boolean b() {
        return java.lang.Boolean.valueOf(this.mFeatureMap.getFieldTrialParamByFeatureAsBoolean(this.mFeatureName, this.mParamName, ((java.lang.Boolean) this.mDefaultValue).booleanValue()));
    }
}

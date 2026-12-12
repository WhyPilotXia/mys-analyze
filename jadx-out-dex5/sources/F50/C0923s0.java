package f50;

@Lw.m
/* renamed from: f50.s0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0923s0 extends f50.AbstractC0925t0<java.lang.Integer> {
    public C0923s0(org.chromium.base.FeatureMap featureMap, java.lang.String featureName, java.lang.String paramName, int defaultValue) {
        super(featureMap, featureName, paramName, java.lang.Integer.valueOf(defaultValue));
    }

    public int c() {
        return a().intValue();
    }

    @Override // f50.AbstractC0925t0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public java.lang.Integer b() {
        return java.lang.Integer.valueOf(this.mFeatureMap.getFieldTrialParamByFeatureAsInt(this.mFeatureName, this.mParamName, ((java.lang.Integer) this.mDefaultValue).intValue()));
    }
}

package f50;

@Lw.m
/* renamed from: f50.t0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0925t0<T> extends org.chromium.base.FeatureParam<T> {
    public AbstractC0925t0(org.chromium.base.FeatureMap featureMap, java.lang.String featureName, java.lang.String paramName, T defaultValue) {
        super(featureMap, featureName, paramName, defaultValue);
    }

    public T a() {
        if (this.mInMemoryCachedValue != null) {
            return (T) this.mInMemoryCachedValue;
        }
        if (org.chromium.base.FeatureOverrides.hasTestParam(this.mFeatureName, this.mParamName)) {
            return b();
        }
        if (!org.chromium.base.FeatureList.isNativeInitialized()) {
            return (T) this.mDefaultValue;
        }
        this.mInMemoryCachedValue = b();
        return (T) this.mInMemoryCachedValue;
    }

    public abstract T b();
}

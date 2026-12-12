package f50;

@Lw.m
/* renamed from: f50.r0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0921r0 extends f50.AbstractC0885Z {
    public final boolean e;
    public java.lang.Boolean f;

    public C0921r0(org.chromium.base.FeatureMap featureMap, java.lang.String featureName, boolean defaultValue) {
        super(featureMap, featureName);
        this.e = defaultValue;
    }

    @Override // f50.AbstractC0885Z
    public void b() {
        this.f = null;
    }

    @Override // f50.AbstractC0885Z
    public boolean e() {
        java.lang.Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (org.chromium.base.FeatureOverrides.hasTestFeature(this.b)) {
            return this.a.isEnabledInNative(this.b);
        }
        if (!org.chromium.base.FeatureList.isNativeInitialized()) {
            return this.e;
        }
        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(this.a.isEnabledInNative(this.b));
        this.f = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public f50.C0919q0 i(java.lang.String paramName, boolean defaultValue) {
        return new f50.C0919q0(this.a, this.b, paramName, defaultValue);
    }

    public f50.C0923s0 j(java.lang.String paramName, int defaultValue) {
        return new f50.C0923s0(this.a, this.b, paramName, defaultValue);
    }
}

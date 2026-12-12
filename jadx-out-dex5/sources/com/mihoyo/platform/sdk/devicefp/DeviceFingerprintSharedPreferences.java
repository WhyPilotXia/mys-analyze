package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DeviceFingerprintSharedPreferences {

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences INSTANCE = new com.mihoyo.platform.sdk.devicefp.DeviceFingerprintSharedPreferences();

    private DeviceFingerprintSharedPreferences() {
    }

    private final android.content.SharedPreferences openSharePreference(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("combo_device_fingerprint", 0);
        kotlin.jvm.internal.K.o(sharedPreferences, "context.getSharedPrefere…t\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    private final java.lang.String random(int i) {
        if (i < 2) {
            throw new java.lang.RuntimeException("length cannot less than 2");
        }
        java.util.Random random = new java.util.Random();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(random.nextInt(9) + 1));
        int i2 = i - 2;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                sb.append(random.nextInt(10));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "stringBuilder.toString()");
        return string;
    }

    public final void clear(@D60.l android.content.Context context) {
        android.content.SharedPreferences.Editor editorClear;
        kotlin.jvm.internal.K.p(context, "context");
        android.content.SharedPreferences.Editor editorEdit = openSharePreference(context).edit();
        if (editorEdit == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    @D60.m
    public final java.lang.String getDeviceFingerprint(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return openSharePreference(context).getString("fp", null);
    }

    @D60.m
    public final java.lang.String getSeedId(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return openSharePreference(context).getString("seed", null);
    }

    @D60.l
    public final java.lang.String newDefaultDeviceId() {
        return random(10);
    }

    @D60.l
    public final java.lang.String newErrorDeviceId() {
        return random(11);
    }

    @D60.l
    public final java.lang.String newSeedId() throws org.json.JSONException {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("seedId", java.util.UUID.randomUUID().toString());
        jSONObject.put("seedTime", java.lang.String.valueOf(java.lang.System.currentTimeMillis()));
        java.lang.String string = jSONObject.toString();
        kotlin.jvm.internal.K.o(string, "seedObject.toString()");
        return string;
    }

    public final void saveDeviceFingerprint(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "fingerprint");
        openSharePreference(context).edit().putString("fp", str).apply();
    }

    public final void saveSeedId(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "id");
        openSharePreference(context).edit().putString("seed", str).apply();
    }
}

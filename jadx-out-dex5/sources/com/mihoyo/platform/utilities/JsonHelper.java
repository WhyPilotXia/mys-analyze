package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class JsonHelper {

    @D60.l
    public static final com.mihoyo.platform.utilities.JsonHelper INSTANCE = new com.mihoyo.platform.utilities.JsonHelper();

    @D60.l
    private static final kotlin.Lazy gson$delegate = Ky.G.c(com.mihoyo.platform.utilities.JsonHelper$gson$2.INSTANCE);

    private JsonHelper() {
    }

    private final com.google.gson.Gson getGson() {
        return (com.google.gson.Gson) gson$delegate.getValue();
    }

    @D60.m
    public final <T> T fromJSON(@D60.m java.lang.String str, @D60.m java.lang.Class<T> cls) {
        try {
            return (T) getGson().fromJson(str, cls);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @D60.l
    public final java.lang.String toJSONString(@D60.m java.lang.Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            java.lang.String json = getGson().toJson(obj);
            kotlin.jvm.internal.K.o(json, "{\n            gson.toJson(any)\n        }");
            return json;
        } catch (java.lang.Exception unused) {
            return "";
        }
    }

    @D60.l
    public final <T> java.util.List<T> toList(@D60.m java.lang.String str, @D60.m java.lang.Class<T> cls) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            java.util.Iterator it = com.google.gson.JsonParser.parseString(str).getAsJsonArray().iterator();
            while (it.hasNext()) {
                arrayList.add(new com.google.gson.Gson().fromJson((com.google.gson.JsonElement) it.next(), cls));
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    @D60.m
    public final <T> java.util.Map<java.lang.String, T> toMaps(@D60.m java.lang.String str) {
        try {
            return (java.util.Map) new com.google.gson.Gson().fromJson(str, new com.mihoyo.platform.utilities.GsonTypeToken().getType());
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}

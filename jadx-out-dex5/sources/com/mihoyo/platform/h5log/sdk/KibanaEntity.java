package com.mihoyo.platform.h5log.sdk;

@com.mihoyo.platform.h5log.sdk.db.annotation.Table(name = com.mihoyo.platform.h5log.sdk.db.DbUtils.DB_TABLE_NAME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class KibanaEntity {

    @D60.l
    public static final com.mihoyo.platform.h5log.sdk.KibanaEntity.Companion Companion = new com.mihoyo.platform.h5log.sdk.KibanaEntity.Companion(null);
    public static final int TYPE_BOOLEAN = 3;
    public static final int TYPE_INT = 0;
    public static final int TYPE_LONG = 2;
    public static final int TYPE_STRING = 1;

    @com.mihoyo.platform.utilities.AESFiled
    @D60.m
    @com.mihoyo.platform.h5log.sdk.db.annotation.Column(column = "data")
    private java.lang.String data = "";

    @com.mihoyo.platform.h5log.sdk.db.annotation.Id
    @com.mihoyo.platform.h5log.sdk.db.annotation.Column(column = "id")
    @com.mihoyo.platform.h5log.sdk.db.annotation.Unique
    private int id;

    @com.mihoyo.platform.h5log.sdk.db.annotation.Column(column = "is_aes")
    private boolean isAes;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.util.Map<java.lang.String, java.lang.Integer> getCol() {
            java.util.HashMap map = new java.util.HashMap();
            map.put("id", 0);
            map.put("data", 1);
            map.put("is_aes", 3);
            return map;
        }

        private Companion() {
        }
    }

    @D60.m
    public final java.lang.String getData() {
        return this.data;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean isAes() {
        return this.isAes;
    }

    public final void setAes(boolean z) {
        this.isAes = z;
    }

    public final void setData(@D60.m java.lang.String str) {
        this.data = str;
    }

    public final void setId(int i) {
        this.id = i;
    }
}

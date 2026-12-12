package com.mihoyo.platform.h5log.sdk.db.annotation;

@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface Finder {
    java.lang.String targetColumn();

    java.lang.String valueColumn();
}

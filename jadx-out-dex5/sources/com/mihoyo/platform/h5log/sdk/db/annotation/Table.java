package com.mihoyo.platform.h5log.sdk.db.annotation;

@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface Table {
    java.lang.String execAfterTableCreated() default "";

    java.lang.String name() default "";
}

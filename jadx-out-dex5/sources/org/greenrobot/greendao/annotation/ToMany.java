package org.greenrobot.greendao.annotation;

@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface ToMany {
    org.greenrobot.greendao.annotation.JoinProperty[] joinProperties() default {};

    java.lang.String referencedJoinProperty() default "";
}

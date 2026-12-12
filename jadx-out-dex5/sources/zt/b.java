package zt;

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface b {
    java.lang.String[] dependencies() default {};

    java.lang.String description() default "";

    yt.m env();

    java.lang.String id();

    int[] step();
}

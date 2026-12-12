package zt;

@Ly.f(allowedTargets = {Ly.b.CLASS})
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface d {
    java.lang.String description() default "";

    java.lang.String name();

    boolean singleton();

    java.lang.Class<?> value();
}

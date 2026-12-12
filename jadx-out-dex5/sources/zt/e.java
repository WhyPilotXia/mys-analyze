package zt;

@Ly.f(allowedTargets = {Ly.b.CLASS})
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface e {
    java.lang.String description() default "";

    java.lang.Class<? extends yt.i> downgradeParamsResolver() default yt.c.class;

    java.lang.Class<? extends yt.l>[] interceptors() default {};

    java.lang.String[] paths();

    java.lang.String routeName();
}

package D60;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface e {
    @D60.k
    java.lang.String mutates() default "";

    boolean pure() default false;

    @D60.k
    java.lang.String value() default "";
}

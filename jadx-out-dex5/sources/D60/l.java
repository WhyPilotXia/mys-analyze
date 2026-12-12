package D60;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.LOCAL_VARIABLE, java.lang.annotation.ElementType.TYPE_USE})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface l {
    java.lang.Class<? extends java.lang.Exception> exception() default java.lang.Exception.class;

    java.lang.String value() default "";
}

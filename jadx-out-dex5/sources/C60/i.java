package C60;

@C60.d("RegExp")
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.LOCAL_VARIABLE, java.lang.annotation.ElementType.ANNOTATION_TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface i {
    @D60.k
    java.lang.String prefix() default "";

    @D60.k
    java.lang.String suffix() default "";
}

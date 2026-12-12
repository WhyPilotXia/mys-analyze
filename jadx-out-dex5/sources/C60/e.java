package C60;

@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.LOCAL_VARIABLE, java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface e {
    long[] flags() default {};

    java.lang.Class<?> flagsFromClass() default void.class;

    long[] intValues() default {};

    @D60.k
    java.lang.String[] stringValues() default {};

    java.lang.Class<?> valuesFromClass() default void.class;
}

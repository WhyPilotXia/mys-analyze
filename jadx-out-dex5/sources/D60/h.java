package D60;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.LOCAL_VARIABLE, java.lang.annotation.ElementType.TYPE_USE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.PACKAGE})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface h {

    public enum a {
        NotSpecified,
        Title,
        Sentence
    }

    D60.h.a capitalization() default D60.h.a.NotSpecified;
}

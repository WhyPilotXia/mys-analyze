package C60;

@java.lang.annotation.Target({java.lang.annotation.ElementType.PARAMETER, java.lang.annotation.ElementType.METHOD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface a {
    public static final java.lang.String e = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";
    public static final java.lang.String f = "this";
    public static final java.lang.String g = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";
    public static final java.lang.String h = "The return value of this method";
    public static final java.lang.String i = "this";

    java.lang.String source() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    boolean sourceIsContainer() default false;

    java.lang.String target() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    boolean targetIsContainer() default false;
}

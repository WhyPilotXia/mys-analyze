package D60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
    public @interface a {
        @C60.d(prefix = "class Renderer{Object[] $childrenArray(){return ", suffix = ";}}", value = "JAVA")
        @D60.k
        java.lang.String childrenArray() default "";

        @C60.d(prefix = "class Renderer{boolean $hasChildren(){return ", suffix = ";}}", value = "JAVA")
        @D60.k
        java.lang.String hasChildren() default "";

        @C60.d(prefix = "class Renderer{String $text(){return ", suffix = ";}}", value = "JAVA")
        @D60.k
        java.lang.String text() default "";
    }

    public f() {
        throw new java.lang.AssertionError("Debug should not be instantiated");
    }
}

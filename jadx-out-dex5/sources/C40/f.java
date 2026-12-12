package C40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Repeatable(C40.f.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface f {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface a {
        C40.f[] value();
    }

    java.lang.String[] methods();

    java.lang.String[] value();
}

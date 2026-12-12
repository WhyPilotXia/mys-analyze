package C40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@e50.x(qualifier = C40.a.class)
@java.lang.annotation.Repeatable(C40.d.a.class)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface d {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @e50.x(qualifier = C40.a.class)
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface a {
        C40.d[] value();
    }

    @e50.InterfaceC0756A("value")
    java.lang.String[] methods();

    java.lang.String[] value();
}

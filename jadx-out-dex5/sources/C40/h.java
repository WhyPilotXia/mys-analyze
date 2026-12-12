package C40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.y(qualifier = C40.a.class)
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(C40.h.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface h {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.y(qualifier = C40.a.class)
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    public @interface a {
        C40.h[] value();
    }

    @e50.InterfaceC0756A("value")
    java.lang.String[] methods();

    java.lang.String[] value();
}

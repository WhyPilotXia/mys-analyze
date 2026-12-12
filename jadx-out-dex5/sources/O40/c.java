package O40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(O40.c.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@e50.InterfaceC0764c(qualifier = O40.f.class)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface c {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @e50.InterfaceC0764c(qualifier = O40.f.class)
    public @interface a {
        O40.c[] value();
    }

    java.lang.String[] expression();

    @e50.r
    @e50.InterfaceC0756A("value")
    java.lang.String[] map();

    boolean result();
}

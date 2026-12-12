package C40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(C40.e.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@e50.InterfaceC0764c(qualifier = C40.a.class)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface e {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @e50.InterfaceC0764c(qualifier = C40.a.class)
    public @interface a {
        C40.e[] value();
    }

    java.lang.String[] expression();

    @e50.InterfaceC0756A("value")
    java.lang.String[] methods();

    boolean result();
}

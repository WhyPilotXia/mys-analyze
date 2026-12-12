package M40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(M40.b.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@e50.InterfaceC0764c(qualifier = M40.h.class)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface b {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @e50.InterfaceC0764c(qualifier = M40.h.class)
    public @interface a {
        M40.b[] value();
    }

    java.lang.String[] expression();

    boolean result();
}

package c50;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(c50.InterfaceC0558g.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@e50.InterfaceC0764c(qualifier = c50.InterfaceC0566o.class)
/* renamed from: c50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface InterfaceC0558g {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @e50.InterfaceC0764c(qualifier = c50.InterfaceC0566o.class)
    /* renamed from: c50.g$a */
    public @interface a {
        c50.InterfaceC0558g[] value();
    }

    java.lang.String[] expression();

    boolean result();

    @e50.InterfaceC0756A("value")
    int targetValue() default 0;
}

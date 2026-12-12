package X40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@e50.x(qualifier = X40.b.class)
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(X40.a.InterfaceC0077a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface a {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @e50.x(qualifier = X40.b.class)
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    /* renamed from: X40.a$a, reason: collision with other inner class name */
    public @interface InterfaceC0077a {
        X40.a[] value();
    }

    @e50.InterfaceC0756A("value")
    java.lang.String[] fields();

    java.lang.String[] value() default {"this"};
}

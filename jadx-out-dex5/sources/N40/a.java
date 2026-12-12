package N40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
@e50.p
@java.lang.annotation.Repeatable(N40.a.InterfaceC0053a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface a {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    /* renamed from: N40.a$a, reason: collision with other inner class name */
    public @interface InterfaceC0053a {
        N40.a[] value();
    }

    @e50.r
    java.lang.String value() default "this";
}

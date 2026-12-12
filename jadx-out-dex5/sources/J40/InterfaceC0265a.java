package J40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@e50.x(qualifier = J40.InterfaceC0273i.class)
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(J40.InterfaceC0265a.InterfaceC0038a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* renamed from: J40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface InterfaceC0265a {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @e50.x(qualifier = J40.InterfaceC0273i.class)
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    /* renamed from: J40.a$a, reason: collision with other inner class name */
    public @interface InterfaceC0038a {
        J40.InterfaceC0265a[] value();
    }

    @e50.r
    @e50.InterfaceC0756A("offset")
    java.lang.String[] offset() default {};

    @e50.r
    @e50.InterfaceC0756A("value")
    java.lang.String[] targetValue();

    @e50.r
    java.lang.String[] value();
}

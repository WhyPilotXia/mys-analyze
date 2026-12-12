package J40;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(J40.InterfaceC0266b.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@e50.InterfaceC0764c(qualifier = J40.InterfaceC0273i.class)
/* renamed from: J40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface InterfaceC0266b {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @e50.InterfaceC0764c(qualifier = J40.InterfaceC0273i.class)
    /* renamed from: J40.b$a */
    public @interface a {
        J40.InterfaceC0266b[] value();
    }

    java.lang.String[] expression();

    @e50.r
    @e50.InterfaceC0756A("offset")
    java.lang.String[] offset() default {};

    boolean result();

    @e50.r
    @e50.InterfaceC0756A("value")
    java.lang.String[] targetValue();
}

package e50;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
@e50.p
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(e50.InterfaceC0771j.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* renamed from: e50.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface InterfaceC0771j {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
    @e50.p
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    /* renamed from: e50.j$a */
    public @interface a {
        e50.InterfaceC0771j[] value();
    }

    java.lang.String[] expression();

    java.lang.Class<? extends java.lang.annotation.Annotation> qualifier();

    boolean result();
}

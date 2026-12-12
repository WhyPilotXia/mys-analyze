package e50;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@java.lang.annotation.Documented
@java.lang.annotation.Repeatable(e50.InterfaceC0759D.a.class)
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* renamed from: e50.D, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public @interface InterfaceC0759D {

    @java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    /* renamed from: e50.D$a */
    public @interface a {
        e50.InterfaceC0759D[] value();
    }

    java.lang.String[] expression();

    java.lang.Class<? extends java.lang.annotation.Annotation> qualifier();
}

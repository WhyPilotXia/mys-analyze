package m60;

/* renamed from: m60.C, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1141C {
    java.util.Optional<m60.F> a(java.util.Collection<m60.F> collection, java.util.stream.Stream<m60.F> stream) throws java.io.IOException;

    @java.lang.Deprecated
    default java.util.Optional<m60.F> b(java.util.Collection<m60.F> collection, java.util.Collection<m60.F> collection2) throws java.io.IOException {
        return a(collection, collection2.stream());
    }
}

package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface e {

    public enum a {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    J60.e.a a(H60.p pVar, int i);

    default J60.e.a b(H60.p pVar, int i) {
        return J60.e.a.CONTINUE;
    }
}

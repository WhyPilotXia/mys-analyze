package w50;

/* renamed from: w50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum EnumC1787g implements com.google.protobuf.Internal.EnumLite {
    DIRECT(0),
    HTTP(1),
    HTTPS(2);

    public static final int DIRECT_VALUE = 0;
    public static final int HTTPS_VALUE = 2;
    public static final int HTTP_VALUE = 1;
    private static final com.google.protobuf.Internal.EnumLiteMap<w50.EnumC1787g> internalValueMap = new com.google.protobuf.Internal.EnumLiteMap<w50.EnumC1787g>() { // from class: w50.g.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public w50.EnumC1787g findValueByNumber(int number) {
            return w50.EnumC1787g.forNumber(number);
        }
    };
    private final int value;

    /* renamed from: w50.g$b */
    public static final class b implements com.google.protobuf.Internal.EnumVerifier {
        public static final com.google.protobuf.Internal.EnumVerifier a = new w50.EnumC1787g.b();

        public boolean isInRange(int number) {
            return w50.EnumC1787g.forNumber(number) != null;
        }
    }

    EnumC1787g(int value) {
        this.value = value;
    }

    public static w50.EnumC1787g forNumber(int value) {
        if (value == 0) {
            return DIRECT;
        }
        if (value == 1) {
            return HTTP;
        }
        if (value != 2) {
            return null;
        }
        return HTTPS;
    }

    public static com.google.protobuf.Internal.EnumLiteMap<w50.EnumC1787g> internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.Internal.EnumVerifier internalGetVerifier() {
        return w50.EnumC1787g.b.a;
    }

    public final int getNumber() {
        return this.value;
    }

    @java.lang.Deprecated
    public static w50.EnumC1787g valueOf(int value) {
        return forNumber(value);
    }
}

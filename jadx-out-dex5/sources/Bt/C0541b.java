package bt;

/* renamed from: bt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0541b extends java.io.IOException {

    @D60.l
    public static final bt.C0541b.a c = new bt.C0541b.a(null);
    public static final int d = -1000;
    public static final int e = -1001;
    public static final int f = -1002;
    public static final int g = -1003;
    public static final int h = -1004;

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo a;
    public final int b;

    /* renamed from: bt.b$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0541b(@D60.l com.mihoyo.reactlibrary.bean.MHYDownLoadInfo mHYDownLoadInfo, int i, @D60.l java.lang.String str) {
        super(str);
        kotlin.jvm.internal.K.p(mHYDownLoadInfo, "info");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        this.a = mHYDownLoadInfo;
        this.b = i;
    }

    public final int a() {
        return this.b;
    }

    @D60.l
    public final com.mihoyo.reactlibrary.bean.MHYDownLoadInfo b() {
        return this.a;
    }
}

package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c implements java.util.Comparator<M30.b>, java.io.Serializable {
    public static final long b = 1;
    public final M30.a a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[M30.a.values().length];
            a = iArr;
            try {
                iArr[M30.a.ALPHA.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[M30.a.RED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[M30.a.GREEN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[M30.a.BLUE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    public c(M30.a aVar) {
        this.a = aVar;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(M30.b bVar, M30.b bVar2) {
        int i;
        int i2;
        int i3 = M30.c.a.a[this.a.ordinal()];
        if (i3 == 1) {
            i = bVar.c;
            i2 = bVar2.c;
        } else if (i3 == 2) {
            i = bVar.d;
            i2 = bVar2.d;
        } else if (i3 == 3) {
            i = bVar.e;
            i2 = bVar2.e;
        } else {
            if (i3 != 4) {
                return 0;
            }
            i = bVar.f;
            i2 = bVar2.f;
        }
        return i - i2;
    }
}

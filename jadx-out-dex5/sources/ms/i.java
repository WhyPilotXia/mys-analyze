package ms;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i {
    public static final int a = 0;

    @x0.v(parameters = 1)
    public static final class a extends ms.i {

        @D60.l
        public static final ms.i.a b = new ms.i.a();
        public static final int c = 0;

        public a() {
            super(null);
        }
    }

    @x0.v(parameters = 0)
    public static final class b extends ms.i {
        public static final int f = 8;

        @D60.l
        public final java.lang.String b;

        @D60.l
        public final java.util.ArrayList<ms.d> c;
        public final boolean d;

        @D60.l
        public final java.lang.String e;

        public b() {
            this(null, null, false, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ms.i.b f(ms.i.b bVar, java.lang.String str, java.util.ArrayList arrayList, boolean z, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = bVar.b;
            }
            if ((i & 2) != 0) {
                arrayList = bVar.c;
            }
            if ((i & 4) != 0) {
                z = bVar.d;
            }
            if ((i & 8) != 0) {
                str2 = bVar.e;
            }
            return bVar.e(str, arrayList, z, str2);
        }

        @D60.l
        public final java.lang.String a() {
            return this.b;
        }

        @D60.l
        public final java.util.ArrayList<ms.d> b() {
            return this.c;
        }

        public final boolean c() {
            return this.d;
        }

        @D60.l
        public final java.lang.String d() {
            return this.e;
        }

        @D60.l
        public final ms.i.b e(@D60.l java.lang.String str, @D60.l java.util.ArrayList<ms.d> arrayList, boolean z, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "scene");
            kotlin.jvm.internal.K.p(arrayList, "supportRoomType");
            kotlin.jvm.internal.K.p(str2, "titleText");
            return new ms.i.b(str, arrayList, z, str2);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ms.i.b)) {
                return false;
            }
            ms.i.b bVar = (ms.i.b) obj;
            return kotlin.jvm.internal.K.g(this.b, bVar.b) && kotlin.jvm.internal.K.g(this.c, bVar.c) && this.d == bVar.d && kotlin.jvm.internal.K.g(this.e, bVar.e);
        }

        @D60.l
        public final java.lang.String g() {
            return this.b;
        }

        @D60.l
        public final java.util.ArrayList<ms.d> h() {
            return this.c;
        }

        public int hashCode() {
            return (((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + java.lang.Boolean.hashCode(this.d)) * 31) + this.e.hashCode();
        }

        @D60.l
        public final java.lang.String i() {
            return this.e;
        }

        public final boolean j() {
            return this.d;
        }

        @D60.l
        public java.lang.String toString() {
            return "VillaSelectRoom(scene=" + this.b + ", supportRoomType=" + this.c + ", isNeedPublic=" + this.d + ", titleText=" + this.e + ")";
        }

        public /* synthetic */ b(java.lang.String str, java.util.ArrayList arrayList, boolean z, java.lang.String str2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new java.util.ArrayList() : arrayList, (i & 4) != 0 ? false : z, (i & 8) != 0 ? "" : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@D60.l java.lang.String str, @D60.l java.util.ArrayList<ms.d> arrayList, boolean z, @D60.l java.lang.String str2) {
            super(null);
            kotlin.jvm.internal.K.p(str, "scene");
            kotlin.jvm.internal.K.p(arrayList, "supportRoomType");
            kotlin.jvm.internal.K.p(str2, "titleText");
            this.b = str;
            this.c = arrayList;
            this.d = z;
            this.e = str2;
        }
    }

    public /* synthetic */ i(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public i() {
    }
}

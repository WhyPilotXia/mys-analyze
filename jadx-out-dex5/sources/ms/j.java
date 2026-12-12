package ms;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j {
    public static final int a = 0;

    @x0.v(parameters = 1)
    public static final class b extends ms.j {
        public static final int d = 0;

        @D60.l
        public final java.lang.String b;

        @D60.l
        public final java.lang.String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            super(null);
            kotlin.jvm.internal.K.p(str, "villaId");
            kotlin.jvm.internal.K.p(str2, "villaName");
            this.b = str;
            this.c = str2;
        }

        public static /* synthetic */ ms.j.b d(ms.j.b bVar, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = bVar.b;
            }
            if ((i & 2) != 0) {
                str2 = bVar.c;
            }
            return bVar.c(str, str2);
        }

        @D60.l
        public final java.lang.String a() {
            return this.b;
        }

        @D60.l
        public final java.lang.String b() {
            return this.c;
        }

        @D60.l
        public final ms.j.b c(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(str, "villaId");
            kotlin.jvm.internal.K.p(str2, "villaName");
            return new ms.j.b(str, str2);
        }

        @D60.l
        public final java.lang.String e() {
            return this.b;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ms.j.b)) {
                return false;
            }
            ms.j.b bVar = (ms.j.b) obj;
            return kotlin.jvm.internal.K.g(this.b, bVar.b) && kotlin.jvm.internal.K.g(this.c, bVar.c);
        }

        @D60.l
        public final java.lang.String f() {
            return this.c;
        }

        public int hashCode() {
            return (this.b.hashCode() * 31) + this.c.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "VillaSelectTarget(villaId=" + this.b + ", villaName=" + this.c + ")";
        }
    }

    public /* synthetic */ j(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @x0.v(parameters = 1)
    public static final class a extends ms.j {
        public static final int h = 0;

        @D60.l
        public final java.lang.String b;

        @D60.l
        public final java.lang.String c;

        @D60.l
        public final java.lang.String d;

        @D60.l
        public final java.lang.String e;

        @D60.l
        public final ms.d f;

        @D60.l
        public final java.lang.String g;

        public /* synthetic */ a(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, ms.d dVar, java.lang.String str5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, dVar, (i & 32) != 0 ? "" : str5);
        }

        public static /* synthetic */ ms.j.a h(ms.j.a aVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, ms.d dVar, java.lang.String str5, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = aVar.b;
            }
            if ((i & 2) != 0) {
                str2 = aVar.c;
            }
            java.lang.String str6 = str2;
            if ((i & 4) != 0) {
                str3 = aVar.d;
            }
            java.lang.String str7 = str3;
            if ((i & 8) != 0) {
                str4 = aVar.e;
            }
            java.lang.String str8 = str4;
            if ((i & 16) != 0) {
                dVar = aVar.f;
            }
            ms.d dVar2 = dVar;
            if ((i & 32) != 0) {
                str5 = aVar.g;
            }
            return aVar.g(str, str6, str7, str8, dVar2, str5);
        }

        @D60.l
        public final java.lang.String a() {
            return this.b;
        }

        @D60.l
        public final java.lang.String b() {
            return this.c;
        }

        @D60.l
        public final java.lang.String c() {
            return this.d;
        }

        @D60.l
        public final java.lang.String d() {
            return this.e;
        }

        @D60.l
        public final ms.d e() {
            return this.f;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ms.j.a)) {
                return false;
            }
            ms.j.a aVar = (ms.j.a) obj;
            return kotlin.jvm.internal.K.g(this.b, aVar.b) && kotlin.jvm.internal.K.g(this.c, aVar.c) && kotlin.jvm.internal.K.g(this.d, aVar.d) && kotlin.jvm.internal.K.g(this.e, aVar.e) && this.f == aVar.f && kotlin.jvm.internal.K.g(this.g, aVar.g);
        }

        @D60.l
        public final java.lang.String f() {
            return this.g;
        }

        @D60.l
        public final ms.j.a g(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l ms.d dVar, @D60.l java.lang.String str5) {
            kotlin.jvm.internal.K.p(str, "villaId");
            kotlin.jvm.internal.K.p(str2, "villaName");
            kotlin.jvm.internal.K.p(str3, "roomId");
            kotlin.jvm.internal.K.p(str4, "roomName");
            kotlin.jvm.internal.K.p(dVar, "roomType");
            kotlin.jvm.internal.K.p(str5, "avatarUrl");
            return new ms.j.a(str, str2, str3, str4, dVar, str5);
        }

        public int hashCode() {
            return (((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
        }

        @D60.l
        public final java.lang.String i() {
            return this.g;
        }

        @D60.l
        public final java.lang.String j() {
            return this.d;
        }

        @D60.l
        public final java.lang.String k() {
            return this.e;
        }

        @D60.l
        public final ms.d l() {
            return this.f;
        }

        @D60.l
        public final java.lang.String m() {
            return this.c + "-" + this.e;
        }

        @D60.l
        public final java.lang.String n() {
            return this.b;
        }

        @D60.l
        public final java.lang.String o() {
            return this.c;
        }

        @D60.l
        public java.lang.String toString() {
            return "VillaSelectRoomTarget(villaId=" + this.b + ", villaName=" + this.c + ", roomId=" + this.d + ", roomName=" + this.e + ", roomType=" + this.f + ", avatarUrl=" + this.g + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l ms.d dVar, @D60.l java.lang.String str5) {
            super(null);
            kotlin.jvm.internal.K.p(str, "villaId");
            kotlin.jvm.internal.K.p(str2, "villaName");
            kotlin.jvm.internal.K.p(str3, "roomId");
            kotlin.jvm.internal.K.p(str4, "roomName");
            kotlin.jvm.internal.K.p(dVar, "roomType");
            kotlin.jvm.internal.K.p(str5, "avatarUrl");
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = dVar;
            this.g = str5;
        }
    }

    public j() {
    }
}

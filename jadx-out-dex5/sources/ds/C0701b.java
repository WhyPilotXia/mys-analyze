package ds;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nUserAvatarExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserAvatarExtensions.kt\ncom/mihoyo/hyperion/views/AvatarShowUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
/* renamed from: ds.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0701b {

    @D60.l
    public static final ds.C0701b a = new ds.C0701b();
    public static final int b = 0;

    @x0.v(parameters = 1)
    /* renamed from: ds.b$a */
    public static final class a {
        public static final int c = 0;

        @D60.l
        public final java.lang.String a;

        @D60.l
        public final ds.EnumC0703c b;

        public a(@D60.l java.lang.String str, @D60.l ds.EnumC0703c enumC0703c) {
            kotlin.jvm.internal.K.p(str, "url");
            kotlin.jvm.internal.K.p(enumC0703c, "avatarType");
            this.a = str;
            this.b = enumC0703c;
        }

        public static /* synthetic */ ds.C0701b.a d(ds.C0701b.a aVar, java.lang.String str, ds.EnumC0703c enumC0703c, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                enumC0703c = aVar.b;
            }
            return aVar.c(str, enumC0703c);
        }

        @D60.l
        public final java.lang.String a() {
            return this.a;
        }

        @D60.l
        public final ds.EnumC0703c b() {
            return this.b;
        }

        @D60.l
        public final ds.C0701b.a c(@D60.l java.lang.String str, @D60.l ds.EnumC0703c enumC0703c) {
            kotlin.jvm.internal.K.p(str, "url");
            kotlin.jvm.internal.K.p(enumC0703c, "avatarType");
            return new ds.C0701b.a(str, enumC0703c);
        }

        @D60.l
        public final ds.EnumC0703c e() {
            return this.b;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ds.C0701b.a)) {
                return false;
            }
            ds.C0701b.a aVar = (ds.C0701b.a) obj;
            return kotlin.jvm.internal.K.g(this.a, aVar.a) && this.b == aVar.b;
        }

        @D60.l
        public final java.lang.String f() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "ShowAvatarInfo(url=" + this.a + ", avatarType=" + this.b + ")";
        }
    }

    /* renamed from: ds.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0122b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ds.EnumC0703c.values().length];
            try {
                iArr[ds.EnumC0703c.STATIC.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[ds.EnumC0703c.DYNAMIC.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[ds.EnumC0703c.HD_DYNAMIC.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    @D60.l
    public final ds.C0701b.a a(@D60.l ds.EnumC0703c enumC0703c, @D60.l ds.H0 h0) throws Ky.J {
        java.lang.Object next;
        java.lang.Object next2;
        java.lang.Object next3;
        java.lang.String url;
        java.lang.Object next4;
        java.lang.Object next5;
        java.lang.Object next6;
        kotlin.jvm.internal.K.p(enumC0703c, "showType");
        kotlin.jvm.internal.K.p(h0, "userAvatarUrlDataBean");
        int i = ds.C0701b.C0122b.a[enumC0703c.ordinal()];
        if (i == 1) {
            return new ds.C0701b.a(h0.f(), ds.EnumC0703c.STATIC);
        }
        if (i != 2) {
            if (i != 3) {
                throw new Ky.J();
            }
            com.mihoyo.hyperion.user.entities.AvatarExt avatarExtE = h0.e();
            java.util.Iterator it = avatarExtE.getHdResources().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next4).getFormat() == 1) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next4;
            java.lang.String url2 = avatarBean != null ? avatarBean.getUrl() : null;
            if (url2 != null && url2.length() != 0) {
                return new ds.C0701b.a(url2, ds.EnumC0703c.HD_DYNAMIC);
            }
            java.util.Iterator it2 = avatarExtE.getHdResources().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it2.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next5).getFormat() == 3) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean2 = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next5;
            java.lang.String url3 = avatarBean2 != null ? avatarBean2.getUrl() : null;
            if (url3 != null && url3.length() != 0) {
                return new ds.C0701b.a(url3, ds.EnumC0703c.HD_DYNAMIC);
            }
            java.util.Iterator it3 = avatarExtE.getHdResources().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next6 = null;
                    break;
                }
                next6 = it3.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next6).getFormat() == 4) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean3 = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next6;
            url = avatarBean3 != null ? avatarBean3.getUrl() : null;
            return (url == null || url.length() == 0) ? new ds.C0701b.a(h0.f(), ds.EnumC0703c.HD_DYNAMIC) : new ds.C0701b.a(url, ds.EnumC0703c.HD_DYNAMIC);
        }
        int avatarType = h0.e().getAvatarType();
        if (avatarType != 1 && avatarType != 2 && avatarType == 3) {
            com.mihoyo.hyperion.user.entities.AvatarExt avatarExtE2 = h0.e();
            java.util.Iterator it4 = avatarExtE2.getResources().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next).getFormat() == 1) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean4 = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next;
            java.lang.String url4 = avatarBean4 != null ? avatarBean4.getUrl() : null;
            if (url4 != null && url4.length() != 0) {
                return new ds.C0701b.a(url4, ds.EnumC0703c.DYNAMIC);
            }
            java.util.Iterator it5 = avatarExtE2.getResources().iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next2).getFormat() == 3) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean5 = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next2;
            java.lang.String url5 = avatarBean5 != null ? avatarBean5.getUrl() : null;
            if (url5 != null && url5.length() != 0) {
                return new ds.C0701b.a(url5, ds.EnumC0703c.DYNAMIC);
            }
            java.util.Iterator it6 = avatarExtE2.getResources().iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it6.next();
                if (((com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next3).getFormat() == 4) {
                    break;
                }
            }
            com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean avatarBean6 = (com.mihoyo.hyperion.user.entities.AvatarExt.AvatarBean) next3;
            url = avatarBean6 != null ? avatarBean6.getUrl() : null;
            return (url == null || url.length() == 0) ? new ds.C0701b.a(h0.f(), ds.EnumC0703c.DYNAMIC) : new ds.C0701b.a(url, ds.EnumC0703c.DYNAMIC);
        }
        return new ds.C0701b.a(h0.f(), ds.EnumC0703c.STATIC);
    }

    public final void b(@D60.l ds.InterfaceC0705d interfaceC0705d, @D60.l ds.EnumC0703c enumC0703c, @D60.l ds.H0 h0, @D60.m com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, int i, @i.n int i2, boolean z, @D60.m java.lang.String str, boolean z2) throws Ky.J {
        kotlin.jvm.internal.K.p(interfaceC0705d, "avatarView");
        kotlin.jvm.internal.K.p(enumC0703c, "showType");
        kotlin.jvm.internal.K.p(h0, "userAvatarUrlDataBean");
        ds.C0701b.a aVarA = a(enumC0703c, h0);
        interfaceC0705d.a(aVarA.f(), aVarA.e(), verifyType, i, i2, z, str, z2);
    }
}

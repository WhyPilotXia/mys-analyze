package js;

@x0.v(parameters = 0)
/* renamed from: js.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1061a {
    public static final int g = 8;

    @D60.l
    public final android.text.SpannableStringBuilder a;

    @D60.l
    public final android.text.SpannableStringBuilder b;
    public final int c;
    public final boolean d;
    public final int e;
    public final int f;

    public C1061a(@D60.l android.text.SpannableStringBuilder spannableStringBuilder, @D60.l android.text.SpannableStringBuilder spannableStringBuilder2, int i, boolean z, int i2, int i3) {
        kotlin.jvm.internal.K.p(spannableStringBuilder, "title");
        kotlin.jvm.internal.K.p(spannableStringBuilder2, "content");
        this.a = spannableStringBuilder;
        this.b = spannableStringBuilder2;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
    }

    public static /* synthetic */ js.C1061a h(js.C1061a c1061a, android.text.SpannableStringBuilder spannableStringBuilder, android.text.SpannableStringBuilder spannableStringBuilder2, int i, boolean z, int i2, int i3, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            spannableStringBuilder = c1061a.a;
        }
        if ((i4 & 2) != 0) {
            spannableStringBuilder2 = c1061a.b;
        }
        android.text.SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
        if ((i4 & 4) != 0) {
            i = c1061a.c;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            z = c1061a.d;
        }
        boolean z2 = z;
        if ((i4 & 16) != 0) {
            i2 = c1061a.e;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = c1061a.f;
        }
        return c1061a.g(spannableStringBuilder, spannableStringBuilder3, i5, z2, i6, i3);
    }

    @D60.l
    public final android.text.SpannableStringBuilder a() {
        return this.a;
    }

    @D60.l
    public final android.text.SpannableStringBuilder b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js.C1061a)) {
            return false;
        }
        js.C1061a c1061a = (js.C1061a) obj;
        return kotlin.jvm.internal.K.g(this.a, c1061a.a) && kotlin.jvm.internal.K.g(this.b, c1061a.b) && this.c == c1061a.c && this.d == c1061a.d && this.e == c1061a.e && this.f == c1061a.f;
    }

    public final int f() {
        return this.f;
    }

    @D60.l
    public final js.C1061a g(@D60.l android.text.SpannableStringBuilder spannableStringBuilder, @D60.l android.text.SpannableStringBuilder spannableStringBuilder2, int i, boolean z, int i2, int i3) {
        kotlin.jvm.internal.K.p(spannableStringBuilder, "title");
        kotlin.jvm.internal.K.p(spannableStringBuilder2, "content");
        return new js.C1061a(spannableStringBuilder, spannableStringBuilder2, i, z, i2, i3);
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + java.lang.Integer.hashCode(this.c)) * 31) + java.lang.Boolean.hashCode(this.d)) * 31) + java.lang.Integer.hashCode(this.e)) * 31) + java.lang.Integer.hashCode(this.f);
    }

    @D60.l
    public final android.text.SpannableStringBuilder i() {
        return this.b;
    }

    public final int j() {
        return this.f;
    }

    public final int k() {
        return this.c;
    }

    public final boolean l() {
        return this.d;
    }

    @D60.l
    public final android.text.SpannableStringBuilder m() {
        return this.a;
    }

    public final int n() {
        return this.e;
    }

    @D60.l
    public java.lang.String toString() {
        android.text.SpannableStringBuilder spannableStringBuilder = this.a;
        android.text.SpannableStringBuilder spannableStringBuilder2 = this.b;
        return "FeedCardTextViewModel(title=" + ((java.lang.Object) spannableStringBuilder) + ", content=" + ((java.lang.Object) spannableStringBuilder2) + ", contentMaxLine=" + this.c + ", shouldTitleBold=" + this.d + ", titleColor=" + this.e + ", contentColor=" + this.f + ")";
    }
}

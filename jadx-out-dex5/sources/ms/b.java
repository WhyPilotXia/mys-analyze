package ms;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public static final int c = 0;

    @com.google.gson.annotations.SerializedName("is_merge_unfollow")
    public final boolean a;

    @com.google.gson.annotations.SerializedName("is_receive_from_unfollow")
    public final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ ms.b d(ms.b bVar, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = bVar.a;
        }
        if ((i & 2) != 0) {
            z2 = bVar.b;
        }
        return bVar.c(z, z2);
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    @D60.l
    public final ms.b c(boolean z, boolean z2) {
        return new ms.b(z, z2);
    }

    public final boolean e() {
        return this.a;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms.b)) {
            return false;
        }
        ms.b bVar = (ms.b) obj;
        return this.a == bVar.a && this.b == bVar.b;
    }

    public final boolean f() {
        return this.b;
    }

    public int hashCode() {
        return (java.lang.Boolean.hashCode(this.a) * 31) + java.lang.Boolean.hashCode(this.b);
    }

    @D60.l
    public java.lang.String toString() {
        return "PrivateChatGetUserSettingsResult(isMergeUnfollow=" + this.a + ", isReceiveFromUnfollow=" + this.b + ")";
    }

    public b(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public /* synthetic */ b(boolean z, boolean z2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }
}

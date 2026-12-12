package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ScannedUrlInfo {

    @D60.m
    private final java.lang.String gameBiz;
    private final boolean isGame;

    public ScannedUrlInfo(boolean z, @D60.m java.lang.String str) {
        this.isGame = z;
        this.gameBiz = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo copy$default(com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo scannedUrlInfo, boolean z, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = scannedUrlInfo.isGame;
        }
        if ((i & 2) != 0) {
            str = scannedUrlInfo.gameBiz;
        }
        return scannedUrlInfo.copy(z, str);
    }

    public final boolean component1() {
        return this.isGame;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.gameBiz;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo copy(boolean z, @D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo(z, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo scannedUrlInfo = (com.mihoyo.platform.account.sdk.login.qr.ScannedUrlInfo) obj;
        return this.isGame == scannedUrlInfo.isGame && kotlin.jvm.internal.K.g(this.gameBiz, scannedUrlInfo.gameBiz);
    }

    @D60.m
    public final java.lang.String getGameBiz() {
        return this.gameBiz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isGame;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        java.lang.String str = this.gameBiz;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean isGame() {
        return this.isGame;
    }

    @D60.l
    public java.lang.String toString() {
        return "ScannedUrlInfo(isGame=" + this.isGame + ", gameBiz=" + this.gameBiz + ')';
    }

    public /* synthetic */ ScannedUrlInfo(boolean z, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }
}

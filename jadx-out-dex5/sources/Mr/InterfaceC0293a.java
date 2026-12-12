package Mr;

@androidx.room.K
/* renamed from: Mr.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC0293a {
    @androidx.room.r0("DELETE FROM video WHERE id = :id")
    void delete(@D60.l java.lang.String str);

    @D60.m
    @androidx.room.r0("\n        SELECT * FROM video \n        where id = :id\n    ")
    com.mihoyo.hyperion.model.bean.common.PostCardVideoBean v(@D60.l java.lang.String str);

    @androidx.room.r0("UPDATE video SET currentProgress = :progress, currentState = :state, localUpdateTime = :updateTime WHERE id = :id")
    void w(@D60.l java.lang.String str, int i, @D60.l java.lang.String str2, long j);

    @androidx.room.r0("UPDATE video SET currentProgress = :progress, localUpdateTime = :updateTime WHERE id = :id")
    void x(@D60.l java.lang.String str, int i, long j);

    @androidx.room.g0(onConflict = 1)
    void y(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean);

    @androidx.room.r0("UPDATE video SET currentState = :state, localUpdateTime = :updateTime WHERE id = :id")
    void z(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j);
}

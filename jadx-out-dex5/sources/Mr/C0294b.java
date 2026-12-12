package Mr;

/* renamed from: Mr.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0294b implements Mr.InterfaceC0293a {
    public final androidx.room.X0 a;
    public final androidx.room.W<com.mihoyo.hyperion.model.bean.common.PostCardVideoBean> b;
    public final com.mihoyo.hyperion.model.bean.common.VideoPlayStateTypeConverter c = new com.mihoyo.hyperion.model.bean.common.VideoPlayStateTypeConverter();
    public final androidx.room.f1 d;
    public final androidx.room.f1 e;
    public final androidx.room.f1 f;
    public final androidx.room.f1 g;

    /* renamed from: Mr.b$a */
    public class a extends androidx.room.W<com.mihoyo.hyperion.model.bean.common.PostCardVideoBean> {
        public a(androidx.room.X0 database) {
            super(database);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void bind(h5.i stmt, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean value) {
            if (value.getId() == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, value.getId());
            }
            if (value.getCover() == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, value.getCover());
            }
            stmt.bindLong(3, value.getDuration());
            stmt.bindLong(4, value.getViewCount());
            stmt.bindLong(5, value.getCurrentProgress());
            java.lang.String strStoreTypeToString = Mr.C0294b.this.c.storeTypeToString(value.getCurrentState());
            if (strStoreTypeToString == null) {
                stmt.bindNull(6);
            } else {
                stmt.bindString(6, strStoreTypeToString);
            }
            stmt.bindLong(7, value.getLocalUpdateTime());
        }

        public java.lang.String createQuery() {
            return "INSERT OR REPLACE INTO `video` (`id`,`cover`,`duration`,`viewCount`,`currentProgress`,`currentState`,`localUpdateTime`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    /* renamed from: Mr.b$b, reason: collision with other inner class name */
    public class C0052b extends androidx.room.f1 {
        public C0052b(androidx.room.X0 database) {
            super(database);
        }

        public java.lang.String createQuery() {
            return "DELETE FROM video WHERE id = ?";
        }
    }

    /* renamed from: Mr.b$c */
    public class c extends androidx.room.f1 {
        public c(androidx.room.X0 database) {
            super(database);
        }

        public java.lang.String createQuery() {
            return "UPDATE video SET currentState = ?, localUpdateTime = ? WHERE id = ?";
        }
    }

    /* renamed from: Mr.b$d */
    public class d extends androidx.room.f1 {
        public d(androidx.room.X0 database) {
            super(database);
        }

        public java.lang.String createQuery() {
            return "UPDATE video SET currentProgress = ?, localUpdateTime = ? WHERE id = ?";
        }
    }

    /* renamed from: Mr.b$e */
    public class e extends androidx.room.f1 {
        public e(androidx.room.X0 database) {
            super(database);
        }

        public java.lang.String createQuery() {
            return "UPDATE video SET currentProgress = ?, currentState = ?, localUpdateTime = ? WHERE id = ?";
        }
    }

    public C0294b(androidx.room.X0 __db) {
        this.a = __db;
        this.b = new Mr.C0294b.a(__db);
        this.d = new Mr.C0294b.C0052b(__db);
        this.e = new Mr.C0294b.c(__db);
        this.f = new Mr.C0294b.d(__db);
        this.g = new Mr.C0294b.e(__db);
    }

    public static java.util.List<java.lang.Class<?>> b() {
        return java.util.Collections.emptyList();
    }

    @Override // Mr.InterfaceC0293a
    public void delete(final java.lang.String id) {
        this.a.assertNotSuspendingTransaction();
        h5.i iVarAcquire = this.d.acquire();
        if (id == null) {
            iVarAcquire.bindNull(1);
        } else {
            iVarAcquire.bindString(1, id);
        }
        this.a.beginTransaction();
        try {
            iVarAcquire.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(iVarAcquire);
        }
    }

    @Override // Mr.InterfaceC0293a
    public com.mihoyo.hyperion.model.bean.common.PostCardVideoBean v(final java.lang.String id) {
        androidx.room.a1 a1VarD = androidx.room.a1.d("\n        SELECT * FROM video \n        where id = ?\n    ", 1);
        if (id == null) {
            a1VarD.bindNull(1);
        } else {
            a1VarD.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean string = null;
        android.database.Cursor cursorF = e5.c.f(this.a, a1VarD, false, (android.os.CancellationSignal) null);
        try {
            int iE = e5.b.e(cursorF, "id");
            int iE2 = e5.b.e(cursorF, "cover");
            int iE3 = e5.b.e(cursorF, "duration");
            int iE4 = e5.b.e(cursorF, "viewCount");
            int iE5 = e5.b.e(cursorF, "currentProgress");
            int iE6 = e5.b.e(cursorF, "currentState");
            int iE7 = e5.b.e(cursorF, "localUpdateTime");
            if (cursorF.moveToFirst()) {
                com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = new com.mihoyo.hyperion.model.bean.common.PostCardVideoBean(cursorF.isNull(iE) ? null : cursorF.getString(iE), cursorF.isNull(iE2) ? null : cursorF.getString(iE2), cursorF.getInt(iE3), cursorF.getLong(iE4));
                postCardVideoBean.setCurrentProgress(cursorF.getInt(iE5));
                if (!cursorF.isNull(iE6)) {
                    string = cursorF.getString(iE6);
                }
                postCardVideoBean.setCurrentState(this.c.getTypeFromString(string));
                postCardVideoBean.setLocalUpdateTime(cursorF.getLong(iE7));
                string = postCardVideoBean;
            }
            return string;
        } finally {
            cursorF.close();
            a1VarD.release();
        }
    }

    @Override // Mr.InterfaceC0293a
    public void w(final java.lang.String id, final int progress, final java.lang.String state, final long updateTime) {
        this.a.assertNotSuspendingTransaction();
        h5.i iVarAcquire = this.g.acquire();
        iVarAcquire.bindLong(1, progress);
        if (state == null) {
            iVarAcquire.bindNull(2);
        } else {
            iVarAcquire.bindString(2, state);
        }
        iVarAcquire.bindLong(3, updateTime);
        if (id == null) {
            iVarAcquire.bindNull(4);
        } else {
            iVarAcquire.bindString(4, id);
        }
        this.a.beginTransaction();
        try {
            iVarAcquire.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.g.release(iVarAcquire);
        }
    }

    @Override // Mr.InterfaceC0293a
    public void x(final java.lang.String id, final int progress, final long updateTime) {
        this.a.assertNotSuspendingTransaction();
        h5.i iVarAcquire = this.f.acquire();
        iVarAcquire.bindLong(1, progress);
        iVarAcquire.bindLong(2, updateTime);
        if (id == null) {
            iVarAcquire.bindNull(3);
        } else {
            iVarAcquire.bindString(3, id);
        }
        this.a.beginTransaction();
        try {
            iVarAcquire.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.release(iVarAcquire);
        }
    }

    @Override // Mr.InterfaceC0293a
    public void y(final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean item) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(item);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // Mr.InterfaceC0293a
    public void z(final java.lang.String id, final java.lang.String state, final long updateTime) {
        this.a.assertNotSuspendingTransaction();
        h5.i iVarAcquire = this.e.acquire();
        if (state == null) {
            iVarAcquire.bindNull(1);
        } else {
            iVarAcquire.bindString(1, state);
        }
        iVarAcquire.bindLong(2, updateTime);
        if (id == null) {
            iVarAcquire.bindNull(3);
        } else {
            iVarAcquire.bindString(3, id);
        }
        this.a.beginTransaction();
        try {
            iVarAcquire.H();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.release(iVarAcquire);
        }
    }
}

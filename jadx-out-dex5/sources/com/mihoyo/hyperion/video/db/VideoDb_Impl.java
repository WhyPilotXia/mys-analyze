package com.mihoyo.hyperion.video.db;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoDb_Impl extends com.mihoyo.hyperion.video.db.VideoDb {
    public volatile Mr.InterfaceC0293a c;

    public class a extends androidx.room.Z0.a {
        public a(int version) {
            super(version);
        }

        public void createAllTables(h5.d _db) {
            _db.execSQL("CREATE TABLE IF NOT EXISTS `video` (`id` TEXT NOT NULL, `cover` TEXT NOT NULL, `duration` INTEGER NOT NULL, `viewCount` INTEGER NOT NULL, `currentProgress` INTEGER NOT NULL, `currentState` TEXT NOT NULL, `localUpdateTime` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b27cda09d7db8a28c0d637ea3efa6a23')");
        }

        public void dropAllTables(h5.d _db) {
            _db.execSQL("DROP TABLE IF EXISTS `video`");
            if (((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks != null) {
                int size = ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((androidx.room.X0.b) ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.get(i)).b(_db);
                }
            }
        }

        public void onCreate(h5.d _db) {
            if (((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks != null) {
                int size = ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((androidx.room.X0.b) ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.get(i)).a(_db);
                }
            }
        }

        public void onOpen(h5.d _db) {
            ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mDatabase = _db;
            com.mihoyo.hyperion.video.db.VideoDb_Impl.this.internalInitInvalidationTracker(_db);
            if (((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks != null) {
                int size = ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((androidx.room.X0.b) ((androidx.room.X0) com.mihoyo.hyperion.video.db.VideoDb_Impl.this).mCallbacks.get(i)).c(_db);
                }
            }
        }

        public void onPostMigrate(h5.d _db) {
        }

        public void onPreMigrate(h5.d _db) {
            e5.c.b(_db);
        }

        public androidx.room.Z0.b onValidateSchema(h5.d _db) {
            java.util.HashMap map = new java.util.HashMap(7);
            map.put("id", new e5.h.a("id", "TEXT", true, 1, (java.lang.String) null, 1));
            map.put("cover", new e5.h.a("cover", "TEXT", true, 0, (java.lang.String) null, 1));
            map.put("duration", new e5.h.a("duration", "INTEGER", true, 0, (java.lang.String) null, 1));
            map.put("viewCount", new e5.h.a("viewCount", "INTEGER", true, 0, (java.lang.String) null, 1));
            map.put("currentProgress", new e5.h.a("currentProgress", "INTEGER", true, 0, (java.lang.String) null, 1));
            map.put("currentState", new e5.h.a("currentState", "TEXT", true, 0, (java.lang.String) null, 1));
            map.put("localUpdateTime", new e5.h.a("localUpdateTime", "INTEGER", true, 0, (java.lang.String) null, 1));
            e5.h hVar = new e5.h("video", map, new java.util.HashSet(0), new java.util.HashSet(0));
            e5.h hVarA = e5.h.a(_db, "video");
            if (hVar.equals(hVarA)) {
                return new androidx.room.Z0.b(true, (java.lang.String) null);
            }
            return new androidx.room.Z0.b(false, "video(com.mihoyo.hyperion.model.bean.common.PostCardVideoBean).\n Expected:\n" + hVar + "\n Found:\n" + hVarA);
        }
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        h5.d writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `video`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.v("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    public androidx.room.j0 createInvalidationTracker() {
        return new androidx.room.j0(this, new java.util.HashMap(0), new java.util.HashMap(0), new java.lang.String[]{"video"});
    }

    public h5.e createOpenHelper(androidx.room.M configuration) {
        return configuration.a.a(h5.e.b.a(configuration.b).c(configuration.c).b(new androidx.room.Z0(configuration, new com.mihoyo.hyperion.video.db.VideoDb_Impl.a(4), "b27cda09d7db8a28c0d637ea3efa6a23", "dd69d0b2480514fe2256c0cf4a18906f")).a());
    }

    public java.util.List<c5.b> getAutoMigrations(@i.O java.util.Map<java.lang.Class<? extends c5.a>, c5.a> autoMigrationSpecsMap) {
        return java.util.Arrays.asList(new c5.b[0]);
    }

    public java.util.Set<java.lang.Class<? extends c5.a>> getRequiredAutoMigrationSpecs() {
        return new java.util.HashSet();
    }

    public java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> getRequiredTypeConverters() {
        java.util.HashMap map = new java.util.HashMap();
        map.put(Mr.InterfaceC0293a.class, Mr.C0294b.b());
        return map;
    }

    @Override // com.mihoyo.hyperion.video.db.VideoDb
    public Mr.InterfaceC0293a i() {
        Mr.InterfaceC0293a interfaceC0293a;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new Mr.C0294b(this);
                }
                interfaceC0293a = this.c;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return interfaceC0293a;
    }
}

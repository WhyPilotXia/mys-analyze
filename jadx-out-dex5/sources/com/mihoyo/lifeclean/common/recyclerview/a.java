package com.mihoyo.lifeclean.common.recyclerview;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a<T> {

    /* renamed from: com.mihoyo.lifeclean.common.recyclerview.a$a, reason: collision with other inner class name */
    public static final class C0101a {
        public static <T> int a(@D60.l com.mihoyo.lifeclean.common.recyclerview.a<T> aVar) {
            return 0;
        }

        public static <T> void b(@D60.l com.mihoyo.lifeclean.common.recyclerview.a<T> aVar, int i) {
        }

        public static <T> void c(@D60.l com.mihoyo.lifeclean.common.recyclerview.a<T> aVar, int i) {
        }
    }

    void d(T t, int i);

    int getTrackPos();

    void setNewTrackPosition(int i);

    void setupPositionTopOffset(int i);
}

package com.mihoyo.lifeclean.common.recyclerview;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface b<T> extends com.mihoyo.lifeclean.common.recyclerview.a<T> {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static <T> void a(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar, @D60.l androidx.recyclerview.widget.RecyclerView.F f) {
            kotlin.jvm.internal.K.p(f, "holder");
            android.view.View view = bVar instanceof android.view.View ? (android.view.View) bVar : null;
            if (view != null) {
                view.setTag(Bs.c.h.f1, f);
            }
        }

        public static <T> int b(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar) {
            androidx.recyclerview.widget.RecyclerView.F holder = bVar.getHolder();
            if (holder != null) {
                return holder.getBindingAdapterPosition();
            }
            return -1;
        }

        @D60.m
        public static <T> androidx.recyclerview.widget.RecyclerView.h<? extends androidx.recyclerview.widget.RecyclerView.F> c(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar) {
            androidx.recyclerview.widget.RecyclerView.F holder = bVar.getHolder();
            if (holder != null) {
                return holder.getBindingAdapter();
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @D60.m
        public static <T> androidx.recyclerview.widget.RecyclerView.F d(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar) {
            android.view.View view = bVar instanceof android.view.View ? (android.view.View) bVar : null;
            java.lang.Object tag = view != null ? view.getTag(Bs.c.h.f1) : null;
            if (tag instanceof androidx.recyclerview.widget.RecyclerView.F) {
                return (androidx.recyclerview.widget.RecyclerView.F) tag;
            }
            return null;
        }

        public static <T> int e(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar) {
            return com.mihoyo.lifeclean.common.recyclerview.a.C0101a.a(bVar);
        }

        public static <T> void f(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar, int i) {
            com.mihoyo.lifeclean.common.recyclerview.a.C0101a.b(bVar, i);
        }

        public static <T> void g(@D60.l com.mihoyo.lifeclean.common.recyclerview.b<T> bVar, int i) {
            com.mihoyo.lifeclean.common.recyclerview.a.C0101a.c(bVar, i);
        }
    }

    int getAdapterPos();

    @D60.m
    androidx.recyclerview.widget.RecyclerView.h<? extends androidx.recyclerview.widget.RecyclerView.F> getBindingAdapter();

    @D60.m
    androidx.recyclerview.widget.RecyclerView.F getHolder();

    void o(@D60.l androidx.recyclerview.widget.RecyclerView.F f);
}

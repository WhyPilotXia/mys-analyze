package qs;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nWebViewPoolManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewPoolManager.kt\ncom/mihoyo/hyperion/web2/WebViewPoolManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n216#2,2:225\n216#2,2:227\n1869#3:229\n1869#3,2:230\n1870#3:232\n*S KotlinDebug\n*F\n+ 1 WebViewPoolManager.kt\ncom/mihoyo/hyperion/web2/WebViewPoolManager\n*L\n67#1:225,2\n77#1:227,2\n215#1:229\n216#1:230,2\n215#1:232\n*E\n"})
@android.annotation.SuppressLint({"StaticFieldLeak"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Q0 {

    @D60.l
    public static final java.lang.String b = "pool_webView_";

    @D60.l
    public static final java.lang.String c = "common";

    @D60.l
    public static final java.lang.String d = "home_wiki";

    @D60.m
    public static android.os.MessageQueue e = null;

    @D60.m
    public static android.content.MutableContextWrapper f = null;
    public static int h = 0;

    @D60.l
    public static final java.lang.String i = "WebMonitorWebViewPoolManager";

    @D60.m
    public static kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, ? extends yu.f> l;

    @D60.l
    public static final qs.Q0 a = new qs.Q0();
    public static final boolean g = true;

    @D60.l
    public static final java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.ref.SoftReference<yu.f>>> j = new java.util.HashMap<>();

    @D60.l
    public static final java.util.HashMap<java.lang.String, java.lang.Integer> k = new java.util.HashMap<>();
    public static final int m = 8;

    public static final boolean d(java.lang.String str) {
        android.view.View view;
        if (!g) {
            android.util.Log.d(i, "createWebView cacheWebs enable false not create return  type:" + str);
            return false;
        }
        java.util.ArrayList<java.lang.ref.SoftReference<yu.f>> arrayList = j.get(str);
        if (arrayList == null) {
            arrayList = new java.util.ArrayList<>();
        }
        java.lang.Integer num = k.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        android.util.Log.d(i, "createWebView  type:" + str + " cacheWebs " + arrayList.size() + " size " + arrayList.size() + org.eclipse.jgit.transport.M.c);
        if (arrayList.size() < iIntValue) {
            android.content.MutableContextWrapper mutableContextWrapper = com.mihoyo.hyperion.manager.AppConfig.get().isOpenWebPreloadOpt() ? new android.content.MutableContextWrapper(Re.p.b()) : f;
            if (mutableContextWrapper != null) {
                int i2 = h + 1;
                h = i2;
                android.util.Log.d(i, "createWebView  type:" + str + " webView :pool_webView_" + i2);
                aq.f fVar = aq.f.a;
                fVar.A0();
                kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, ? extends yu.f> function2 = l;
                if (function2 == null || (view = (yu.f) function2.invoke(mutableContextWrapper, str)) == null) {
                    view = null;
                } else if (view instanceof android.view.View) {
                    view.setTag(b + str);
                }
                fVar.z0();
                arrayList.add(new java.lang.ref.SoftReference<>(view));
            }
        }
        return false;
    }

    public final void b() {
        j.clear();
    }

    public final void c(final java.lang.String str) {
        android.os.MessageQueue messageQueue = e;
        if (messageQueue == null) {
            h();
        } else if (messageQueue != null) {
            messageQueue.addIdleHandler(new android.os.MessageQueue.IdleHandler() { // from class: qs.P0
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    return qs.Q0.d(str);
                }
            });
        }
    }

    public final void e(android.content.Context context, java.lang.String str) {
        if (kotlin.jvm.internal.K.g(str, c)) {
            return;
        }
        c(str);
    }

    @D60.m
    public final yu.f f(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "type");
        if (!g) {
            android.util.Log.d(i, "fetchCacheWebView enable false return new type:" + str);
            eh.d.b.h(eh.a.c, "没使用缓存池的webView", (java.lang.String) null, 2, (java.lang.Object) null);
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, ? extends yu.f> function2 = l;
            if (function2 != null) {
                return (yu.f) function2.invoke(context, str);
            }
            return null;
        }
        java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.ref.SoftReference<yu.f>>> map = j;
        java.util.ArrayList<java.lang.ref.SoftReference<yu.f>> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new java.util.ArrayList<>();
            map.put(str, arrayList);
        }
        if (arrayList.isEmpty()) {
            android.util.Log.d(i, "fetchCacheWebView cacheWebs null type:" + str);
            eh.d.b.h(eh.a.c, "没使用缓存池的webView", (java.lang.String) null, 2, (java.lang.Object) null);
            kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, ? extends yu.f> function22 = l;
            if (function22 != null) {
                return (yu.f) function22.invoke(context, str);
            }
            return null;
        }
        try {
            java.lang.ref.SoftReference<yu.f> softReference = arrayList.get(0);
            kotlin.jvm.internal.K.o(softReference, "get(...)");
            arrayList.remove(0);
            yu.f fVar = softReference.get();
            android.view.View host = fVar != null ? fVar.getHost() : null;
            if (host != null) {
                k((android.webkit.WebView) host, context);
            }
            if (kotlin.jvm.internal.K.g(str, c)) {
                c(str);
            }
            android.util.Log.d(i, "fetchCacheWebView cacheWebs no null  type:" + str);
            eh.d.b.h(eh.a.c, "使用缓存池的webView", (java.lang.String) null, 2, (java.lang.Object) null);
            return fVar;
        } catch (java.lang.Exception e2) {
            android.util.Log.d(i, "fetchCacheWebView cacheWebs error :" + e2);
            eh.d.b.h(eh.a.c, "没使用缓存池的webView", (java.lang.String) null, 2, (java.lang.Object) null);
            return null;
        }
    }

    public final void g(@D60.l android.content.Context context, @D60.l java.util.Map<java.lang.String, java.lang.Integer> map, @D60.l kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, ? extends yu.f> function2) {
        kotlin.jvm.internal.K.p(context, "application");
        kotlin.jvm.internal.K.p(map, "cacheWebSizeMap");
        kotlin.jvm.internal.K.p(function2, "specialWebViewGenerator");
        f = new android.content.MutableContextWrapper(context);
        l = function2;
        java.util.HashMap<java.lang.String, java.lang.Integer> map2 = k;
        map2.putAll(map);
        for (java.util.Map.Entry<java.lang.String, java.lang.Integer> entry : map2.entrySet()) {
            java.lang.String key = entry.getKey();
            entry.getValue().intValue();
            j.put(key, new java.util.ArrayList<>());
        }
        h();
    }

    public final void h() {
        e = android.os.Looper.getMainLooper().getQueue();
    }

    public final void i() {
        java.util.Collection<java.util.ArrayList<java.lang.ref.SoftReference<yu.f>>> collectionValues = j.values();
        kotlin.jvm.internal.K.o(collectionValues, "<get-values>(...)");
        java.util.Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            java.util.ArrayList arrayList = (java.util.ArrayList) it.next();
            kotlin.jvm.internal.K.m(arrayList);
            java.util.Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                yu.f fVar = (yu.f) ((java.lang.ref.SoftReference) it2.next()).get();
                android.view.KeyEvent.Callback host = fVar != null ? fVar.getHost() : null;
                android.webkit.WebView webView = host instanceof android.webkit.WebView ? (android.webkit.WebView) host : null;
                if (webView != null) {
                    webView.destroy();
                }
            }
            arrayList.clear();
        }
        j();
    }

    public final void j() {
        for (java.util.Map.Entry<java.lang.String, java.lang.Integer> entry : k.entrySet()) {
            java.lang.String key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            for (int i2 = 0; i2 < iIntValue; i2++) {
                a.c(key);
            }
        }
    }

    public final void k(android.webkit.WebView webView, android.content.Context context) {
        if (webView != null) {
            android.content.Context context2 = webView.getContext();
            if (context2 == null ? true : context2 instanceof android.content.MutableContextWrapper) {
                ((android.content.MutableContextWrapper) context2).setBaseContext(context);
            }
        }
    }
}

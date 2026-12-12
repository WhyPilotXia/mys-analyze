package com.mihoyo.hyperion.video.view;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class VideoPromptView extends androidx.appcompat.widget.LinearLayoutCompat {

    @D60.l
    public static final com.mihoyo.hyperion.video.view.VideoPromptView.a b = new com.mihoyo.hyperion.video.view.VideoPromptView.a(null);
    public static final int c = 8;
    public static final int d = 2;
    public static final long e = 2000;
    public static final int f = 0;

    @D60.l
    public final android.os.Handler a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoPromptView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: bs.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.hyperion.video.view.VideoPromptView.h(this.a, message);
            }
        });
        setLayoutTransition(new bs.n());
        setOrientation(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean h(com.mihoyo.hyperion.video.view.VideoPromptView videoPromptView, android.os.Message message) {
        kotlin.jvm.internal.K.p(message, "it");
        if (message.what != 0) {
            return false;
        }
        java.lang.Object obj = message.obj;
        kotlin.jvm.internal.K.n(obj, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((java.lang.Long) obj).longValue();
        android.view.View childAt = videoPromptView.getChildAt(0);
        java.lang.Object tag = childAt != null ? childAt.getTag(Jr.k.j.Ff) : null;
        kotlin.jvm.internal.K.n(tag, "null cannot be cast to non-null type kotlin.Long");
        if (((java.lang.Long) tag).longValue() == jLongValue) {
            videoPromptView.removeViewAt(0);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (getChildCount() >= 2) {
            removeViewAt(0);
        }
        android.widget.TextView textView = new android.widget.TextView(getContext());
        textView.setTextColor(yi.j.A(getContext(), yi.o.e.x9));
        textView.setTextSize(12.0f);
        textView.setText(str);
        textView.setPadding(Re.P.Z(12), Re.P.Z(8), Re.P.Z(12), Re.P.Z(8));
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Re.P.Z(5));
        gradientDrawable.setColor(yi.j.A(getContext(), yi.o.e.V4));
        textView.setBackground(gradientDrawable);
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        textView.setTag(Jr.k.j.Ff, java.lang.Long.valueOf(jCurrentTimeMillis));
        androidx.appcompat.widget.LinearLayoutCompat.b bVar = new androidx.appcompat.widget.LinearLayoutCompat.b(-2, -2);
        ((android.widget.LinearLayout.LayoutParams) bVar).topMargin = Re.P.Z(9);
        addView(textView, bVar);
        android.os.Message messageObtainMessage = this.a.obtainMessage(0);
        kotlin.jvm.internal.K.o(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = java.lang.Long.valueOf(jCurrentTimeMillis);
        this.a.sendMessageDelayed(messageObtainMessage, 2000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoPromptView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: bs.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.hyperion.video.view.VideoPromptView.h(this.a, message);
            }
        });
        setLayoutTransition(new bs.n());
        setOrientation(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoPromptView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: bs.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(android.os.Message message) {
                return com.mihoyo.hyperion.video.view.VideoPromptView.h(this.a, message);
            }
        });
        setLayoutTransition(new bs.n());
        setOrientation(1);
    }
}

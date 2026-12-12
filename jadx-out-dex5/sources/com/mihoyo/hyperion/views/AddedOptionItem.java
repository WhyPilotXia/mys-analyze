package com.mihoyo.hyperion.views;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nAddedOptionItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddedOptionItem.kt\ncom/mihoyo/hyperion/views/AddedOptionItem\n+ 2 ViewPostAddedItem.kt\nkotlinx/android/synthetic/main/view_post_added_item/view/ViewPostAddedItemKt\n*L\n1#1,49:1\n8#2:50\n11#2:51\n8#2:52\n8#2:53\n8#2:54\n11#2:55\n11#2:56\n8#2:57\n*S KotlinDebug\n*F\n+ 1 AddedOptionItem.kt\ncom/mihoyo/hyperion/views/AddedOptionItem\n*L\n16#1:50\n17#1:51\n23#1:52\n27#1:53\n31#1:54\n36#1:55\n38#1:56\n43#1:57\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AddedOptionItem extends android.widget.RelativeLayout {
    public static final int a = 0;

    public interface a {
        void a(@D60.l com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddedOptionItem(@D60.m android.content.Context context, @D60.l final com.mihoyo.hyperion.views.AddedOptionItem.a aVar) {
        super(context);
        kotlin.jvm.internal.K.p(aVar, "deleteItemListener");
        android.view.LayoutInflater.from(context).inflate(wn.m.m.A5, this);
        ((android.widget.EditText) cu.l.a(this, wn.m.j.Hb, android.widget.EditText.class)).setHint("更多选项（不超过40字）");
        ((android.widget.ImageView) cu.l.a(this, wn.m.j.Gb, android.widget.ImageView.class)).setOnClickListener(new android.view.View.OnClickListener() { // from class: ds.a
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.hyperion.views.AddedOptionItem.b(aVar, this, view);
            }
        });
    }

    public static final void b(com.mihoyo.hyperion.views.AddedOptionItem.a aVar, com.mihoyo.hyperion.views.AddedOptionItem addedOptionItem, android.view.View view) {
        aVar.a(addedOptionItem);
    }

    public final void c(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "str");
        ((android.widget.EditText) cu.l.a(this, wn.m.j.Hb, android.widget.EditText.class)).setHint(str);
    }

    public final void d(boolean z) {
        if (z) {
            android.widget.ImageView imageView = (android.widget.ImageView) cu.l.a(this, wn.m.j.Gb, android.widget.ImageView.class);
            kotlin.jvm.internal.K.o(imageView, "<get-mAddedOptionDelete>(...)");
            Re.P.C0(imageView);
        } else {
            android.widget.ImageView imageView2 = (android.widget.ImageView) cu.l.a(this, wn.m.j.Gb, android.widget.ImageView.class);
            kotlin.jvm.internal.K.o(imageView2, "<get-mAddedOptionDelete>(...)");
            Re.P.h0(imageView2);
        }
    }

    @D60.l
    public final java.lang.String getOptionInfo() {
        return ((android.widget.EditText) cu.l.a(this, wn.m.j.Hb, android.widget.EditText.class)).getText().toString();
    }

    public final void setEditable(boolean z) {
        ((android.widget.EditText) cu.l.a(this, wn.m.j.Hb, android.widget.EditText.class)).setEnabled(z);
    }

    public final void setOptionInfo(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        ((android.widget.EditText) cu.l.a(this, wn.m.j.Hb, android.widget.EditText.class)).setText(str);
    }
}

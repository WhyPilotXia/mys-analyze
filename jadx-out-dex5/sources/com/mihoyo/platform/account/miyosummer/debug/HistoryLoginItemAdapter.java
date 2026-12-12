package com.mihoyo.platform.account.miyosummer.debug;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HistoryLoginItemAdapter extends android.widget.ArrayAdapter<java.lang.String> {
    private final int resourceId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryLoginItemAdapter(@D60.l android.content.Context context, int i, @D60.l java.util.List<java.lang.String> list) {
        super(context, i, list);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "data");
        this.resourceId = i;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @D60.l
    public android.view.View getView(int i, @D60.m android.view.View view, @D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.view.View viewInflate = android.view.LayoutInflater.from(getContext()).inflate(this.resourceId, viewGroup, false);
        android.view.View viewFindViewById = viewInflate.findViewById(com.mihoyo.platform.account.miyosummer.R.id.porte_history_login_tv_user);
        kotlin.jvm.internal.K.o(viewFindViewById, "view.findViewById(R.id.p…te_history_login_tv_user)");
        ((android.widget.TextView) viewFindViewById).setText((java.lang.String) getItem(i));
        kotlin.jvm.internal.K.o(viewInflate, "view");
        return viewInflate;
    }
}

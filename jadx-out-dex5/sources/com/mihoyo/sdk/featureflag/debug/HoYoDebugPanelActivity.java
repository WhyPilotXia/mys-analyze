package com.mihoyo.sdk.featureflag.debug;

@kotlin.jvm.internal.r0({"SMAP\nHoYoDebugPanelActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoYoDebugPanelActivity.kt\ncom/mihoyo/sdk/featureflag/debug/HoYoDebugPanelActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,578:1\n774#2:579\n865#2,2:580\n1740#2,3:583\n1788#2,4:586\n295#2,2:590\n1#3:582\n*S KotlinDebug\n*F\n+ 1 HoYoDebugPanelActivity.kt\ncom/mihoyo/sdk/featureflag/debug/HoYoDebugPanelActivity\n*L\n129#1:579\n129#1:580,2\n198#1:583,3\n199#1:586,4\n413#1:590,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoDebugPanelActivity extends android.app.Activity {
    private android.widget.TextView countLabel;
    private android.widget.LinearLayout listContainer;
    private android.widget.EditText searchInput;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.a Companion = new com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.a(null);
    private static final int COLOR_HIT = android.graphics.Color.parseColor("#4CAF50");
    private static final int COLOR_MISS = android.graphics.Color.parseColor("#E53935");
    private static final int COLOR_OVERRIDE = android.graphics.Color.parseColor("#FF9800");
    private static final int COLOR_LINK = android.graphics.Color.parseColor("#007AFF");
    private static final int COLOR_GROUPED_BACKGROUND = android.graphics.Color.parseColor("#F2F2F7");
    private static final int COLOR_SEPARATOR = android.graphics.Color.parseColor("#DADDE5");

    @D60.l
    private final W00.T scope = W00.U.a(W00.m0.e());

    @D60.l
    private java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo> allFlags = Ny.H.H();

    @D60.l
    private java.util.Set<java.lang.String> expandedKeys = new java.util.LinkedHashSet();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.class);
            intent.addFlags(x60.c.C);
            context.startActivity(intent);
        }

        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.sdk.featureflag.HoYoMatchReason.values().length];
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.WHITELIST_HIT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_HIT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_MISS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.CONDITION_NOT_MET.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.MANUAL_OVERRIDE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.FULLLAUNCH.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.mihoyo.sdk.featureflag.HoYoMatchReason.FLAG_NOT_FOUND.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public static final class c implements android.text.TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(android.text.Editable editable) {
            com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.this.applyFilter();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(java.lang.CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    @Zy.f(c = "com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity$refreshFromRemote$1", f = "HoYoDebugPanelActivity.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends Zy.p implements kotlin.jvm.functions.Function2<W00.T, Wy.f<? super Ky.N0>, java.lang.Object> {
        public int a;

        public d(Wy.f<? super com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.d> fVar) {
            super(2, fVar);
        }

        public final Wy.f<Ky.N0> create(java.lang.Object obj, Wy.f<?> fVar) {
            return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.this.new d(fVar);
        }

        public final java.lang.Object invoke(W00.T t, Wy.f<? super Ky.N0> fVar) {
            return create(t, fVar).invokeSuspend(Ky.N0.a);
        }

        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object objL = Yy.d.l();
            int i = this.a;
            try {
                if (i == 0) {
                    Ky.f0.n(obj);
                    com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient client = com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.this.getClient();
                    this.a = 1;
                    if (client.fetch(this) == objL) {
                        return objL;
                    }
                } else {
                    if (i != 1) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ky.f0.n(obj);
                }
            } catch (java.lang.Exception unused) {
            }
            com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.this.reloadData();
            return Ky.N0.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyFilter() {
        java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo> list;
        android.widget.EditText editText = this.searchInput;
        if (editText == null) {
            kotlin.jvm.internal.K.S("searchInput");
            editText = null;
        }
        java.lang.String string = editText.getText().toString();
        if (JA.P.O3(string)) {
            list = this.allFlags;
        } else {
            java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo> list2 = this.allFlags;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : list2) {
                if (JA.P.l3(((com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo) obj).getKey(), string, true)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        android.widget.TextView textView = this.countLabel;
        if (textView == null) {
            kotlin.jvm.internal.K.S("countLabel");
            textView = null;
        }
        textView.setText("共 " + list.size() + " 个 Flag");
        android.widget.LinearLayout linearLayout = this.listContainer;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("listContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        for (com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo : list) {
            android.widget.LinearLayout linearLayout2 = this.listContainer;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.K.S("listContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(buildFlagCard(hoYoFlagDebugInfo));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final android.view.View buildConditionRow(com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult hoYoConditionMatchResult) {
        java.lang.String op;
        java.lang.String expected;
        java.lang.String str = hoYoConditionMatchResult.getMatched() ? "✓" : "✗";
        java.lang.String op2 = hoYoConditionMatchResult.getOp();
        switch (op2.hashCode()) {
            case -1039699439:
                if (!op2.equals("not_in")) {
                    op = hoYoConditionMatchResult.getOp();
                    break;
                } else {
                    op = "∉";
                    break;
                }
            case 3244:
                if (op2.equals("eq")) {
                    op = "=";
                    break;
                }
                break;
            case 3309:
                if (op2.equals("gt")) {
                    op = ">";
                    break;
                }
                break;
            case 3365:
                if (op2.equals("in")) {
                    op = "∈";
                    break;
                }
                break;
            case 3464:
                if (op2.equals("lt")) {
                    op = "<";
                    break;
                }
                break;
            case 102680:
                if (op2.equals("gte")) {
                    op = "≥";
                    break;
                }
                break;
            case 107485:
                if (op2.equals("lte")) {
                    op = "≤";
                    break;
                }
                break;
            case 108954:
                if (op2.equals("neq")) {
                    op = "≠";
                    break;
                }
                break;
        }
        java.lang.String op3 = hoYoConditionMatchResult.getOp();
        if (kotlin.jvm.internal.K.g(op3, "in") || kotlin.jvm.internal.K.g(op3, "not_in")) {
            expected = '[' + hoYoConditionMatchResult.getExpected() + ']';
        } else {
            expected = hoYoConditionMatchResult.getExpected();
        }
        android.widget.TextView textView = new android.widget.TextView(this);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append("  ");
        sb.append(hoYoConditionMatchResult.getField());
        sb.append(' ');
        sb.append(op);
        sb.append(' ');
        sb.append(expected);
        sb.append("  实际: ");
        java.lang.String actual = hoYoConditionMatchResult.getActual();
        if (actual == null) {
            actual = "(未知)";
        }
        sb.append(actual);
        textView.setText(sb.toString());
        textView.setTypeface(android.graphics.Typeface.MONOSPACE);
        textView.setTextSize(2, 11.0f);
        textView.setTextColor(hoYoConditionMatchResult.getMatched() ? COLOR_HIT : COLOR_MISS);
        textView.setPadding(dp(16), dp(2), 0, dp(2));
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final android.view.View buildFlagCard(final com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        boolean z;
        java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> conditionResults;
        java.util.Iterator<T> it;
        int i;
        java.lang.String str;
        java.util.Iterator<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> it2;
        java.lang.String str2;
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(14), dp(12), dp(14), dp(12));
        linearLayout.setBackground(roundedBackground(-1, 0, 12));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(12);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setElevation(dp(1));
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText(hoYoFlagDebugInfo.getKey());
        textView.setTypeface(android.graphics.Typeface.MONOSPACE);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        android.widget.TextView textView2 = new android.widget.TextView(this);
        textView2.setText(statusText(hoYoFlagDebugInfo));
        textView2.setTextColor(statusColor(hoYoFlagDebugInfo));
        textView2.setTextSize(2, 11.0f);
        textView2.setTypeface(textView2.getTypeface(), 1);
        linearLayout2.addView(textView);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(makeDivider());
        java.lang.String flagId = hoYoFlagDebugInfo.getFlagId();
        if (flagId != null) {
            linearLayout.addView(makeInfoRow("Flag ID", flagId));
        }
        java.lang.String lowerCase = hoYoFlagDebugInfo.getType().name().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "toLowerCase(...)");
        linearLayout.addView(makeInfoRow("类型", lowerCase));
        linearLayout.addView(makeInfoRow("状态", hoYoFlagDebugInfo.getStatus() == com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.FULLLAUNCH ? "全量" : "灰度中"));
        java.lang.String currentValue = hoYoFlagDebugInfo.getCurrentValue();
        if (currentValue == null) {
            currentValue = "(未命中)";
        }
        linearLayout.addView(makeInfoRow("当前值", currentValue));
        linearLayout.addView(makeInfoRow("服务端值", hoYoFlagDebugInfo.getServerValue()));
        linearLayout.addView(makeInfoRow("桶号/阈值", hoYoFlagDebugInfo.getBucket() + " / " + hoYoFlagDebugInfo.getPercentage() + '%'));
        linearLayout.addView(makeInfoRow("原因", reasonDisplayText(hoYoFlagDebugInfo.getMatchReason())));
        if (!hoYoFlagDebugInfo.getGroups().isEmpty()) {
            if (hoYoFlagDebugInfo.getGroupKey() == null || hoYoFlagDebugInfo.getGroupIndex() == null) {
                str2 = "(未命中分组)";
            } else {
                str2 = hoYoFlagDebugInfo.getGroupKey() + " (#" + hoYoFlagDebugInfo.getGroupIndex() + ')';
            }
            linearLayout.addView(makeInfoRow("命中组", str2));
            linearLayout.addView(makeInfoRow("命中方式", groupMatchMethod(hoYoFlagDebugInfo)));
            java.lang.String strMatchedGroupBuckets = matchedGroupBuckets(hoYoFlagDebugInfo);
            if (strMatchedGroupBuckets != null) {
                linearLayout.addView(makeInfoRow("命中分桶", strMatchedGroupBuckets));
            }
            java.lang.String abValue = hoYoFlagDebugInfo.getAbValue();
            if (abValue == null) {
                abValue = "(不上报)";
            }
            linearLayout.addView(makeInfoRow("AB 值", abValue));
            linearLayout.addView(makeGroupSection(hoYoFlagDebugInfo));
        }
        if (!hoYoFlagDebugInfo.getConditionResults().isEmpty()) {
            java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> conditionResults2 = hoYoFlagDebugInfo.getConditionResults();
            if ((conditionResults2 instanceof java.util.Collection) && conditionResults2.isEmpty()) {
                z = true;
                conditionResults = hoYoFlagDebugInfo.getConditionResults();
                if (conditionResults instanceof java.util.Collection) {
                    it = conditionResults.iterator();
                    i = 0;
                    while (it.hasNext()) {
                    }
                    if (z) {
                    }
                    final android.widget.LinearLayout linearLayout3 = new android.widget.LinearLayout(this);
                    linearLayout3.setOrientation(1);
                    android.widget.TextView textView3 = new android.widget.TextView(this);
                    textView3.setText(str);
                    textView3.setTextSize(2, 12.0f);
                    textView3.setTextColor(!z ? COLOR_HIT : COLOR_MISS);
                    textView3.setPadding(0, dp(6), 0, dp(4));
                    textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: Dt.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(android.view.View view) {
                            com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$17$lambda$16(this.a, hoYoFlagDebugInfo, linearLayout3, view);
                        }
                    });
                    linearLayout3.addView(textView3);
                    it2 = hoYoFlagDebugInfo.getConditionResults().iterator();
                    while (it2.hasNext()) {
                    }
                    linearLayout.addView(linearLayout3);
                }
            } else {
                java.util.Iterator<T> it3 = conditionResults2.iterator();
                while (it3.hasNext()) {
                    if (!((com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult) it3.next()).getMatched()) {
                        z = false;
                        break;
                    }
                }
                z = true;
                conditionResults = hoYoFlagDebugInfo.getConditionResults();
                if ((conditionResults instanceof java.util.Collection) || !conditionResults.isEmpty()) {
                    it = conditionResults.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (!((com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult) it.next()).getMatched() && (i = i + 1) < 0) {
                            Ny.H.Y();
                        }
                    }
                } else {
                    i = 0;
                }
                if (z) {
                    str = "条件 (" + i + '/' + hoYoFlagDebugInfo.getConditionResults().size() + " 不满足) ▸";
                } else {
                    str = "条件 (" + hoYoFlagDebugInfo.getConditionResults().size() + '/' + hoYoFlagDebugInfo.getConditionResults().size() + " 满足) ▸";
                }
                final android.widget.LinearLayout linearLayout32 = new android.widget.LinearLayout(this);
                linearLayout32.setOrientation(1);
                android.widget.TextView textView32 = new android.widget.TextView(this);
                textView32.setText(str);
                textView32.setTextSize(2, 12.0f);
                textView32.setTextColor(!z ? COLOR_HIT : COLOR_MISS);
                textView32.setPadding(0, dp(6), 0, dp(4));
                textView32.setOnClickListener(new android.view.View.OnClickListener() { // from class: Dt.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(android.view.View view) {
                        com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$17$lambda$16(this.a, hoYoFlagDebugInfo, linearLayout32, view);
                    }
                });
                linearLayout32.addView(textView32);
                it2 = hoYoFlagDebugInfo.getConditionResults().iterator();
                while (it2.hasNext()) {
                    android.view.View viewBuildConditionRow = buildConditionRow(it2.next());
                    viewBuildConditionRow.setVisibility(this.expandedKeys.contains(hoYoFlagDebugInfo.getKey()) ? 0 : 8);
                    linearLayout32.addView(viewBuildConditionRow);
                }
                linearLayout.addView(linearLayout32);
            }
        }
        if (hoYoFlagDebugInfo.getHasOverride()) {
            java.lang.String overrideValue = (hoYoFlagDebugInfo.getOverrideValue() == null || kotlin.jvm.internal.K.g(hoYoFlagDebugInfo.getOverrideValue(), "__FLAG_MISS__")) ? "(不命中)" : hoYoFlagDebugInfo.getOverrideValue();
            android.widget.TextView textView4 = new android.widget.TextView(this);
            textView4.setText("覆盖值: " + overrideValue);
            textView4.setTextSize(2, 12.0f);
            textView4.setTextColor(COLOR_OVERRIDE);
            textView4.setPadding(0, dp(6), 0, dp(2));
            linearLayout.addView(textView4);
        }
        linearLayout.addView(makeDivider());
        android.widget.LinearLayout linearLayout4 = new android.widget.LinearLayout(this);
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(0, dp(4), 0, 0);
        linearLayout4.addView(makeActionButton$default(this, "命中", false, new kotlin.jvm.functions.Function0() { // from class: Dt.h
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$21(this.a, hoYoFlagDebugInfo);
            }
        }, 2, null));
        linearLayout4.addView(makeActionButton$default(this, "不命中", false, new kotlin.jvm.functions.Function0() { // from class: Dt.i
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$22(this.a, hoYoFlagDebugInfo);
            }
        }, 2, null));
        linearLayout4.addView(makeActionButton$default(this, "自定义", false, new kotlin.jvm.functions.Function0() { // from class: Dt.j
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$23(this.a, hoYoFlagDebugInfo);
            }
        }, 2, null));
        if (hoYoFlagDebugInfo.getHasOverride()) {
            linearLayout4.addView(makeActionButton(com.mihoyo.platform.account.miyosummer.constant.Tips.DELETE, true, new kotlin.jvm.functions.Function0() { // from class: Dt.k
                public final java.lang.Object invoke() {
                    return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.buildFlagCard$lambda$24(this.a, hoYoFlagDebugInfo);
                }
            }));
        }
        linearLayout.addView(linearLayout4);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildFlagCard$lambda$17$lambda$16(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo, android.widget.LinearLayout linearLayout, android.view.View view) {
        int i = 1;
        if (hoYoDebugPanelActivity.expandedKeys.contains(hoYoFlagDebugInfo.getKey())) {
            hoYoDebugPanelActivity.expandedKeys.remove(hoYoFlagDebugInfo.getKey());
            int childCount = linearLayout.getChildCount();
            while (i < childCount) {
                linearLayout.getChildAt(i).setVisibility(8);
                i++;
            }
            return;
        }
        hoYoDebugPanelActivity.expandedKeys.add(hoYoFlagDebugInfo.getKey());
        int childCount2 = linearLayout.getChildCount();
        while (i < childCount2) {
            linearLayout.getChildAt(i).setVisibility(0);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 buildFlagCard$lambda$21(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        hoYoDebugPanelActivity.getClient().setOverride(hoYoFlagDebugInfo.getKey(), hoYoFlagDebugInfo.getServerValue());
        hoYoDebugPanelActivity.reloadData();
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 buildFlagCard$lambda$22(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        hoYoDebugPanelActivity.getClient().setOverride(hoYoFlagDebugInfo.getKey(), "__FLAG_MISS__");
        hoYoDebugPanelActivity.reloadData();
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 buildFlagCard$lambda$23(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        hoYoDebugPanelActivity.showOverrideDialog(hoYoFlagDebugInfo);
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 buildFlagCard$lambda$24(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        hoYoDebugPanelActivity.getClient().removeOverride(hoYoFlagDebugInfo.getKey());
        hoYoDebugPanelActivity.reloadData();
        return Ky.N0.a;
    }

    private final android.view.View buildRootView() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(COLOR_GROUPED_BACKGROUND);
        linearLayout.addView(makeTopBar());
        android.widget.EditText editText = new android.widget.EditText(this);
        editText.setHint("按 Key 搜索…");
        editText.setSingleLine();
        editText.setPadding(dp(16), dp(8), dp(16), dp(8));
        editText.setTextSize(2, 15.0f);
        editText.setBackground(roundedBackground(-1, COLOR_SEPARATOR, 10));
        editText.addTextChangedListener(new com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.c());
        this.searchInput = editText;
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, dp(44));
        layoutParams.leftMargin = dp(16);
        layoutParams.rightMargin = dp(16);
        layoutParams.topMargin = dp(8);
        Ky.N0 n0 = Ky.N0.a;
        linearLayout.addView(editText, layoutParams);
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setPadding(dp(16), dp(10), dp(16), dp(6));
        textView.setTextSize(2, 13.0f);
        textView.setTextColor(-7829368);
        this.countLabel = textView;
        linearLayout.addView(textView, new android.widget.LinearLayout.LayoutParams(-1, -2));
        android.widget.ScrollView scrollView = new android.widget.ScrollView(this);
        scrollView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f));
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(dp(16), dp(4), dp(16), dp(16));
        this.listContainer = linearLayout2;
        scrollView.addView(linearLayout2, new android.widget.LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(scrollView);
        return linearLayout;
    }

    private final int dp(int i) {
        return (int) android.util.TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    private final java.lang.String formatBuckets(java.util.List<? extends java.util.List<java.lang.Integer>> list) {
        return list.isEmpty() ? "[]" : Ny.S.p3(list, (java.lang.CharSequence) null, "[", "]", 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: Dt.d
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.formatBuckets$lambda$43((java.util.List) obj);
            }
        }, 25, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence formatBuckets$lambda$43(java.util.List list) {
        kotlin.jvm.internal.K.p(list, "range");
        if (list.size() < 2) {
            return list.toString();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append('[');
        sb.append(((java.lang.Number) list.get(0)).intValue());
        sb.append(v40.C1658g.c);
        sb.append(((java.lang.Number) list.get(1)).intValue());
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient getClient() {
        return com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.Companion.k();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    private final java.lang.String groupMatchMethod(com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) throws Ky.J {
        switch (com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.b.a[hoYoFlagDebugInfo.getMatchReason().ordinal()]) {
            case 1:
                return "白名单命中";
            case 2:
                return "分桶命中，当前桶号 " + hoYoFlagDebugInfo.getBucket();
            case 3:
                return "未命中分桶，当前桶号 " + hoYoFlagDebugInfo.getBucket();
            case 4:
                return "条件不满足，未进入分组";
            case 5:
                return "手动覆盖";
            case 6:
                return "全量命中";
            case 7:
                return "规则未找到";
            default:
                throw new Ky.J();
        }
    }

    private final android.view.View makeActionButton(java.lang.String str, boolean z, final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(2, 13.0f);
        textView.setTextColor(z ? COLOR_MISS : COLOR_LINK);
        textView.setPadding(0, dp(10), 0, dp(10));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(dp(4));
        textView.setLayoutParams(layoutParams);
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: Dt.f
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return textView;
    }

    public static /* synthetic */ android.view.View makeActionButton$default(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, java.lang.String str, boolean z, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return hoYoDebugPanelActivity.makeActionButton(str, z, function0);
    }

    private final android.view.View makeDivider() {
        android.view.View view = new android.view.View(this);
        view.setBackgroundColor(COLOR_SEPARATOR);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, 1);
        layoutParams.topMargin = dp(6);
        layoutParams.bottomMargin = dp(6);
        view.setLayoutParams(layoutParams);
        return view;
    }

    private final android.view.View makeGroupCard(Dt.n nVar) {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(10), dp(8), dp(10), dp(8));
        linearLayout.setBackground(roundedBackground(android.graphics.Color.parseColor(nVar.p() ? "#F1FFF5" : "#F7F8FA"), nVar.p() ? COLOR_HIT : android.graphics.Color.parseColor("#E2E5EA"), 8));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(4);
        linearLayout.setLayoutParams(layoutParams);
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText('#' + nVar.k() + "  " + nVar.l());
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(nVar.p() ? COLOR_HIT : -12303292);
        textView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textView);
        android.widget.TextView textView2 = new android.widget.TextView(this);
        textView2.setText(nVar.p() ? "命中" : "未命中");
        textView2.setTextSize(2, 11.0f);
        textView2.setTextColor(nVar.p() ? COLOR_HIT : -7829368);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(nVar.m());
        sb.append('%');
        linearLayout.addView(makeGroupDetailRow("流量", sb.toString()));
        linearLayout.addView(makeGroupDetailRow("分桶", formatBuckets(nVar.j())));
        linearLayout.addView(makeGroupDetailRow("白名单", java.lang.String.valueOf(nVar.o())));
        linearLayout.addView(makeGroupDetailRow("组值", nVar.n()));
        return linearLayout;
    }

    private final android.view.View makeGroupDetailRow(java.lang.String str, java.lang.String str2) {
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText(str + "  " + str2);
        textView.setTextSize(2, 11.0f);
        textView.setTextColor(-12303292);
        textView.setPadding(0, dp(2), 0, 0);
        return textView;
    }

    private final android.view.View makeGroupSection(com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, dp(4), 0, dp(2));
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText("分组配置 (" + hoYoFlagDebugInfo.getGroups().size() + ')');
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-7829368);
        textView.setPadding(0, dp(6), 0, dp(4));
        linearLayout.addView(textView);
        java.util.Iterator<Dt.n> it = hoYoFlagDebugInfo.getGroups().iterator();
        while (it.hasNext()) {
            linearLayout.addView(makeGroupCard(it.next()));
        }
        return linearLayout;
    }

    private final android.view.View makeInfoRow(java.lang.String str, java.lang.String str2) {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(0, dp(2), 0, dp(2));
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText(str);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-7829368);
        textView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(dp(64), -2));
        linearLayout.addView(textView);
        android.widget.TextView textView2 = new android.widget.TextView(this);
        textView2.setText(str2);
        textView2.setTypeface(android.graphics.Typeface.MONOSPACE);
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(android.graphics.Color.parseColor("#374151"));
        textView2.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView2);
        return linearLayout;
    }

    private final android.view.View makeToolbarTextButton(java.lang.String str, boolean z, final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(z ? COLOR_MISS : COLOR_LINK);
        textView.setPadding(dp(8), dp(8), dp(8), dp(8));
        textView.setMinWidth(dp(44));
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: Dt.c
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return textView;
    }

    public static /* synthetic */ android.view.View makeToolbarTextButton$default(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, java.lang.String str, boolean z, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return hoYoDebugPanelActivity.makeToolbarTextButton(str, z, function0);
    }

    private final android.view.View makeTopBar() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(dp(16), dp(10), dp(16), dp(6));
        linearLayout.setBackgroundColor(COLOR_GROUPED_BACKGROUND);
        linearLayout.addView(makeToolbarTextButton$default(this, "关闭", false, new kotlin.jvm.functions.Function0() { // from class: Dt.l
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.makeTopBar$lambda$26(this.a);
            }
        }, 2, null));
        android.widget.TextView textView = new android.widget.TextView(this);
        textView.setText("功能开关调试");
        textView.setGravity(17);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setTextSize(2, 18.0f);
        textView.setTextColor(android.graphics.Color.parseColor("#1F2937"));
        textView.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView);
        linearLayout.addView(makeToolbarTextButton$default(this, "刷新", false, new kotlin.jvm.functions.Function0() { // from class: Dt.m
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.makeTopBar$lambda$28(this.a);
            }
        }, 2, null));
        linearLayout.addView(makeToolbarTextButton("清除覆盖", true, new kotlin.jvm.functions.Function0() { // from class: Dt.b
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.makeTopBar$lambda$29(this.a);
            }
        }));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 makeTopBar$lambda$26(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity) {
        hoYoDebugPanelActivity.finish();
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 makeTopBar$lambda$28(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity) {
        hoYoDebugPanelActivity.onRefresh();
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 makeTopBar$lambda$29(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity) {
        hoYoDebugPanelActivity.onClearOverrides();
        return Ky.N0.a;
    }

    private final java.lang.String matchedGroupBuckets(com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        java.lang.Object next;
        if (hoYoFlagDebugInfo.getMatchReason() != com.mihoyo.sdk.featureflag.HoYoMatchReason.PERCENTAGE_HIT) {
            return null;
        }
        java.util.Iterator<T> it = hoYoFlagDebugInfo.getGroups().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Dt.n) next).p()) {
                break;
            }
        }
        Dt.n nVar = (Dt.n) next;
        if (nVar != null) {
            return formatBuckets(nVar.j());
        }
        return null;
    }

    private final void onClearOverrides() {
        getClient().clearAllOverrides();
        reloadData();
    }

    private final void onRefresh() {
        refreshFromRemote();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    private final java.lang.String reasonDisplayText(com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason) throws Ky.J {
        switch (com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.b.a[hoYoMatchReason.ordinal()]) {
            case 1:
                return "白名单命中";
            case 2:
                return "百分比命中";
            case 3:
                return "百分比未命中";
            case 4:
                return "条件不满足";
            case 5:
                return "手动覆盖";
            case 6:
                return "全量";
            case 7:
                return "规则未找到";
            default:
                throw new Ky.J();
        }
    }

    private final void refreshFromRemote() {
        android.widget.TextView textView = this.countLabel;
        if (textView == null) {
            kotlin.jvm.internal.K.S("countLabel");
            textView = null;
        }
        textView.setText("正在刷新线上配置…");
        W00.i.e(this.scope, (Wy.j) null, (W00.V) null, new com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.d(null), 3, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadData() {
        this.allFlags = getClient().getDebugInfoList();
        applyFilter();
    }

    private final android.graphics.drawable.GradientDrawable roundedBackground(int i, int i2, int i3) {
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(i);
        if (i2 != 0) {
            gradientDrawable.setStroke(dp(1), i2);
        }
        gradientDrawable.setCornerRadius(dp(i3));
        return gradientDrawable;
    }

    private final void showOverrideDialog(final com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        java.lang.String overrideValue;
        final android.widget.EditText editText = new android.widget.EditText(this);
        editText.setSingleLine();
        java.lang.String str = "";
        if (!kotlin.jvm.internal.K.g(hoYoFlagDebugInfo.getOverrideValue(), "__FLAG_MISS__") && (overrideValue = hoYoFlagDebugInfo.getOverrideValue()) != null) {
            str = overrideValue;
        }
        editText.setText(str);
        editText.setHint("输入覆盖值");
        editText.setPadding(dp(16), dp(8), dp(16), dp(8));
        android.app.AlertDialog.Builder negativeButton = new android.app.AlertDialog.Builder(this).setTitle("自定义覆盖值").setMessage("Flag: " + hoYoFlagDebugInfo.getKey()).setView(editText).setPositiveButton(com.mihoyo.platform.account.sdk.constant.Tips.CONFIRM, new android.content.DialogInterface.OnClickListener() { // from class: Dt.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.showOverrideDialog$lambda$45(editText, this, hoYoFlagDebugInfo, dialogInterface, i);
            }
        }).setNegativeButton("取消", (android.content.DialogInterface.OnClickListener) null);
        if (hoYoFlagDebugInfo.getHasOverride()) {
            negativeButton.setNeutralButton("删除覆盖", new android.content.DialogInterface.OnClickListener() { // from class: Dt.e
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity.showOverrideDialog$lambda$46(this.a, hoYoFlagDebugInfo, dialogInterface, i);
                }
            });
        }
        negativeButton.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverrideDialog$lambda$45(android.widget.EditText editText, com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo, android.content.DialogInterface dialogInterface, int i) {
        java.lang.String string = editText.getText().toString();
        if (JA.P.O3(string)) {
            return;
        }
        hoYoDebugPanelActivity.getClient().setOverride(hoYoFlagDebugInfo.getKey(), string);
        hoYoDebugPanelActivity.reloadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverrideDialog$lambda$46(com.mihoyo.sdk.featureflag.debug.HoYoDebugPanelActivity hoYoDebugPanelActivity, com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo, android.content.DialogInterface dialogInterface, int i) {
        hoYoDebugPanelActivity.getClient().removeOverride(hoYoFlagDebugInfo.getKey());
        hoYoDebugPanelActivity.reloadData();
    }

    private final int statusColor(com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        if (hoYoFlagDebugInfo.getMatchReason() == com.mihoyo.sdk.featureflag.HoYoMatchReason.MANUAL_OVERRIDE) {
            return COLOR_OVERRIDE;
        }
        if (hoYoFlagDebugInfo.isHit()) {
            return COLOR_HIT;
        }
        return -7829368;
    }

    private final java.lang.String statusText(com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo) {
        return hoYoFlagDebugInfo.getMatchReason() == com.mihoyo.sdk.featureflag.HoYoMatchReason.MANUAL_OVERRIDE ? "覆盖" : hoYoFlagDebugInfo.isHit() ? "命中" : "未命中";
    }

    @Override // android.app.Activity
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (!com.mihoyo.sdk.featureflag.HoYoFeatureFlagClient.Companion.u()) {
            finish();
            return;
        }
        android.app.ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        setContentView(buildRootView());
        reloadData();
        refreshFromRemote();
    }

    @Override // android.app.Activity
    public boolean onNavigateUp() {
        finish();
        return true;
    }
}

package com.mihoyo.platform.account.miyosummer.widgets;

@kotlin.jvm.internal.r0({"SMAP\nVerificationCodeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerificationCodeView.kt\ncom/mihoyo/platform/account/miyosummer/widgets/VerificationCodeView\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,302:1\n58#2:303\n71#2,10:304\n93#2,3:314\n*S KotlinDebug\n*F\n+ 1 VerificationCodeView.kt\ncom/mihoyo/platform/account/miyosummer/widgets/VerificationCodeView\n*L\n157#1:303\n157#1:304,10\n157#1:314,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VerificationCodeView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.Companion Companion = new com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.Companion(null);
    public static final int MSG_HIDE_CURSOR = 1;
    public static final int MSG_SHOW_CURSOR = 2;
    public static final long cursorInterval = 500;
    private int codeColor;
    private int codeCorner;
    private int codeHeight;
    private int codeMargin;
    private int codeNumber;
    private int codeStrokeColor;
    private int codeStrokeWidth;
    private int codeWidth;
    private int cursorColor;
    private int cursorCorner;
    private int cursorHeight;
    private android.view.View cursorView;
    private int cursorWidth;
    private android.widget.EditText editText;

    @D60.l
    private final com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView$handler$1 handler;
    private android.widget.LinearLayout linearLayout;

    @D60.m
    private com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener listener;
    private int textColor;
    private float textSize;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public VerificationCodeView(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    private final void initAttr(android.content.Context context, android.util.AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        android.content.res.TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView);
        kotlin.jvm.internal.K.o(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.VerificationCodeView)");
        this.codeNumber = typedArrayObtainStyledAttributes.getInteger(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_number, getResources().getInteger(com.mihoyo.platform.account.miyosummer.R.integer.verify_code_number));
        this.textSize = typedArrayObtainStyledAttributes.getDimension(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_text_size, getResources().getDimension(com.mihoyo.platform.account.miyosummer.R.dimen.verify_text_size));
        this.textColor = typedArrayObtainStyledAttributes.getColor(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_text_color, d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.text_normal));
        this.codeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_width, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_code_width));
        this.codeHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_height, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_code_height));
        this.codeMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_margin, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_code_margin));
        this.codeColor = typedArrayObtainStyledAttributes.getColor(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_color, d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.btn_gray));
        this.codeCorner = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_corner, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_code_corner));
        this.codeStrokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_stroke_width, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_code_stroke_width));
        this.codeStrokeColor = typedArrayObtainStyledAttributes.getColor(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_code_stroke_color, d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.btn_gray));
        this.cursorWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_cursor_width, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_cursor_width));
        this.cursorHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_cursor_height, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_cursor_height));
        this.cursorColor = typedArrayObtainStyledAttributes.getColor(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_cursor_color, d2.d.getColor(context, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
        this.cursorCorner = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.styleable.VerificationCodeView_verify_cursor_corner, getResources().getDimensionPixelSize(com.mihoyo.platform.account.miyosummer.R.dimen.verify_cursor_corner));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void initAttr$default(com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView, android.content.Context context, android.util.AttributeSet attributeSet, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        verificationCodeView.initAttr(context, attributeSet);
    }

    private final void initCursorView() {
        this.cursorView = new android.view.View(getContext());
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(this.cursorColor);
        gradientDrawable.setCornerRadius(this.cursorCorner);
        android.view.View view = this.cursorView;
        android.view.View view2 = null;
        if (view == null) {
            kotlin.jvm.internal.K.S("cursorView");
            view = null;
        }
        view.setBackground(gradientDrawable);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(this.cursorWidth, this.cursorHeight);
        layoutParams.gravity = 16;
        layoutParams.leftMargin = -this.cursorWidth;
        android.view.View view3 = this.cursorView;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("cursorView");
        } else {
            view2 = view3;
        }
        addView(view2, layoutParams);
        getViewTreeObserver().addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.initCursorView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                android.widget.LinearLayout linearLayout = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.linearLayout;
                android.widget.EditText editText = null;
                if (linearLayout == null) {
                    kotlin.jvm.internal.K.S("linearLayout");
                    linearLayout = null;
                }
                if (linearLayout.getChildCount() > 0) {
                    com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this;
                    android.widget.LinearLayout linearLayout2 = verificationCodeView.linearLayout;
                    if (linearLayout2 == null) {
                        kotlin.jvm.internal.K.S("linearLayout");
                        linearLayout2 = null;
                    }
                    verificationCodeView.codeWidth = linearLayout2.getChildAt(0).getWidth();
                    com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView2 = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this;
                    android.widget.EditText editText2 = verificationCodeView2.editText;
                    if (editText2 == null) {
                        kotlin.jvm.internal.K.S("editText");
                    } else {
                        editText = editText2;
                    }
                    verificationCodeView2.setCursorMargin(editText.length());
                    sendEmptyMessageDelayed(1, 500L);
                }
                com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private final void initEditText() {
        android.widget.EditText editText = new android.widget.EditText(getContext());
        this.editText = editText;
        editText.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(6)});
        android.widget.EditText editText2 = this.editText;
        android.widget.EditText editText3 = null;
        if (editText2 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText2 = null;
        }
        editText2.setImeOptions(x60.c.C);
        android.widget.EditText editText4 = this.editText;
        if (editText4 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText4 = null;
        }
        editText4.setInputType(2);
        android.widget.EditText editText5 = this.editText;
        if (editText5 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText5 = null;
        }
        editText5.setAlpha(0.0f);
        android.widget.EditText editText6 = this.editText;
        if (editText6 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText6 = null;
        }
        editText6.setGravity(17);
        android.widget.EditText editText7 = this.editText;
        if (editText7 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText7 = null;
        }
        editText7.setCursorVisible(true);
        android.widget.EditText editText8 = this.editText;
        if (editText8 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText8 = null;
        }
        editText8.setTextSize(0.01f);
        android.widget.EditText editText9 = this.editText;
        if (editText9 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText9 = null;
        }
        editText9.setBackgroundColor(0);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -1);
        android.widget.EditText editText10 = this.editText;
        if (editText10 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText10 = null;
        }
        addView(editText10, layoutParams);
        android.widget.EditText editText11 = this.editText;
        if (editText11 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText11 = null;
        }
        editText11.addTextChangedListener(new android.text.TextWatcher() { // from class: com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView$initEditText$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@D60.m android.text.Editable editable) {
                com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener iCodeChangeListener;
                java.lang.String string = JA.P.b6(java.lang.String.valueOf(editable)).toString();
                android.widget.EditText editText12 = this.this$0.editText;
                if (editText12 == null) {
                    kotlin.jvm.internal.K.S("editText");
                    editText12 = null;
                }
                editText12.setCursorVisible(string.length() == 0);
                android.widget.LinearLayout linearLayout = this.this$0.linearLayout;
                if (linearLayout == null) {
                    kotlin.jvm.internal.K.S("linearLayout");
                    linearLayout = null;
                }
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    android.widget.LinearLayout linearLayout2 = this.this$0.linearLayout;
                    if (linearLayout2 == null) {
                        kotlin.jvm.internal.K.S("linearLayout");
                        linearLayout2 = null;
                    }
                    android.view.View childAt = linearLayout2.getChildAt(i);
                    kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type android.widget.TextView");
                    android.widget.TextView textView = (android.widget.TextView) childAt;
                    if (i < string.length()) {
                        textView.setText(java.lang.String.valueOf(string.charAt(i)));
                    } else {
                        textView.setText((java.lang.CharSequence) null);
                    }
                    if (string.length() == 0) {
                        this.this$0.setCursorMargin(0);
                    } else if (i == string.length() - 1) {
                        this.this$0.setCursorMargin(i + 1);
                    }
                }
                if (java.lang.String.valueOf(editable).length() != 6 || (iCodeChangeListener = this.this$0.listener) == null) {
                    return;
                }
                iCodeChangeListener.onCodeChange(java.lang.String.valueOf(editable));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@D60.m java.lang.CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@D60.m java.lang.CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        android.widget.EditText editText12 = this.editText;
        if (editText12 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText12 = null;
        }
        editText12.setOnKeyListener(new android.view.View.OnKeyListener() { // from class: com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.initEditText.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(@D60.m android.view.View view, int i, @D60.m android.view.KeyEvent keyEvent) {
                if (!(i == 67) || !(keyEvent != null && keyEvent.getAction() == 0)) {
                    return false;
                }
                com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.clearText();
                return true;
            }
        });
        android.widget.EditText editText13 = this.editText;
        if (editText13 == null) {
            kotlin.jvm.internal.K.S("editText");
            editText13 = null;
        }
        editText13.setOnFocusChangeListener(new android.view.View.OnFocusChangeListener() { // from class: com.mihoyo.platform.account.miyosummer.widgets.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(android.view.View view, boolean z) {
                com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.initEditText$lambda$1(this.a, view, z);
            }
        });
        android.widget.EditText editText14 = this.editText;
        if (editText14 == null) {
            kotlin.jvm.internal.K.S("editText");
        } else {
            editText3 = editText14;
        }
        android.view.ViewTreeObserver viewTreeObserver = editText3.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.initEditText.4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    try {
                        android.widget.EditText editText15 = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.editText;
                        java.lang.Boolean boolValueOf = null;
                        android.widget.EditText editText16 = null;
                        if (editText15 == null) {
                            kotlin.jvm.internal.K.S("editText");
                            editText15 = null;
                        }
                        editText15.setFocusable(true);
                        android.widget.EditText editText17 = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.editText;
                        if (editText17 == null) {
                            kotlin.jvm.internal.K.S("editText");
                            editText17 = null;
                        }
                        editText17.setFocusableInTouchMode(true);
                        android.widget.EditText editText18 = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.editText;
                        if (editText18 == null) {
                            kotlin.jvm.internal.K.S("editText");
                            editText18 = null;
                        }
                        editText18.requestFocus();
                        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.getContext().getSystemService("input_method");
                        if (inputMethodManager != null) {
                            android.widget.EditText editText19 = com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.editText;
                            if (editText19 == null) {
                                kotlin.jvm.internal.K.S("editText");
                            } else {
                                editText16 = editText19;
                            }
                            boolValueOf = java.lang.Boolean.valueOf(inputMethodManager.showSoftInput(editText16, 0));
                        }
                        if (kotlin.jvm.internal.K.g(boolValueOf, java.lang.Boolean.TRUE)) {
                            com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                    } catch (java.lang.Exception e) {
                        e.printStackTrace();
                        com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEditText$lambda$1(com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView verificationCodeView, android.view.View view, boolean z) {
        com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener iCodeChangeListener;
        kotlin.jvm.internal.K.p(verificationCodeView, "this$0");
        if (!view.hasFocus() || (iCodeChangeListener = verificationCodeView.listener) == null) {
            return;
        }
        iCodeChangeListener.onClick();
    }

    private final void initTextView() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        this.linearLayout = linearLayout;
        linearLayout.setOrientation(0);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -1);
        android.widget.LinearLayout linearLayout2 = this.linearLayout;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.K.S("linearLayout");
            linearLayout2 = null;
        }
        addView(linearLayout2, layoutParams);
        int i = this.codeNumber;
        for (int i2 = 0; i2 < i; i2++) {
            android.widget.TextView textView = new android.widget.TextView(getContext());
            textView.setTextColor(this.textColor);
            textView.setTextSize(0, this.textSize);
            textView.setGravity(17);
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(this.codeWidth, this.codeHeight);
            if (i2 != 0) {
                layoutParams2.leftMargin = this.codeMargin;
            }
            android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
            gradientDrawable.setStroke(this.codeStrokeWidth, this.codeStrokeColor);
            gradientDrawable.setCornerRadius(this.codeCorner);
            gradientDrawable.setColor(this.codeColor);
            textView.setBackground(gradientDrawable);
            android.widget.LinearLayout linearLayout3 = this.linearLayout;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.K.S("linearLayout");
                linearLayout3 = null;
            }
            linearLayout3.addView(textView, layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCursorMargin(int i) {
        int x;
        android.widget.LinearLayout linearLayout = this.linearLayout;
        android.view.View view = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("linearLayout");
            linearLayout = null;
        }
        if (i < linearLayout.getChildCount()) {
            android.widget.LinearLayout linearLayout2 = this.linearLayout;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.K.S("linearLayout");
                linearLayout2 = null;
            }
            android.view.View childAt = linearLayout2.getChildAt(i);
            kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type android.widget.TextView");
            x = (int) ((((android.widget.TextView) childAt).getX() + (this.codeWidth / 2)) - (this.cursorWidth / 2));
        } else {
            x = -this.cursorWidth;
        }
        android.view.View view2 = this.cursorView;
        if (view2 == null) {
            kotlin.jvm.internal.K.S("cursorView");
            view2 = null;
        }
        android.view.ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        kotlin.jvm.internal.K.n(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        android.widget.FrameLayout.LayoutParams layoutParams2 = (android.widget.FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = x;
        android.view.View view3 = this.cursorView;
        if (view3 == null) {
            kotlin.jvm.internal.K.S("cursorView");
        } else {
            view = view3;
        }
        view.setLayoutParams(layoutParams2);
    }

    public final void clearText() {
        android.widget.EditText editText = this.editText;
        if (editText == null) {
            kotlin.jvm.internal.K.S("editText");
            editText = null;
        }
        android.text.Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeMessages(1);
        removeMessages(2);
        super.onDetachedFromWindow();
    }

    public final void setOnCodeChangeListener(@D60.m com.mihoyo.platform.account.miyosummer.widgets.ICodeChangeListener iCodeChangeListener) {
        this.listener = iCodeChangeListener;
    }

    public final void setText(@D60.m java.lang.String str) {
        if (str == null || JA.P.b6(str).toString().length() == 0) {
            return;
        }
        android.widget.LinearLayout linearLayout = this.linearLayout;
        android.widget.EditText editText = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.K.S("linearLayout");
            linearLayout = null;
        }
        if (linearLayout.getChildCount() != this.codeNumber) {
            return;
        }
        int iB = uz.u.B(str.length(), this.codeNumber);
        for (int i = 0; i < iB; i++) {
            android.widget.LinearLayout linearLayout2 = this.linearLayout;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.K.S("linearLayout");
                linearLayout2 = null;
            }
            android.view.View childAt = linearLayout2.getChildAt(i);
            kotlin.jvm.internal.K.n(childAt, "null cannot be cast to non-null type android.widget.TextView");
            ((android.widget.TextView) childAt).setText(java.lang.String.valueOf(str.charAt(i)));
        }
        android.widget.EditText editText2 = this.editText;
        if (editText2 == null) {
            kotlin.jvm.internal.K.S("editText");
        } else {
            editText = editText2;
        }
        java.lang.String strSubstring = str.substring(0, iB);
        kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        editText.setText(strSubstring);
    }

    public /* synthetic */ VerificationCodeView(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView$handler$1] */
    @kz.j
    public VerificationCodeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        final android.os.Looper mainLooper = android.os.Looper.getMainLooper();
        this.handler = new android.os.Handler(mainLooper) { // from class: com.mihoyo.platform.account.miyosummer.widgets.VerificationCodeView$handler$1
            @Override // android.os.Handler
            public void handleMessage(@D60.l android.os.Message message) {
                kotlin.jvm.internal.K.p(message, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                int i = message.what;
                android.view.View view = null;
                if (i == 1) {
                    android.view.View view2 = this.this$0.cursorView;
                    if (view2 == null) {
                        kotlin.jvm.internal.K.S("cursorView");
                    } else {
                        view = view2;
                    }
                    view.setVisibility(8);
                    sendEmptyMessageDelayed(2, 500L);
                    return;
                }
                if (i == 2) {
                    android.view.View view3 = this.this$0.cursorView;
                    if (view3 == null) {
                        kotlin.jvm.internal.K.S("cursorView");
                    } else {
                        view = view3;
                    }
                    view.setVisibility(0);
                    sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
        initAttr(context, attributeSet);
        initEditText();
        initTextView();
        initCursorView();
    }
}

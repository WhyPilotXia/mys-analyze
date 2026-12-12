package com.mihoyo.platform.account.miyosummer.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AgreementSpanUtils {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils INSTANCE = new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils();

    public static abstract class ClickableAgreementSpan extends android.text.style.ClickableSpan {
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@D60.l android.text.TextPaint textPaint) {
            kotlin.jvm.internal.K.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            textPaint.setColor(d2.d.getColor(applicationContext, com.mihoyo.platform.account.miyosummer.R.color.mys_blue));
            textPaint.setUnderlineText(false);
        }
    }

    public static class NormalAgreementSpan extends android.text.style.ClickableSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(@D60.l android.view.View view) {
            kotlin.jvm.internal.K.p(view, "widget");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@D60.l android.text.TextPaint textPaint) {
            kotlin.jvm.internal.K.p(textPaint, "ds");
            super.updateDrawState(textPaint);
            android.content.Context applicationContext = com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            textPaint.setColor(d2.d.getColor(applicationContext, com.mihoyo.platform.account.miyosummer.R.color.text_tab));
            textPaint.setUnderlineText(false);
        }
    }

    public static final class PrivacyProtocolSpan extends com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.ClickableAgreementSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(@D60.l android.view.View view) {
            kotlin.jvm.internal.K.p(view, "widget");
            android.content.Context activity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getActivity();
            if (activity == null) {
                return;
            }
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openAgreementWeb(activity, com.mihoyo.platform.account.sdk.constant.PorteConst.PRIVACY_PROTOCOL_URL);
        }
    }

    public static final class TelecomProtocolSpan extends com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.ClickableAgreementSpan {

        @D60.l
        private final java.lang.String clickUrl;

        public TelecomProtocolSpan(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "clickUrl");
            this.clickUrl = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@D60.l android.view.View view) {
            kotlin.jvm.internal.K.p(view, "widget");
            android.content.Context activity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getActivity();
            if (activity == null) {
                return;
            }
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openAgreementWeb(activity, this.clickUrl);
        }
    }

    public static final class UserProtocolSpan extends com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.ClickableAgreementSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(@D60.l android.view.View view) {
            kotlin.jvm.internal.K.p(view, "widget");
            android.content.Context activity = com.mihoyo.platform.account.miyosummer.view.login.PorteLoginActivity.Companion.getActivity();
            if (activity == null) {
                return;
            }
            com.mihoyo.platform.account.sdk.webview.PorteWebViewHelper.INSTANCE.openAgreementWeb(activity, com.mihoyo.platform.account.sdk.constant.PorteConst.USER_PROTOCOL_URL);
        }
    }

    private AgreementSpanUtils() {
    }

    private final android.text.SpannableString getAgreementSpan(android.content.Context context, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
        java.lang.String str3 = java.lang.String.format(str, java.util.Arrays.copyOf(new java.lang.Object[]{com.mihoyo.platform.account.sdk.constant.Tips.USER_PROTOCOL_NAME, com.mihoyo.platform.account.sdk.constant.Tips.PRIVACY_PROTOCOL_NAME}, 2));
        kotlin.jvm.internal.K.o(str3, "format(format, *args)");
        int length = str2.length();
        int i = length + 11;
        int i2 = length + 12;
        int length2 = str3.length();
        android.text.SpannableString spannableString = new android.text.SpannableString(str3);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.NormalAgreementSpan(), 0, length, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.UserProtocolSpan(), length, i, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.NormalAgreementSpan(), i, i2, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.PrivacyProtocolSpan(), i2, length2, 33);
        return spannableString;
    }

    private final android.text.SpannableString getOneKeyAgreementSpan(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        java.lang.String str5 = " 《" + str + "》 ";
        kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
        java.lang.String str6 = java.lang.String.format(str3, java.util.Arrays.copyOf(new java.lang.Object[]{com.mihoyo.platform.account.sdk.constant.Tips.USER_PROTOCOL_NAME, com.mihoyo.platform.account.sdk.constant.Tips.PRIVACY_PROTOCOL_NAME, str5}, 3));
        kotlin.jvm.internal.K.o(str6, "format(format, *args)");
        int length = str4.length();
        int i = length + 11;
        int i2 = length + 22;
        int i3 = length + 23;
        int length2 = str6.length();
        android.text.SpannableString spannableString = new android.text.SpannableString(str6);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.NormalAgreementSpan(), 0, length, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.UserProtocolSpan(), length, i, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.PrivacyProtocolSpan(), i, i2, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.NormalAgreementSpan(), i2, i3, 33);
        spannableString.setSpan(new com.mihoyo.platform.account.miyosummer.utils.AgreementSpanUtils.TelecomProtocolSpan(str2), i3, length2, 33);
        return spannableString;
    }

    @D60.l
    public final android.text.SpannableString getAgreementDialogSpan(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return getAgreementSpan(context, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_DIALOG_FORMAT, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_DIALOG_PRE);
    }

    @D60.l
    public final android.text.SpannableString getAgreementNoticeSpan(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return getAgreementSpan(context, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_NOTICE_FORMAT, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_NOTICE_PRE);
    }

    @D60.l
    public final android.text.SpannableString getOneKeyAgreementDialogSpan(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "telecomProtocol");
        kotlin.jvm.internal.K.p(str2, "clickUrl");
        return getOneKeyAgreementSpan(context, str, str2, com.mihoyo.platform.account.sdk.constant.Tips.ONEKEY_AGREEMENT_DIALOG_FORMAT, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_DIALOG_PRE);
    }

    @D60.l
    public final android.text.SpannableString getOneKeyAgreementNoticeSpan(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "telecomProtocol");
        kotlin.jvm.internal.K.p(str2, "clickUrl");
        return getOneKeyAgreementSpan(context, str, str2, com.mihoyo.platform.account.sdk.constant.Tips.ONEKEY_AGREEMENT_NOTICE_FORMAT, com.mihoyo.platform.account.sdk.constant.Tips.AGREEMENT_NOTICE_PRE);
    }
}

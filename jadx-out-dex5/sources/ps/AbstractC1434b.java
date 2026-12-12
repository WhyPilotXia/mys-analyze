package ps;

@x0.v(parameters = 1)
/* renamed from: ps.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1434b implements ps.InterfaceC1433a {
    public static final int a = 0;

    @x0.v(parameters = 1)
    /* renamed from: ps.b$a */
    public static final class a extends ps.AbstractC1434b {

        @D60.l
        public static final ps.AbstractC1434b.a b = new ps.AbstractC1434b.a();
        public static final int c = 0;

        /* renamed from: ps.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0165a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption.values().length];
                try {
                    iArr[com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption.COPY.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption.ADD_EMOJI.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public a() {
            super(null);
        }

        @Override // ps.InterfaceC1433a
        public boolean a(@D60.l com.mihoyo.hyperion.message.tab.beans.chat.HoYoMessageBean hoYoMessageBean, @D60.l com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption chatMessageOption) {
            kotlin.jvm.internal.K.p(hoYoMessageBean, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            kotlin.jvm.internal.K.p(chatMessageOption, "option");
            com.mihoyo.hyperion.message.tab.beans.chat.HoYoMessageContent messageContent = hoYoMessageBean.getMessageContent();
            int i = ps.AbstractC1434b.a.C0165a.a[chatMessageOption.ordinal()];
            if (i == 1) {
                return messageContent instanceof com.mihoyo.hyperion.message.tab.beans.chat.EnableCopiedContent;
            }
            if (i != 2) {
                return true;
            }
            return messageContent instanceof com.mihoyo.hyperion.message.tab.beans.chat.EnableAddedEmojiContent;
        }
    }

    @x0.v(parameters = 1)
    /* renamed from: ps.b$b, reason: collision with other inner class name */
    public static final class C0166b extends ps.AbstractC1434b {
        public static final int c = 0;
        public final boolean b;

        /* renamed from: ps.b$b$a */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption.values().length];
                try {
                    iArr[com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption.COPY_UID.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        public C0166b(boolean z) {
            super(null);
            this.b = z;
        }

        @Override // ps.InterfaceC1433a
        public boolean a(@D60.l com.mihoyo.hyperion.message.tab.beans.chat.HoYoMessageBean hoYoMessageBean, @D60.l com.mihoyo.hyperion.message.tab.beans.chat.ChatMessageOption chatMessageOption) {
            kotlin.jvm.internal.K.p(hoYoMessageBean, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            kotlin.jvm.internal.K.p(chatMessageOption, "option");
            if (ps.AbstractC1434b.C0166b.a.a[chatMessageOption.ordinal()] == 1) {
                return this.b;
            }
            return true;
        }
    }

    public /* synthetic */ AbstractC1434b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC1434b() {
    }
}

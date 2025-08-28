package net.daum.android.cafe.activity.notice;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000B2\u00020\u0001:\u0004\b\t\n\u000BB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\f\r\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "Landroid/os/Parcelable;", "tabIndex", "", "<init>", "(I)V", "getTabIndex", "()I", "CafeAction", "OcafeAction", "Chat", "Companion", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$CafeAction;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$Chat;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$OcafeAction;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class MyNoticeTab implements Parcelable {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeTab$CafeAction;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "subTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "<init>", "(Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;)V", "getSubTab", "()Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeAction extends MyNoticeTab {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public final MyNoticeCafeActionSubTab c;

        static {
            CafeAction.CREATOR = new C();
            CafeAction.$stable = 8;
        }

        public CafeAction() {
            this(null, 1, null);
        }

        public CafeAction(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
            A.checkNotNullParameter(myNoticeCafeActionSubTab0, "subTab");
            super(0, null);
            this.c = myNoticeCafeActionSubTab0;
        }

        public CafeAction(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0, int v, s s0) {
            if((v & 1) != 0) {
                myNoticeCafeActionSubTab0 = MyNoticeCafeActionSubTab.Action;
            }
            this(myNoticeCafeActionSubTab0);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final MyNoticeCafeActionSubTab getSubTab() {
            return this.c;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeString(this.c.name());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeTab$Chat;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "subTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "<init>", "(Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;)V", "getSubTab", "()Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Chat extends MyNoticeTab {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public final MyNoticeChatSubTab c;

        static {
            Chat.CREATOR = new D();
            Chat.$stable = 8;
        }

        public Chat() {
            this(null, 1, null);
        }

        public Chat(MyNoticeChatSubTab myNoticeChatSubTab0) {
            A.checkNotNullParameter(myNoticeChatSubTab0, "subTab");
            super(2, null);
            this.c = myNoticeChatSubTab0;
        }

        public Chat(MyNoticeChatSubTab myNoticeChatSubTab0, int v, s s0) {
            if((v & 1) != 0) {
                myNoticeChatSubTab0 = MyNoticeChatSubTab.Chat;
            }
            this(myNoticeChatSubTab0);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final MyNoticeChatSubTab getSubTab() {
            return this.c;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeString(this.c.name());
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005J\u0016\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u0005¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeTab$OcafeAction;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class OcafeAction extends MyNoticeTab {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public static final OcafeAction INSTANCE;

        static {
            OcafeAction.INSTANCE = new OcafeAction(1, null);  // 初始化器: Lnet/daum/android/cafe/activity/notice/MyNoticeTab;-><init>(ILkotlin/jvm/internal/s;)V
            OcafeAction.CREATOR = new G();
            OcafeAction.$stable = 8;
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            parcel0.writeInt(1);
        }
    }

    public static final int $stable;
    public static final F Companion;
    public final int b;

    static {
        MyNoticeTab.Companion = new F(null);
    }

    public MyNoticeTab(int v, s s0) {
        super();
        this.b = v;
    }

    public final int getTabIndex() {
        return this.b;
    }
}


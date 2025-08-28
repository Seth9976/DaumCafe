package net.daum.android.cafe.model.push;

import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b\u0012\b\b\u0002\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BJ\b\u0010\u0014\u001A\u00020\u0015H\u0016J\b\u0010\u0006\u001A\u00020\u0016H\u0016J\n\u0010\u0017\u001A\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0014\u0010\u0005\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/push/OtableNewPostNotiData;", "Lnet/daum/android/cafe/model/push/NotiData;", "title", "", "content", "appURL", "type", "tableId", "", "postId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getTitle", "()Ljava/lang/String;", "getContent", "getAppURL", "getType", "getTableId", "()J", "getPostId", "getNotificationId", "", "Lnet/daum/android/cafe/model/push/PushType;", "rawType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableNewPostNotiData implements NotiData {
    public static final int $stable;
    private final String appURL;
    private final String content;
    private final long postId;
    private final long tableId;
    private final String title;
    private final String type;

    public OtableNewPostNotiData() {
        this(null, null, null, null, 0L, 0L, 0x3F, null);
    }

    public OtableNewPostNotiData(String s, String s1, String s2, String s3, long v, long v1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "appURL");
        super();
        this.title = s;
        this.content = s1;
        this.appURL = s2;
        this.type = s3;
        this.tableId = v;
        this.postId = v1;
    }

    public OtableNewPostNotiData(String s, String s1, String s2, String s3, long v, long v1, int v2, s s4) {
        if((v2 & 8) != 0) {
            s3 = null;
        }
        this(((v2 & 1) == 0 ? s : ""), ((v2 & 2) == 0 ? s1 : ""), ((v2 & 4) == 0 ? s2 : ""), s3, ((v2 & 16) == 0 ? v : 0L), ((v2 & 0x20) == 0 ? v1 : 0L));
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getAppURL() {
        return this.appURL;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getContent() {
        return this.content;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public int getNotificationId() {
        return Objects.hash(new Object[]{this.type, this.tableId, this.postId});
    }

    public final long getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isAppNotice() {
        return NotiData.super.isAppNotice();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isAppUpdate() {
        return NotiData.super.isAppUpdate();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public boolean isMyNoticeGroup() {
        return NotiData.super.isMyNoticeGroup();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public void onCompleted() {
        NotiData.super.onCompleted();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public String rawType() {
        return this.type;
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public MainTab startTab() {
        return NotiData.super.startTab();
    }

    @Override  // net.daum.android.cafe.model.push.NotiData
    public PushType type() {
        return PushType.Companion.by((this.type == null ? "" : this.type));
    }
}


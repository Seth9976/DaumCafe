package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\f¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SuspendProfileModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "profileId", "", "nickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getProfileId", "()Ljava/lang/String;", "getNickname", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SuspendProfileModel implements a {
    public static final int $stable;
    private final String nickname;
    private final String profileId;
    private final long tableId;

    public SuspendProfileModel(long v, String s, String s1) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        super();
        this.tableId = v;
        this.profileId = s;
        this.nickname = s1;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final long getTableId() {
        return this.tableId;
    }
}


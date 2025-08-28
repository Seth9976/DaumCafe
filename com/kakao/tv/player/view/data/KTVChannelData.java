package com.kakao.tv.player.view.data;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0013\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000ER\u0015\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u000B\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001A\u0004\b\u0019\u0010\u0010R\u0013\u0010\r\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0013R\u0013\u0010\f\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0013R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0013¨\u0006\u001D"}, d2 = {"Lcom/kakao/tv/player/view/data/KTVChannelData;", "", "channelId", "", "channelName", "", "channelProfile", "plusFriendId", "plusFriendUuid", "isPlusFriend", "", "hasPlusFriend", "plusFriendName", "plusFriendImage", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "getChannelId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChannelName", "()Ljava/lang/String;", "getChannelProfile", "getHasPlusFriend", "()Z", "setPlusFriend", "(Z)V", "getPlusFriendId", "getPlusFriendImage", "getPlusFriendName", "getPlusFriendUuid", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVChannelData {
    private final Long channelId;
    private final String channelName;
    private final String channelProfile;
    private final boolean hasPlusFriend;
    private boolean isPlusFriend;
    private final Long plusFriendId;
    private final String plusFriendImage;
    private final String plusFriendName;
    private final String plusFriendUuid;

    public KTVChannelData(Long long0, String s, String s1, Long long1, String s2, boolean z, boolean z1, String s3, String s4) {
        A.checkNotNullParameter(s, "channelName");
        super();
        this.channelId = long0;
        this.channelName = s;
        this.channelProfile = s1;
        this.plusFriendId = long1;
        this.plusFriendUuid = s2;
        this.isPlusFriend = z;
        this.hasPlusFriend = z1;
        this.plusFriendName = s3;
        this.plusFriendImage = s4;
    }

    public final Long getChannelId() {
        return this.channelId;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getChannelProfile() {
        return this.channelProfile;
    }

    public final boolean getHasPlusFriend() {
        return this.hasPlusFriend;
    }

    public final Long getPlusFriendId() {
        return this.plusFriendId;
    }

    public final String getPlusFriendImage() {
        return this.plusFriendImage;
    }

    public final String getPlusFriendName() {
        return this.plusFriendName;
    }

    public final String getPlusFriendUuid() {
        return this.plusFriendUuid;
    }

    public final boolean isPlusFriend() {
        return this.isPlusFriend;
    }

    public final void setPlusFriend(boolean z) {
        this.isPlusFriend = z;
    }
}


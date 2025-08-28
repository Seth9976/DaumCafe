package com.kakao.tv.player.models.livelink;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000B\u0010\u000E\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u000F\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ2\u0010\u0011\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001A\u0004\b\u000B\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/models/livelink/LiveStat;", "", "displayTitle", "", "ccuCount", "nextInterval", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getCcuCount", "()Ljava/lang/String;", "getDisplayTitle", "getNextInterval", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/kakao/tv/player/models/livelink/LiveStat;", "equals", "", "other", "hashCode", "", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class LiveStat {
    private final String ccuCount;
    private final String displayTitle;
    private final Long nextInterval;

    public LiveStat() {
        this(null, null, null, 7, null);
    }

    public LiveStat(String s, String s1, Long long0) {
        super();
        this.displayTitle = s;
        this.ccuCount = s1;
        this.nextInterval = long0;
    }

    public LiveStat(String s, String s1, Long long0, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            long0 = null;
        }
        this(s, s1, long0);
    }

    public final String component1() {
        return this.displayTitle;
    }

    public final String component2() {
        return this.ccuCount;
    }

    public final Long component3() {
        return this.nextInterval;
    }

    public final LiveStat copy(String s, String s1, Long long0) {
        return new LiveStat(s, s1, long0);
    }

    public static LiveStat copy$default(LiveStat liveStat0, String s, String s1, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            s = liveStat0.displayTitle;
        }
        if((v & 2) != 0) {
            s1 = liveStat0.ccuCount;
        }
        if((v & 4) != 0) {
            long0 = liveStat0.nextInterval;
        }
        return liveStat0.copy(s, s1, long0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof LiveStat && A.areEqual(this.displayTitle, ((LiveStat)object0).displayTitle) && A.areEqual(this.ccuCount, ((LiveStat)object0).ccuCount) && A.areEqual(this.nextInterval, ((LiveStat)object0).nextInterval);
    }

    public final String getCcuCount() {
        return this.ccuCount;
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final Long getNextInterval() {
        return this.nextInterval;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.displayTitle == null ? 0 : this.displayTitle.hashCode();
        int v2 = this.ccuCount == null ? 0 : this.ccuCount.hashCode();
        Long long0 = this.nextInterval;
        if(long0 != null) {
            v = long0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "LiveStat(displayTitle=" + this.displayTitle + ", ccuCount=" + this.ccuCount + ", nextInterval=" + this.nextInterval + ")";
    }
}


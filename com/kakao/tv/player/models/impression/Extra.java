package com.kakao.tv.player.models.impression;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import r6.c;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u0010\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u000B\u0010\u0011\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u000B\u0010\u0012\u001A\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001A\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\nR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\n¨\u0006\u001A"}, d2 = {"Lcom/kakao/tv/player/models/impression/Extra;", "", "nextIntervalSeconds", "", "displayTitle", "", "totalCcuCount", "updateTime", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTitle", "()Ljava/lang/String;", "getNextIntervalSeconds", "()J", "getTotalCcuCount", "getUpdateTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Extra {
    private final String displayTitle;
    @c("nextInterval")
    private final long nextIntervalSeconds;
    private final String totalCcuCount;
    private final String updateTime;

    public Extra() {
        this(0L, null, null, null, 15, null);
    }

    public Extra(long v, String s, String s1, String s2) {
        super();
        this.nextIntervalSeconds = v;
        this.displayTitle = s;
        this.totalCcuCount = s1;
        this.updateTime = s2;
    }

    public Extra(long v, String s, String s1, String s2, int v1, s s3) {
        if((v1 & 1) != 0) {
            v = 0L;
        }
        this(v, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? s2 : null));
    }

    public final long component1() {
        return this.nextIntervalSeconds;
    }

    public final String component2() {
        return this.displayTitle;
    }

    public final String component3() {
        return this.totalCcuCount;
    }

    public final String component4() {
        return this.updateTime;
    }

    public final Extra copy(long v, String s, String s1, String s2) {
        return new Extra(v, s, s1, s2);
    }

    public static Extra copy$default(Extra extra0, long v, String s, String s1, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = extra0.nextIntervalSeconds;
        }
        if((v1 & 2) != 0) {
            s = extra0.displayTitle;
        }
        if((v1 & 4) != 0) {
            s1 = extra0.totalCcuCount;
        }
        if((v1 & 8) != 0) {
            s2 = extra0.updateTime;
        }
        return extra0.copy(v, s, s1, s2);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof Extra && this.nextIntervalSeconds == ((Extra)object0).nextIntervalSeconds && A.areEqual(this.displayTitle, ((Extra)object0).displayTitle) && A.areEqual(this.totalCcuCount, ((Extra)object0).totalCcuCount) && A.areEqual(this.updateTime, ((Extra)object0).updateTime);
    }

    public final String getDisplayTitle() {
        return this.displayTitle;
    }

    public final long getNextIntervalSeconds() {
        return this.nextIntervalSeconds;
    }

    public final String getTotalCcuCount() {
        return this.totalCcuCount;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.nextIntervalSeconds);
        int v1 = 0;
        int v2 = this.displayTitle == null ? 0 : this.displayTitle.hashCode();
        int v3 = this.totalCcuCount == null ? 0 : this.totalCcuCount.hashCode();
        String s = this.updateTime;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Extra(nextIntervalSeconds=");
        stringBuilder0.append(this.nextIntervalSeconds);
        stringBuilder0.append(", displayTitle=");
        stringBuilder0.append(this.displayTitle);
        stringBuilder0.append(", totalCcuCount=");
        stringBuilder0.append(this.totalCcuCount);
        stringBuilder0.append(", updateTime=");
        return j0.r(stringBuilder0, this.updateTime, ")");
    }
}


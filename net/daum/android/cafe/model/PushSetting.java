package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.setting.r;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,Bc\b\u0002\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0003\u0012\b\b\u0002\u0010\b\u001A\u00020\u0003\u0012\b\b\u0002\u0010\t\u001A\u00020\u0003\u0012\b\b\u0002\u0010\n\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001A\u001A\u00020\u001BJ\t\u0010\u001C\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003Jc\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010&\u001A\u00020\'2\b\u0010(\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010)\u001A\u00020*H\u00D6\u0001J\t\u0010+\u001A\u00020\u0003H\u00D6\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000FR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u000FR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u000FR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u000FR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u000F\u00A8\u0006-"}, d2 = {"Lnet/daum/android/cafe/model/PushSetting;", "", "all", "", "bbsalim", "useralim", "bbsfeed", "userfeed", "keywordfeed", "interestfeed", "hotplace", "otablenewpost", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAll", "()Ljava/lang/String;", "setAll", "(Ljava/lang/String;)V", "getBbsalim", "getUseralim", "getBbsfeed", "getUserfeed", "getKeywordfeed", "getInterestfeed", "getHotplace", "getOtablenewpost", "turnOff", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PushSetting {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/model/PushSetting$Companion;", "", "<init>", "()V", "getInstanceBySettingManager", "Lnet/daum/android/cafe/model/PushSetting;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final PushSetting getInstanceBySettingManager() {
            return new PushSetting(null, null, null, null, null, null, null, null, null, 0x1FF, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private String all;
    private final String bbsalim;
    private final String bbsfeed;
    private final String hotplace;
    private final String interestfeed;
    private final String keywordfeed;
    private final String otablenewpost;
    private final String useralim;
    private final String userfeed;

    static {
        PushSetting.Companion = new Companion(null);
        PushSetting.$stable = 8;
    }

    private PushSetting(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8) {
        super();
        this.all = s;
        this.bbsalim = s1;
        this.useralim = s2;
        this.bbsfeed = s3;
        this.userfeed = s4;
        this.keywordfeed = s5;
        this.interestfeed = s6;
        this.hotplace = s7;
        this.otablenewpost = s8;
    }

    public PushSetting(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v, s s9) {
        this(((v & 1) == 0 ? s : r.getSettingYN(SettingManager.isPushSetting())), ((v & 2) == 0 ? s1 : r.getSettingYN(SettingManager.isPushBbsAlim())), ((v & 4) == 0 ? s2 : r.getSettingYN(SettingManager.isPushUserAlim())), ((v & 8) == 0 ? s3 : r.getSettingYN(SettingManager.isPushBbsFeed())), ((v & 16) == 0 ? s4 : r.getSettingYN(SettingManager.isPushUserFeed())), ((v & 0x20) == 0 ? s5 : r.getSettingYN(SettingManager.isPushKeywordFeed())), ((v & 0x40) == 0 ? s6 : r.getSettingYN(SettingManager.isPushInterestFeed())), ((v & 0x80) == 0 ? s7 : r.getSettingYN(SettingManager.isPushHotply())), ((v & 0x100) == 0 ? s8 : r.getSettingYN(SettingManager.isPushOtableNewPost())));
    }

    public final String component1() {
        return this.all;
    }

    public final String component2() {
        return this.bbsalim;
    }

    public final String component3() {
        return this.useralim;
    }

    public final String component4() {
        return this.bbsfeed;
    }

    public final String component5() {
        return this.userfeed;
    }

    public final String component6() {
        return this.keywordfeed;
    }

    public final String component7() {
        return this.interestfeed;
    }

    public final String component8() {
        return this.hotplace;
    }

    public final String component9() {
        return this.otablenewpost;
    }

    public final PushSetting copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8) {
        A.checkNotNullParameter(s, "all");
        A.checkNotNullParameter(s1, "bbsalim");
        A.checkNotNullParameter(s2, "useralim");
        A.checkNotNullParameter(s3, "bbsfeed");
        A.checkNotNullParameter(s4, "userfeed");
        A.checkNotNullParameter(s5, "keywordfeed");
        A.checkNotNullParameter(s6, "interestfeed");
        A.checkNotNullParameter(s7, "hotplace");
        A.checkNotNullParameter(s8, "otablenewpost");
        return new PushSetting(s, s1, s2, s3, s4, s5, s6, s7, s8);
    }

    public static PushSetting copy$default(PushSetting pushSetting0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v, Object object0) {
        String s9 = (v & 1) == 0 ? s : pushSetting0.all;
        String s10 = (v & 2) == 0 ? s1 : pushSetting0.bbsalim;
        String s11 = (v & 4) == 0 ? s2 : pushSetting0.useralim;
        String s12 = (v & 8) == 0 ? s3 : pushSetting0.bbsfeed;
        String s13 = (v & 16) == 0 ? s4 : pushSetting0.userfeed;
        String s14 = (v & 0x20) == 0 ? s5 : pushSetting0.keywordfeed;
        String s15 = (v & 0x40) == 0 ? s6 : pushSetting0.interestfeed;
        String s16 = (v & 0x80) == 0 ? s7 : pushSetting0.hotplace;
        return (v & 0x100) == 0 ? pushSetting0.copy(s9, s10, s11, s12, s13, s14, s15, s16, s8) : pushSetting0.copy(s9, s10, s11, s12, s13, s14, s15, s16, pushSetting0.otablenewpost);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PushSetting)) {
            return false;
        }
        if(!A.areEqual(this.all, ((PushSetting)object0).all)) {
            return false;
        }
        if(!A.areEqual(this.bbsalim, ((PushSetting)object0).bbsalim)) {
            return false;
        }
        if(!A.areEqual(this.useralim, ((PushSetting)object0).useralim)) {
            return false;
        }
        if(!A.areEqual(this.bbsfeed, ((PushSetting)object0).bbsfeed)) {
            return false;
        }
        if(!A.areEqual(this.userfeed, ((PushSetting)object0).userfeed)) {
            return false;
        }
        if(!A.areEqual(this.keywordfeed, ((PushSetting)object0).keywordfeed)) {
            return false;
        }
        if(!A.areEqual(this.interestfeed, ((PushSetting)object0).interestfeed)) {
            return false;
        }
        return A.areEqual(this.hotplace, ((PushSetting)object0).hotplace) ? A.areEqual(this.otablenewpost, ((PushSetting)object0).otablenewpost) : false;
    }

    public final String getAll() {
        return this.all;
    }

    public final String getBbsalim() {
        return this.bbsalim;
    }

    public final String getBbsfeed() {
        return this.bbsfeed;
    }

    public final String getHotplace() {
        return this.hotplace;
    }

    public final String getInterestfeed() {
        return this.interestfeed;
    }

    public final String getKeywordfeed() {
        return this.keywordfeed;
    }

    public final String getOtablenewpost() {
        return this.otablenewpost;
    }

    public final String getUseralim() {
        return this.useralim;
    }

    public final String getUserfeed() {
        return this.userfeed;
    }

    @Override
    public int hashCode() {
        return this.otablenewpost.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.all.hashCode() * 0x1F, 0x1F, this.bbsalim), 0x1F, this.useralim), 0x1F, this.bbsfeed), 0x1F, this.userfeed), 0x1F, this.keywordfeed), 0x1F, this.interestfeed), 0x1F, this.hotplace);
    }

    public final void setAll(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.all = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("PushSetting(all=", this.all, ", bbsalim=", this.bbsalim, ", useralim=");
        z.z(stringBuilder0, this.useralim, ", bbsfeed=", this.bbsfeed, ", userfeed=");
        z.z(stringBuilder0, this.userfeed, ", keywordfeed=", this.keywordfeed, ", interestfeed=");
        z.z(stringBuilder0, this.interestfeed, ", hotplace=", this.hotplace, ", otablenewpost=");
        return j0.r(stringBuilder0, this.otablenewpost, ")");
    }

    public final void turnOff() {
        this.all = "N";
    }
}


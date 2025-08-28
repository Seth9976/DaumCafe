package net.daum.android.cafe.model.profile;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.Rolecode;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u001C\u001A\u00020\u00192\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E\u00A2\u0006\u0002\u0010\u001FJ\u0010\u0010\"\u001A\n #*\u0004\u0018\u00010\u00030\u0003H\u0002J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\'\u001A\u00020\tH\u00C6\u0003J\t\u0010(\u001A\u00020\u000BH\u00C6\u0003J;\u0010)\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000BH\u00C6\u0001J\u0013\u0010*\u001A\u00020\u00192\b\u0010+\u001A\u0004\u0018\u00010,H\u00D6\u0003J\t\u0010-\u001A\u00020.H\u00D6\u0001J\t\u0010/\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001A\u00020\u00198F\u00A2\u0006\u0006\u001A\u0004\b\u0018\u0010\u001AR\u0011\u0010\u001B\u001A\u00020\u00198F\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010 \u001A\u00020\u00198F\u00A2\u0006\u0006\u001A\u0004\b \u0010\u001AR\u0011\u0010!\u001A\u00020\u00198F\u00A2\u0006\u0006\u001A\u0004\b!\u0010\u001A\u00A8\u00060"}, d2 = {"Lnet/daum/android/cafe/model/profile/ProfileModel;", "Lnet/daum/android/cafe/model/RequestResult;", "grpid", "", "profile", "Lnet/daum/android/cafe/model/profile/Profile;", "articles", "Lnet/daum/android/cafe/model/profile/ArticleResult;", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "member", "Lnet/daum/android/cafe/model/Member;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/profile/Profile;Lnet/daum/android/cafe/model/profile/ArticleResult;Lnet/daum/android/cafe/model/CafeInfo;Lnet/daum/android/cafe/model/Member;)V", "getGrpid", "()Ljava/lang/String;", "getProfile", "()Lnet/daum/android/cafe/model/profile/Profile;", "getArticles", "()Lnet/daum/android/cafe/model/profile/ArticleResult;", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "getMember", "()Lnet/daum/android/cafe/model/Member;", "isMyProfile", "", "()Z", "isFriendAndBlockTabVisible", "isAccessResetProfile", "datetime", "", "(Ljava/lang/Long;)Z", "isGuest", "isAdmin", "getGuestRoleCode", "kotlin.jvm.PlatformType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileModel extends RequestResult {
    public static final int $stable = 8;
    private final ArticleResult articles;
    private final CafeInfo cafeInfo;
    private final String grpid;
    private final Member member;
    private final Profile profile;

    public ProfileModel(String s, Profile profile0, ArticleResult articleResult0, CafeInfo cafeInfo0, Member member0) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(profile0, "profile");
        A.checkNotNullParameter(articleResult0, "articles");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(member0, "member");
        super();
        this.grpid = s;
        this.profile = profile0;
        this.articles = articleResult0;
        this.cafeInfo = cafeInfo0;
        this.member = member0;
    }

    public final String component1() {
        return this.grpid;
    }

    public final Profile component2() {
        return this.profile;
    }

    public final ArticleResult component3() {
        return this.articles;
    }

    public final CafeInfo component4() {
        return this.cafeInfo;
    }

    public final Member component5() {
        return this.member;
    }

    public final ProfileModel copy(String s, Profile profile0, ArticleResult articleResult0, CafeInfo cafeInfo0, Member member0) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(profile0, "profile");
        A.checkNotNullParameter(articleResult0, "articles");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(member0, "member");
        return new ProfileModel(s, profile0, articleResult0, cafeInfo0, member0);
    }

    public static ProfileModel copy$default(ProfileModel profileModel0, String s, Profile profile0, ArticleResult articleResult0, CafeInfo cafeInfo0, Member member0, int v, Object object0) {
        if((v & 1) != 0) {
            s = profileModel0.grpid;
        }
        if((v & 2) != 0) {
            profile0 = profileModel0.profile;
        }
        if((v & 4) != 0) {
            articleResult0 = profileModel0.articles;
        }
        if((v & 8) != 0) {
            cafeInfo0 = profileModel0.cafeInfo;
        }
        if((v & 16) != 0) {
            member0 = profileModel0.member;
        }
        return profileModel0.copy(s, profile0, articleResult0, cafeInfo0, member0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ProfileModel)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((ProfileModel)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.profile, ((ProfileModel)object0).profile)) {
            return false;
        }
        if(!A.areEqual(this.articles, ((ProfileModel)object0).articles)) {
            return false;
        }
        return A.areEqual(this.cafeInfo, ((ProfileModel)object0).cafeInfo) ? A.areEqual(this.member, ((ProfileModel)object0).member) : false;
    }

    public final ArticleResult getArticles() {
        return this.articles;
    }

    public final CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    private final String getGuestRoleCode() {
        return ((Rolecode)this.cafeInfo.getCafeRoleInfo().getRolecode().get(0)).getCode();
    }

    public final Member getMember() {
        return this.member;
    }

    public final Profile getProfile() {
        return this.profile;
    }

    @Override
    public int hashCode() {
        return this.member.hashCode() + (this.cafeInfo.hashCode() + (this.articles.hashCode() + (this.profile.hashCode() + this.grpid.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    // 去混淆评级： 低(20)
    public final boolean isAccessResetProfile(Long long0) {
        return !this.isMyProfile() && this.profile.isResetProfile(long0);
    }

    public final boolean isAdmin() {
        return this.member.isAdmin();
    }

    // 去混淆评级： 低(20)
    public final boolean isFriendAndBlockTabVisible() {
        return this.isMyProfile() && (this.profile.getFriendCount() > 0 || this.profile.getBlockCnt() > 0);
    }

    public final boolean isGuest() {
        return A.areEqual(this.getGuestRoleCode(), this.member.getRolecode());
    }

    public final boolean isMyProfile() {
        return A.areEqual(this.member.getUserid(), this.profile.getMember().getUserid());
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "ProfileModel(grpid=" + this.grpid + ", profile=" + this.profile + ", articles=" + this.articles + ", cafeInfo=" + this.cafeInfo + ", member=" + this.member + ")";
    }
}


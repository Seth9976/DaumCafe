package net.daum.android.cafe.model.profile;

import B.e;
import androidx.compose.animation.j0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001A\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"\u00A2\u0006\u0002\u0010#J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003JY\u0010,\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\u0005H\u00C6\u0001J\u0013\u0010-\u001A\u00020 2\b\u0010.\u001A\u0004\u0018\u00010/H\u00D6\u0003J\t\u00100\u001A\u00020\u0005H\u00D6\u0001J\t\u00101\u001A\u000202H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u001A\u0010\u0007\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001A\u0010\b\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0011R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011R\u001A\u0010\u000B\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0011\"\u0004\b\u001C\u0010\u0013R\u0011\u0010\u001D\u001A\u00020\u00058F\u00A2\u0006\u0006\u001A\u0004\b\u001E\u0010\u0011\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/model/profile/Profile;", "Ljava/io/Serializable;", "member", "Lnet/daum/android/cafe/model/profile/Member;", "articleCnt", "", "commentCnt", "followingCnt", "followerCnt", "totalArticleCnt", "totalCommentCnt", "blockCnt", "<init>", "(Lnet/daum/android/cafe/model/profile/Member;IIIIIII)V", "getMember", "()Lnet/daum/android/cafe/model/profile/Member;", "getArticleCnt", "()I", "setArticleCnt", "(I)V", "getCommentCnt", "getFollowingCnt", "setFollowingCnt", "getFollowerCnt", "setFollowerCnt", "getTotalArticleCnt", "getTotalCommentCnt", "getBlockCnt", "setBlockCnt", "friendCount", "getFriendCount", "isResetProfile", "", "datetime", "", "(Ljava/lang/Long;)Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Profile implements Serializable {
    public static final int $stable = 8;
    private int articleCnt;
    private int blockCnt;
    private final int commentCnt;
    private int followerCnt;
    private int followingCnt;
    private final Member member;
    private final int totalArticleCnt;
    private final int totalCommentCnt;

    public Profile(Member member0, int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        A.checkNotNullParameter(member0, "member");
        super();
        this.member = member0;
        this.articleCnt = v;
        this.commentCnt = v1;
        this.followingCnt = v2;
        this.followerCnt = v3;
        this.totalArticleCnt = v4;
        this.totalCommentCnt = v5;
        this.blockCnt = v6;
    }

    public final Member component1() {
        return this.member;
    }

    public final int component2() {
        return this.articleCnt;
    }

    public final int component3() {
        return this.commentCnt;
    }

    public final int component4() {
        return this.followingCnt;
    }

    public final int component5() {
        return this.followerCnt;
    }

    public final int component6() {
        return this.totalArticleCnt;
    }

    public final int component7() {
        return this.totalCommentCnt;
    }

    public final int component8() {
        return this.blockCnt;
    }

    public final Profile copy(Member member0, int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        A.checkNotNullParameter(member0, "member");
        return new Profile(member0, v, v1, v2, v3, v4, v5, v6);
    }

    public static Profile copy$default(Profile profile0, Member member0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, Object object0) {
        Member member1 = (v7 & 1) == 0 ? member0 : profile0.member;
        int v8 = (v7 & 2) == 0 ? v : profile0.articleCnt;
        int v9 = (v7 & 4) == 0 ? v1 : profile0.commentCnt;
        int v10 = (v7 & 8) == 0 ? v2 : profile0.followingCnt;
        int v11 = (v7 & 16) == 0 ? v3 : profile0.followerCnt;
        int v12 = (v7 & 0x20) == 0 ? v4 : profile0.totalArticleCnt;
        int v13 = (v7 & 0x40) == 0 ? v5 : profile0.totalCommentCnt;
        return (v7 & 0x80) == 0 ? profile0.copy(member1, v8, v9, v10, v11, v12, v13, v6) : profile0.copy(member1, v8, v9, v10, v11, v12, v13, profile0.blockCnt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Profile)) {
            return false;
        }
        if(!A.areEqual(this.member, ((Profile)object0).member)) {
            return false;
        }
        if(this.articleCnt != ((Profile)object0).articleCnt) {
            return false;
        }
        if(this.commentCnt != ((Profile)object0).commentCnt) {
            return false;
        }
        if(this.followingCnt != ((Profile)object0).followingCnt) {
            return false;
        }
        if(this.followerCnt != ((Profile)object0).followerCnt) {
            return false;
        }
        if(this.totalArticleCnt != ((Profile)object0).totalArticleCnt) {
            return false;
        }
        return this.totalCommentCnt == ((Profile)object0).totalCommentCnt ? this.blockCnt == ((Profile)object0).blockCnt : false;
    }

    public final int getArticleCnt() {
        return this.articleCnt;
    }

    public final int getBlockCnt() {
        return this.blockCnt;
    }

    public final int getCommentCnt() {
        return this.commentCnt;
    }

    public final int getFollowerCnt() {
        return this.followerCnt;
    }

    public final int getFollowingCnt() {
        return this.followingCnt;
    }

    public final int getFriendCount() {
        return this.followingCnt + this.followerCnt;
    }

    public final Member getMember() {
        return this.member;
    }

    public final int getTotalArticleCnt() {
        return this.totalArticleCnt;
    }

    public final int getTotalCommentCnt() {
        return this.totalCommentCnt;
    }

    @Override
    public int hashCode() {
        return this.blockCnt + j0.c(this.totalCommentCnt, j0.c(this.totalArticleCnt, j0.c(this.followerCnt, j0.c(this.followingCnt, j0.c(this.commentCnt, j0.c(this.articleCnt, this.member.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F), 0x1F);
    }

    public final boolean isResetProfile(Long long0) {
        Long long1 = this.member.getProfileResetDttmToLong();
        return long1 != null && long0 != null && ((long)long0) < ((long)long1);
    }

    public final void setArticleCnt(int v) {
        this.articleCnt = v;
    }

    public final void setBlockCnt(int v) {
        this.blockCnt = v;
    }

    public final void setFollowerCnt(int v) {
        this.followerCnt = v;
    }

    public final void setFollowingCnt(int v) {
        this.followingCnt = v;
    }

    @Override
    public String toString() {
        int v = this.articleCnt;
        int v1 = this.followingCnt;
        int v2 = this.followerCnt;
        int v3 = this.blockCnt;
        StringBuilder stringBuilder0 = new StringBuilder("Profile(member=");
        stringBuilder0.append(this.member);
        stringBuilder0.append(", articleCnt=");
        stringBuilder0.append(v);
        stringBuilder0.append(", commentCnt=");
        e.D(stringBuilder0, this.commentCnt, ", followingCnt=", v1, ", followerCnt=");
        e.D(stringBuilder0, v2, ", totalArticleCnt=", this.totalArticleCnt, ", totalCommentCnt=");
        stringBuilder0.append(this.totalCommentCnt);
        stringBuilder0.append(", blockCnt=");
        stringBuilder0.append(v3);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}


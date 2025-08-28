package Hb;

import kotlin.Metadata;
import re.f;
import re.o;
import re.s;
import re.t;
import v7.N;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\b\u001A\u00020\u0006H\'J\"\u0010\t\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\u0006H\'J\"\u0010\f\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\r\u001A\u00020\u0006H\'J\"\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000F\u001A\u00020\u0006H\'J\u0018\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\"\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\u0006H\'JT\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0014\u001A\u00020\u00062\b\b\u0001\u0010\u0015\u001A\u00020\u00062\b\b\u0001\u0010\u0016\u001A\u00020\u00062\b\b\u0001\u0010\u0017\u001A\u00020\u00062\b\b\u0001\u0010\u0018\u001A\u00020\u00062\b\b\u0001\u0010\u0019\u001A\u00020\u0006H\'J6\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u001B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u001C\u001A\u00020\u001D2\b\b\u0003\u0010\u001E\u001A\u00020\u00062\b\b\u0003\u0010\u001F\u001A\u00020\u0006H\'JJ\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\u00062\b\b\u0001\u0010\u001C\u001A\u00020\u001D2\b\b\u0003\u0010\u001E\u001A\u00020\u00062\b\b\u0003\u0010\u001F\u001A\u00020\u0006H\'J\"\u0010!\u001A\b\u0012\u0004\u0012\u00020\u001B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u001C\u001A\u00020\u001DH\'J6\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001B0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\u00062\b\b\u0001\u0010\u001C\u001A\u00020\u001DH\'J,\u0010#\u001A\b\u0012\u0004\u0012\u00020$0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010%\u001A\u00020\u0006H\'J,\u0010&\u001A\b\u0012\u0004\u0012\u00020$0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u00062\b\b\u0001\u0010%\u001A\u00020\u0006H\'J\"\u0010\'\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u0007\u001A\u00020\u0006H\'\u00A8\u0006(\u00C0\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/ProfileApi;", "", "getMember", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/profile/ProfileModel;", "grpCode", "", "userId", "withArticles", "modifyNickname", "Lnet/daum/android/cafe/model/RequestResult;", "nickname", "modifyProfileImage", "profileImage", "modifyPrivacy", "followyn", "deleteProfileImage", "Lnet/daum/android/cafe/model/profile/DeleteProfile;", "resetProfile", "setMemberInfoOpenModify", "idopenlvl", "saopenlvl", "ldtopenlvl", "mailrcvyn", "msgrcvyn", "giftreceived", "getMyArticleList", "Lnet/daum/android/cafe/model/profile/ArticleResult;", "page", "", "item", "listSize", "getUserArticleList", "getMyCommentList", "getUserCommentList", "getFollowingList", "Lnet/daum/android/cafe/model/profile/FollowResult;", "regdttm", "getFollowerList", "deleteFollower", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface x {
    @o("v1/follow/followers/release/{grpcode}/{userid}")
    N deleteFollower(@s("grpcode") String arg1, @s("userid") String arg2);

    @o("v1/profile/profileimg/delete/{grpcode}")
    N deleteProfileImage(@s("grpcode") String arg1);

    @f("v1/follow/followers/{grpcode}/{userid}")
    N getFollowerList(@s("grpcode") String arg1, @s("userid") String arg2, @t("regdttm") String arg3);

    @f("v1/follow/followings/{grpcode}/{userid}")
    N getFollowingList(@s("grpcode") String arg1, @s("userid") String arg2, @t("regdttm") String arg3);

    @f("v1/profile/member/{grpcode}/{userid}")
    N getMember(@s("grpcode") String arg1, @s("userid") String arg2, @t("withArticles") String arg3);

    @f("v1/profile/articles/{grpcode}")
    N getMyArticleList(@s("grpcode") String arg1, @t("pagenum") int arg2, @t("item") String arg3, @t("listnum") String arg4);

    static N getMyArticleList$default(x x0, String s, int v, String s1, String s2, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMyArticleList");
        }
        if((v1 & 4) != 0) {
            s1 = "userid";
        }
        if((v1 & 8) != 0) {
            s2 = "20";
        }
        return x0.getMyArticleList(s, v, s1, s2);
    }

    @f("v1/profile/comments/{grpcode}")
    N getMyCommentList(@s("grpcode") String arg1, @t("pagenum") int arg2);

    @f("v1/profile/articles/{grpcode}")
    N getUserArticleList(@s("grpcode") String arg1, @t("userid") String arg2, @t("nickname") String arg3, @t("pagenum") int arg4, @t("item") String arg5, @t("listnum") String arg6);

    static N getUserArticleList$default(x x0, String s, String s1, String s2, int v, String s3, String s4, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserArticleList");
        }
        if((v1 & 16) != 0) {
            s3 = "writer";
        }
        if((v1 & 0x20) != 0) {
            s4 = "20";
        }
        return x0.getUserArticleList(s, s1, s2, v, s3, s4);
    }

    @f("v1/search/comments/{grpcode}")
    N getUserCommentList(@s("grpcode") String arg1, @t("userid") String arg2, @t("nickname") String arg3, @t("pagenum") int arg4);

    @o("v1/profile/nickname/modify/{grpcode}")
    N modifyNickname(@s("grpcode") String arg1, @t("nickname") String arg2);

    @o("v1/profile/privacy/modify/{grpcode}")
    N modifyPrivacy(@s("grpcode") String arg1, @t("followyn") String arg2);

    @o("v1/profile/profileimg/modify/{grpcode}")
    N modifyProfileImage(@s("grpcode") String arg1, @t("profileimg") String arg2);

    @o("v1/profile/reset/{grpcode}")
    N resetProfile(@s("grpcode") String arg1, @t("nickname") String arg2);

    @o("v1/profile/memberInfoOpen/modify/{grpcode}")
    N setMemberInfoOpenModify(@s("grpcode") String arg1, @t("idopenlvl") String arg2, @t("saopenlvl") String arg3, @t("ldtopenlvl") String arg4, @t("mailrcvyn") String arg5, @t("msgrcvyn") String arg6, @t("giftreceived") String arg7);
}


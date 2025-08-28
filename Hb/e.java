package Hb;

import net.daum.android.cafe.model.article.BookmarkObject;
import net.daum.android.cafe.model.etc.DisplayInfo;
import okhttp3.B0;
import re.a;
import re.b;
import re.c;
import re.f;
import re.o;
import re.p;
import re.s;
import re.t;
import retrofit2.h;
import v7.N;
import v7.j;

public interface e {
    @o("v1/bookmarks")
    j addBookmarkArticle(@a BookmarkObject arg1);

    @o("v1/favorite/cafe/insert/{grpCode}")
    N addFavoriteCafe(@s("grpCode") String arg1);

    @re.e
    @o("v1/hotarticlenoti/register")
    j addHotplyList(@c("grpid") String arg1, @c("fldid") String arg2, @c("count") int arg3);

    @o("v1/cafeinfo/modify/{grpCode}")
    N changeCafeImage(@s("grpCode") String arg1, @t("iconImage") String arg2, @t("homeImage") String arg3);

    @b("v1/apphome/{platform}")
    j deleteAppHome(@s("platform") String arg1);

    @o("v1/bookmarks/deleteByPermLinks")
    j deleteBookmarkArticle(@a BookmarkObject arg1);

    @b("v1/cafeexit/{grpCode}")
    N deleteCafe(@s("grpCode") String arg1);

    @b("v7/alim/tablealim/{id}")
    h deleteNoticeOcafeAction(@s("id") String arg1);

    @f("v1/apphome")
    j downloadAppHome(@t("platform") String arg1);

    @f("v1/articles/{grpCode}/_fav")
    N getBestArticles(@s("grpCode") String arg1, @t("page") int arg2, @t("listnum") String arg3);

    @f("v2/folders/{grpcode}")
    N getBoardsList(@s("grpcode") String arg1);

    @f("v2/group/chat/list")
    j getCafeChatInfoList();

    @f("v2/group/chat/list")
    j getCafeChatInfoListWithPivotMsgId(@t("pivotMsgid") long arg1);

    @f("v1/cafeinfo/{grpCode}?platform=android")
    N getCafeInfo(@s("grpCode") String arg1, @t("installedVersion") String arg2);

    @f("v2/mycafes")
    N getCafeLists();

    @f("v1/cafeProfileinfo/{grpCode}")
    N getCafeProfileInfo(@s("grpCode") String arg1);

    @f("v2/chat/list")
    j getChatInfoList();

    @f("v2/chat/list")
    j getChatInfoListWithPivotMsgId(@t("pivotMsgid") long arg1);

    @f("v1/apphome/defaultImages")
    N getDefaultBgInfo(@t("platform") String arg1);

    @f("v1/init/aos?platform=android")
    N getEventInfo(@t("sdkVersion") int arg1, @t("installedVersion") int arg2);

    @f("v1/favorite/folders")
    N getFavoriteBoards();

    @f("v1/favorite/cafes")
    N getFavoriteCafes();

    @f("v1/gift/scheme/{grpid}/{receiver_userid}")
    N getGiftScheme(@s("grpid") String arg1, @s("receiver_userid") String arg2);

    @f("v1/cafeinfo/grpcode/{grpid}")
    N getGrpCodeFromGrpId(@s("grpid") String arg1);

    @f("v1/hotarticlenoti/list")
    N getHotplyListSingle();

    @f("v1/notices/{grpCode}")
    N getNotice(@s("grpCode") String arg1);

    @f("v7/alim/tablealim")
    j getOcafeActionLists();

    @f("v1/articles/{grpCode}/_image")
    N getPhotoArticles(@s("grpCode") String arg1, @t("page") int arg2);

    @f("v1/recentarticles/{grpCode}")
    N getRecentArticles(@s("grpCode") String arg1, @t("isApp") boolean arg2, @t("listnum") String arg3);

    @f("v1/recentarticles/{grpCode}")
    N getRecentArticles(@s("grpCode") String arg1, @t("isApp") boolean arg2, @t("listnum") String arg3, @t("moreFldid") String arg4, @t("moreDataid") int arg5, @t("moreRegDt") String arg6);

    @f("v1/alim/suggest/keyword")
    N getSuggestKeywords(@t("keyword") String arg1);

    @Deprecated
    @f("v1/favorite/folders")
    j getUserFavoriteBoardsList();

    @o("v1/homeicon/insert/{grpCode}")
    v7.a registShortcut(@s("grpCode") String arg1, @t("userid") String arg2);

    @b("v7/alim/tablealim/all")
    N removeAllNoticeOcafeAction();

    @o("v2/favorite/cafe/delete/{grpId}")
    N removeFavoriteCafe(@s("grpId") String arg1);

    @p("v1/favorite/folder/reorder")
    N reorderFavoriteBoards(@a B0 arg1);

    @o("v1/alim/reset/{content}")
    N resetAllNotice(@s("content") String arg1);

    @o("v1/display-info/logging")
    v7.a sendDisplayInfoLog(@a DisplayInfo arg1);

    @p("v1/hotarticlenoti/{id}/{count}")
    j updateHotplyCount(@s("id") int arg1, @s("count") int arg2);

    @o("v1/member/updateLastVisit")
    N updateLastCafeVisit(@t("grpcode") String arg1);

    @o("v1/apphome")
    N uploadAppHome(@a B0 arg1);
}


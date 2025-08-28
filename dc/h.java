package Dc;

import java.time.OffsetDateTime;
import java.util.List;
import kotlin.coroutines.d;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.CommentPagingInfoRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OcafeProfileCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtableCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtableGrammarCheckRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtableModifyRequestModel;
import net.daum.android.cafe.v5.domain.model.request.OtablePopularPostsGetRequestModel;
import net.daum.android.cafe.v5.domain.model.request.PostCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.PostModifyRequestModel;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;
import net.daum.android.cafe.v5.domain.model.request.ShotsRequestModel;
import net.daum.android.cafe.v5.presentation.model.TableType;

public interface h {
    kotlinx.coroutines.flow.h addOtableFavorite(long arg1);

    kotlinx.coroutines.flow.h addOtableNewPostAlim(long arg1);

    kotlinx.coroutines.flow.h addOtablePostCommentRecommend(long arg1, String arg2, String arg3);

    kotlinx.coroutines.flow.h addRecentVisitTable(long arg1);

    kotlinx.coroutines.flow.h blockProfile(String arg1);

    kotlinx.coroutines.flow.h cancelJoinTable(long arg1);

    kotlinx.coroutines.flow.h cancelRecommendPost(long arg1, String arg2);

    kotlinx.coroutines.flow.h cancelUnRecommendPost(long arg1, String arg2);

    kotlinx.coroutines.flow.h checkCreateOtableLimit();

    kotlinx.coroutines.flow.h checkShotClean(String arg1);

    kotlinx.coroutines.flow.h checkToDuplicateProfileName(String arg1);

    Object clearDataStore(d arg1);

    kotlinx.coroutines.flow.h closeCommentInput(long arg1, String arg2);

    kotlinx.coroutines.flow.h closeOtable(long arg1);

    kotlinx.coroutines.flow.h createCertifiedProfile(OcafeProfileCreateRequestModel arg1);

    kotlinx.coroutines.flow.h createComment(long arg1, String arg2, CommentCreateRequestModel arg3);

    kotlinx.coroutines.flow.h createOtable(OtableCreateRequestModel arg1);

    kotlinx.coroutines.flow.h createPost(long arg1, PostCreateRequestModel arg2);

    kotlinx.coroutines.flow.h deleteComment(long arg1, String arg2, String arg3);

    kotlinx.coroutines.flow.h deleteOcafeCertifiedProfile(String arg1);

    kotlinx.coroutines.flow.h deleteOcafePublicProfile();

    kotlinx.coroutines.flow.h deleteOtableFavorite(long arg1);

    kotlinx.coroutines.flow.h deleteOtableNewPostAlim(long arg1);

    kotlinx.coroutines.flow.h deleteOtablePostCommentRecommend(long arg1, String arg2, String arg3);

    kotlinx.coroutines.flow.h deletePost(long arg1, String arg2);

    kotlinx.coroutines.flow.h getCategoryOtablesFirstPage(int arg1);

    kotlinx.coroutines.flow.h getCategoryOtablesMorePage(int arg1, List arg2);

    kotlinx.coroutines.flow.h getExploreCategories();

    kotlinx.coroutines.flow.h getFavoriteTables();

    kotlinx.coroutines.flow.h getGrammarErrors(OtableGrammarCheckRequestModel arg1);

    kotlinx.coroutines.flow.h getMainHomeList(String arg1, String arg2, int arg3);

    static kotlinx.coroutines.flow.h getMainHomeList$default(h h0, String s, String s1, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMainHomeList");
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return ((OcafeRepositoryImpl)h0).getMainHomeList(s, s1, v);
    }

    kotlinx.coroutines.flow.h getMainHomeTopImage();

    kotlinx.coroutines.flow.h getNewRecommendCount(long arg1);

    kotlinx.coroutines.flow.h getNotice(long arg1);

    kotlinx.coroutines.flow.h getOcafeCertifiedProfile(String arg1);

    kotlinx.coroutines.flow.h getOcafeLatestPosts(PostPagingInfoRequestModel arg1);

    kotlinx.coroutines.flow.h getOcafeProfileBlockedIds();

    kotlinx.coroutines.flow.h getOcafeProfileBlockedUsers();

    kotlinx.coroutines.flow.h getOcafeProfileCommentCount(String arg1, Long arg2);

    kotlinx.coroutines.flow.h getOcafeProfileComments(String arg1, Long arg2, CommentPagingInfoRequestModel arg3);

    kotlinx.coroutines.flow.h getOcafeProfileInfo(String arg1);

    kotlinx.coroutines.flow.h getOcafeProfileJoinedTables(String arg1);

    kotlinx.coroutines.flow.h getOcafeProfileList();

    kotlinx.coroutines.flow.h getOcafeProfilePostCount(String arg1, Long arg2);

    kotlinx.coroutines.flow.h getOcafeProfilePosts(String arg1, Long arg2, PostPagingInfoRequestModel arg3);

    kotlinx.coroutines.flow.h getOcafeUserCertifiedInfo();

    kotlinx.coroutines.flow.h getOcafeUserCreatedTables();

    kotlinx.coroutines.flow.h getOtableDetails(long arg1);

    kotlinx.coroutines.flow.h getOtableHome(long arg1, boolean arg2);

    kotlinx.coroutines.flow.h getOtableLatestPosts(long arg1, PostPagingInfoRequestModel arg2);

    kotlinx.coroutines.flow.h getOtablePopularPosts(long arg1, OtablePopularPostsGetRequestModel arg2);

    kotlinx.coroutines.flow.h getOtablePostComments(long arg1, String arg2, String arg3, boolean arg4, int arg5);

    kotlinx.coroutines.flow.h getOtablePostMoreComments(long arg1, String arg2, String arg3, String arg4, String arg5, int arg6, String arg7);

    static kotlinx.coroutines.flow.h getOtablePostMoreComments$default(h h0, long v, String s, String s1, String s2, String s3, int v1, String s4, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOtablePostMoreComments");
        }
        return (v2 & 0x40) == 0 ? ((OcafeRepositoryImpl)h0).getOtablePostMoreComments(v, s, s1, s2, s3, v1, s4) : ((OcafeRepositoryImpl)h0).getOtablePostMoreComments(v, s, s1, s2, s3, v1, null);
    }

    kotlinx.coroutines.flow.h getOtablePostTargetClosestComments(long arg1, String arg2, String arg3, int arg4, String arg5);

    kotlinx.coroutines.flow.h getOtablePostTargetComments(long arg1, String arg2, String arg3, int arg4, String arg5);

    kotlinx.coroutines.flow.h getOtableRandomProfileImage();

    kotlinx.coroutines.flow.h getPost(long arg1, String arg2);

    kotlinx.coroutines.flow.h getPostForModify(long arg1, String arg2);

    Object getProfileGuidePutOffTime(d arg1);

    kotlinx.coroutines.flow.h getRankedOtablesFirstPage();

    kotlinx.coroutines.flow.h getRankedOtablesMorePage(List arg1);

    kotlinx.coroutines.flow.h getRecommendWriteTargetTables(String arg1, String arg2);

    kotlinx.coroutines.flow.h getShots(long arg1, String arg2);

    kotlinx.coroutines.flow.h getSideMenuFoldState(String arg1);

    kotlinx.coroutines.flow.h getSuspendProfileList(long arg1);

    kotlinx.coroutines.flow.h getTableNameHint(String arg1, Long arg2);

    kotlinx.coroutines.flow.h getUseTermAgree();

    kotlinx.coroutines.flow.h getUserProfileRandomImage();

    kotlinx.coroutines.flow.h getUserSideMenu(String arg1);

    kotlinx.coroutines.flow.h getWebViewComments(long arg1, String arg2);

    kotlinx.coroutines.flow.h getWebViewPost(long arg1, String arg2, String arg3, String arg4, boolean arg5);

    kotlinx.coroutines.flow.h isTableEntered(String arg1, long arg2);

    kotlinx.coroutines.flow.h joinTable(long arg1, String arg2);

    kotlinx.coroutines.flow.h loadOpenGraph(String arg1);

    kotlinx.coroutines.flow.h modifyComment(long arg1, String arg2, String arg3, CommentCreateRequestModel arg4);

    kotlinx.coroutines.flow.h modifyOtableType(long arg1, TableType arg2);

    kotlinx.coroutines.flow.h modifyPost(long arg1, String arg2, PostModifyRequestModel arg3);

    kotlinx.coroutines.flow.h modifyProfileInfo(String arg1, OcafeProfileCreateRequestModel arg2);

    kotlinx.coroutines.flow.h mofidyOtableDetails(long arg1, OtableModifyRequestModel arg2);

    kotlinx.coroutines.flow.h openCommentInput(long arg1, String arg2);

    kotlinx.coroutines.flow.h recommendPost(long arg1, String arg2);

    kotlinx.coroutines.flow.h registerNotice(long arg1, String arg2);

    kotlinx.coroutines.flow.h requestCreateUser(OcafeProfileCreateRequestModel arg1);

    Object setProfileGuidePutOffTime(OffsetDateTime arg1, d arg2);

    kotlinx.coroutines.flow.h setShotList(long arg1, String arg2, ShotsRequestModel arg3);

    Object setSideMenuFoldState(String arg1, boolean arg2, d arg3);

    kotlinx.coroutines.flow.h setTableCreationLimit(LimitTypeOfUserModel arg1);

    Object setTableEntered(String arg1, long arg2, boolean arg3, d arg4);

    kotlinx.coroutines.flow.h suspendProfile(long arg1, String arg2);

    kotlinx.coroutines.flow.h unRecommendPost(long arg1, String arg2);

    kotlinx.coroutines.flow.h unblockProfile(String arg1);

    kotlinx.coroutines.flow.h unregisterNotice(long arg1);

    kotlinx.coroutines.flow.h unsuspendProfile(long arg1, String arg2);
}


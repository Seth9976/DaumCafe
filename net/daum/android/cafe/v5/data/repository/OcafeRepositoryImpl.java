package net.daum.android.cafe.v5.data.repository;

import Cc.b;
import Dc.h;
import Tb.o;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlin.text.T;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.data.local.d;
import net.daum.android.cafe.v5.data.model.LimitTypeOfUserDTO;
import net.daum.android.cafe.v5.data.model.request.CheckShotCleanRequestDTO;
import net.daum.android.cafe.v5.data.model.request.CommentCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.GetExploreCategoryTablesRequest;
import net.daum.android.cafe.v5.data.model.request.GetExplorePopularTablesRequest;
import net.daum.android.cafe.v5.data.model.request.OcafeProfileCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableGrammarCheckRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableModifyRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableModifyTypeRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableNameHintRequestDTO;
import net.daum.android.cafe.v5.data.model.request.OtableNicknameExistCheckDTO;
import net.daum.android.cafe.v5.data.model.request.PostCreateRequestDTO;
import net.daum.android.cafe.v5.data.model.request.PostModifyRequestDTO;
import net.daum.android.cafe.v5.data.model.request.ShotsRequestDTO;
import net.daum.android.cafe.v5.data.model.request.WriteSelectTableRequestDTO;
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

public final class OcafeRepositoryImpl implements h, A {
    public static final int $stable = 8;
    public final b a;
    public final d b;
    public final o c;

    public OcafeRepositoryImpl(b b0, d d0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "api");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "dataStore");
        super();
        this.a = b0;
        this.b = d0;
        this.c = new o();
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h addOtableFavorite(long v) {
        return this.toModel(this.a.addFavoriteTable(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h addOtableNewPostAlim(long v) {
        return this.toModel(this.a.addOtableNewPostAlim(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h addOtablePostCommentRecommend(long v, String s, String s1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "commentId");
        return this.toModel(this.a.addOtablePostCommentRecommend(v, s, s1));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h addRecentVisitTable(long v) {
        return this.toModel(this.a.addRecentVisitTable(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h blockProfile(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.blockProfile(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h cancelJoinTable(long v) {
        return this.toModel(this.a.cancelJoinTable(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h cancelRecommendPost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.cancelRecommendPost(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h cancelUnRecommendPost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.cancelUnRecommendPost(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h checkCreateOtableLimit() {
        return this.toModel(this.a.checkCreateOtableLimit());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h checkShotClean(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "shotName");
        CheckShotCleanRequestDTO checkShotCleanRequestDTO0 = new CheckShotCleanRequestDTO(s);
        return this.a.checkShotClean(checkShotCleanRequestDTO0);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h checkToDuplicateProfileName(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "keyword");
        OtableNicknameExistCheckDTO otableNicknameExistCheckDTO0 = new OtableNicknameExistCheckDTO(s);
        return this.a.checkToDuplicateProfileName(otableNicknameExistCheckDTO0);
    }

    @Override  // Dc.h
    public Object clearDataStore(kotlin.coroutines.d d0) {
        Object object0 = this.b.clear(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h closeCommentInput(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.closeCommentInput(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h closeOtable(long v) {
        return this.toModel(this.a.closeOtable(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h createCertifiedProfile(OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeProfileCreateRequestModel0, "requestModel");
        OcafeProfileCreateRequestDTO ocafeProfileCreateRequestDTO0 = OcafeProfileCreateRequestDTO.Companion.from(ocafeProfileCreateRequestModel0);
        return this.toModel(this.a.createCertifiedProfile(ocafeProfileCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h createComment(long v, String s, CommentCreateRequestModel commentCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(commentCreateRequestModel0, "requestModel");
        CommentCreateRequestDTO commentCreateRequestDTO0 = CommentCreateRequestDTO.Companion.from(commentCreateRequestModel0);
        return this.toModel(this.a.createComment(v, s, commentCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h createOtable(OtableCreateRequestModel otableCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableCreateRequestModel0, "requestModel");
        OtableCreateRequestDTO otableCreateRequestDTO0 = OtableCreateRequestDTO.Companion.from(otableCreateRequestModel0);
        return this.toModel(this.a.createOtable(otableCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h createPost(long v, PostCreateRequestModel postCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(postCreateRequestModel0, "requestModel");
        PostCreateRequestDTO postCreateRequestDTO0 = PostCreateRequestDTO.Companion.from(postCreateRequestModel0);
        return this.toModel(this.a.createPost(v, postCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteComment(long v, String s, String s1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "commentId");
        return this.toModel(this.a.deleteComment(v, s, s1));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteOcafeCertifiedProfile(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.deleteOcafeCertifiedProfile(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteOcafePublicProfile() {
        return this.toModel(this.a.deleteOcafePublicProfile());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteOtableFavorite(long v) {
        return this.toModel(this.a.deleteFavoriteTable(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteOtableNewPostAlim(long v) {
        return this.toModel(this.a.deleteOtableNewPostAlim(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deleteOtablePostCommentRecommend(long v, String s, String s1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "commentId");
        return this.toModel(this.a.deleteOtablePostCommentRecommend(v, s, s1));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h deletePost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.deletePost(v, s));
    }

    public final b getApi() {
        return this.a;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getCategoryOtablesFirstPage(int v) {
        GetExploreCategoryTablesRequest getExploreCategoryTablesRequest0 = new GetExploreCategoryTablesRequest(v, null, 2, null);
        return this.toModel(this.a.getExploreCategoryTables(getExploreCategoryTablesRequest0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getCategoryOtablesMorePage(int v, List list0) {
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "tableIds");
        GetExploreCategoryTablesRequest getExploreCategoryTablesRequest0 = new GetExploreCategoryTablesRequest(v, list0);
        return this.toModel(this.a.getExploreCategoryTables(getExploreCategoryTablesRequest0));
    }

    public final d getDataStore() {
        return this.b;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getExploreCategories() {
        return this.toListModel(this.a.getExploreCategories());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getFavoriteTables() {
        return this.toListModel(this.a.getFavoriteTables());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getGrammarErrors(OtableGrammarCheckRequestModel otableGrammarCheckRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableGrammarCheckRequestModel0, "requestModel");
        OtableGrammarCheckRequestDTO otableGrammarCheckRequestDTO0 = OtableGrammarCheckRequestDTO.Companion.from(otableGrammarCheckRequestModel0);
        return this.toModel(this.a.getGrammarErrors(otableGrammarCheckRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getMainHomeList(String s, String s1, int v) {
        return this.toModel(this.a.getMainHomeList(s, s1, v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getMainHomeTopImage() {
        return this.toModel(this.a.getMainHomeTopImage());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getNewRecommendCount(long v) {
        return this.toModel(this.a.getNewRecommendCount(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getNotice(long v) {
        return this.toModel(this.a.getNotice(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeCertifiedProfile(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.getOcafeCertifiedProfile(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeLatestPosts(PostPagingInfoRequestModel postPagingInfoRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(postPagingInfoRequestModel0, "requestModel");
        return this.toModel(this.a.getOcafeLatestPosts(postPagingInfoRequestModel0.getLastPostId()));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileBlockedIds() {
        return this.toListModel(this.a.getMyBlockedProfileIds());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileBlockedUsers() {
        return this.toModel(this.a.getMyBlockedProfiles());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileCommentCount(String s, Long long0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.a.getProfileCommentsCount(s, long0);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileComments(String s, Long long0, CommentPagingInfoRequestModel commentPagingInfoRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        kotlin.jvm.internal.A.checkNotNullParameter(commentPagingInfoRequestModel0, "pagingInfo");
        return this.toModel(this.a.getProfileComments(s, long0, commentPagingInfoRequestModel0.getLastCommentId()));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileInfo(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.getOcafeProfileInfo(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileJoinedTables(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.getJoinedTables(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfileList() {
        return this.toListModel(this.a.getUserProfileList());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfilePostCount(String s, Long long0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.a.getProfilePostsCount(s, long0);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeProfilePosts(String s, Long long0, PostPagingInfoRequestModel postPagingInfoRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        kotlin.jvm.internal.A.checkNotNullParameter(postPagingInfoRequestModel0, "pagingInfo");
        return this.toModel(this.a.getProfilePosts(s, long0, postPagingInfoRequestModel0.getLastPostId()));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeUserCertifiedInfo() {
        return this.toModel(this.a.getUserCertifiedInfo());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOcafeUserCreatedTables() {
        return this.toModel(this.a.getUserCreatedTables());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtableDetails(long v) {
        return this.toModel(this.a.getOtableDetails(v));
    }

    // 去混淆评级： 低(20)
    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtableHome(long v, boolean z) {
        return z ? this.toModel(this.a.getOtableHomeWithSyncDigitalCard(v)) : this.toModel(this.a.getOtableHome(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtableLatestPosts(long v, PostPagingInfoRequestModel postPagingInfoRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(postPagingInfoRequestModel0, "requestModel");
        return this.toModel(this.a.getOtableLatestPosts(v, postPagingInfoRequestModel0.getLastPostId()));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtablePopularPosts(long v, OtablePopularPostsGetRequestModel otablePopularPostsGetRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otablePopularPostsGetRequestModel0, "requestModel");
        return this.toModel(this.a.getOtablePopularPosts(v, otablePopularPostsGetRequestModel0.getLastPostId()));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtablePostComments(long v, String s, String s1, boolean z, int v1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "sort");
        return this.toModel(this.a.getOtablePostComments(v, s, s1, z, v1));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtablePostMoreComments(long v, String s, String s1, String s2, String s3, int v1, String s4) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "sort");
        kotlin.jvm.internal.A.checkNotNullParameter(s2, "targetCommentId");
        kotlin.jvm.internal.A.checkNotNullParameter(s3, "direction");
        return this.toModel(this.a.getOtablePostMoreComments(v, s, s1, s2, s3, v1, s4));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtablePostTargetClosestComments(long v, String s, String s1, int v1, String s2) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "targetCommentId");
        return this.toModel(this.a.getOtablePostTargetClosestComments(v, s, s1, v1, s2));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtablePostTargetComments(long v, String s, String s1, int v1, String s2) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "targetCommentId");
        return this.toModel(this.a.getOtablePostTargetComments(v, s, s1, v1, s2));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getOtableRandomProfileImage() {
        return this.toModel(this.a.getOtableRandomProfileImage());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getPost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.getPost(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getPostForModify(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.preModifyPost(v, s));
    }

    @Override  // Dc.h
    public Object getProfileGuidePutOffTime(kotlin.coroutines.d d0) {
        net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl.getProfileGuidePutOffTime.1 ocafeRepositoryImpl$getProfileGuidePutOffTime$10;
        if(d0 instanceof net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl.getProfileGuidePutOffTime.1) {
            ocafeRepositoryImpl$getProfileGuidePutOffTime$10 = (net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl.getProfileGuidePutOffTime.1)d0;
            int v = ocafeRepositoryImpl$getProfileGuidePutOffTime$10.label;
            if((v & 0x80000000) == 0) {
                ocafeRepositoryImpl$getProfileGuidePutOffTime$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        OcafeRepositoryImpl.this = ocafeRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeRepositoryImpl.this.getProfileGuidePutOffTime(this);
                    }
                };
            }
            else {
                ocafeRepositoryImpl$getProfileGuidePutOffTime$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeRepositoryImpl$getProfileGuidePutOffTime$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    OcafeRepositoryImpl.this = ocafeRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeRepositoryImpl.this.getProfileGuidePutOffTime(this);
                }
            };
        }
        Object object0 = ocafeRepositoryImpl$getProfileGuidePutOffTime$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(ocafeRepositoryImpl$getProfileGuidePutOffTime$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                ocafeRepositoryImpl$getProfileGuidePutOffTime$10.label = 1;
                object0 = this.b.getProfileGuidePutOffTime(ocafeRepositoryImpl$getProfileGuidePutOffTime$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return T.isBlank(((String)object0)) ? null : ((OffsetDateTime)kotlinx.serialization.json.b.Default.decodeFromString(this.c, ((String)object0)));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getRankedOtablesFirstPage() {
        GetExplorePopularTablesRequest getExplorePopularTablesRequest0 = new GetExplorePopularTablesRequest(null, 1, null);
        return this.toModel(this.a.getExplorePopularTables(getExplorePopularTablesRequest0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getRankedOtablesMorePage(List list0) {
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "tableIds");
        GetExplorePopularTablesRequest getExplorePopularTablesRequest0 = new GetExplorePopularTablesRequest(list0);
        return this.toModel(this.a.getExplorePopularTables(getExplorePopularTablesRequest0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getRecommendWriteTargetTables(String s, String s1) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "title");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "content");
        WriteSelectTableRequestDTO writeSelectTableRequestDTO0 = new WriteSelectTableRequestDTO(s, s1);
        return this.toModel(this.a.getRecommendWriteTargetTables(writeSelectTableRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getShots(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.getShots(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getSideMenuFoldState(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "key");
        return this.b.getSideMenuFoldState(s);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getSuspendProfileList(long v) {
        return this.toModel(this.a.getSuspendProfileList(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getTableNameHint(String s, Long long0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "keyword");
        OtableNameHintRequestDTO otableNameHintRequestDTO0 = new OtableNameHintRequestDTO(s, long0);
        return this.toModel(this.a.getTableNameHint(otableNameHintRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getUseTermAgree() {
        return this.a.getUseTermAgree();
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getUserProfileRandomImage() {
        return this.toModel(this.a.getUserProfileRandomImage());
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getUserSideMenu(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.getUserSideMenu(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getWebViewComments(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.getCommentsWebView(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h getWebViewPost(long v, String s, String s1, String s2, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "viewTypeRef");
        kotlin.jvm.internal.A.checkNotNullParameter(s2, "searchCtx");
        String[] arr_s = {"larger", "normal", "smaller"};
        HashMap hashMap0 = new HashMap();
        hashMap0.put("isSimple", (SettingManager.isContentOnlySetting() ? "true" : "false"));
        hashMap0.put("installedVersion", "6.5.1");
        hashMap0.put("ref", s1);
        if(s2.length() > 0) {
            hashMap0.put("searchCtx", s2);
        }
        String s3 = SettingManager.INSTANCE.customizeFileFontPathOrEmpty();
        String s4 = SettingManager.isBoldFontSetting() ? "bold" : "";
        String s5 = SettingManager.isReduceTitleSizeSetting() ? "smaller" : "";
        String s6 = arr_s[SettingManager.getArticleFontSizeSetting()];
        String s7 = arr_s[SettingManager.getCommentFontSizeSetting()];
        String s8 = SettingManager.getArticleImageSize() == 0 ? "big" : "normal";
        return z ? this.toModel(this.a.getPostWebView(v, s, hashMap0, s3, s4, s5, s6, s7, s8, "dark")) : this.toModel(this.a.getPostWebView(v, s, hashMap0, s3, s4, s5, s6, s7, s8, ""));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h isTableEntered(String s, long v) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "userId");
        return this.b.isTableEntered(s, v);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h joinTable(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.joinTable(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h loadOpenGraph(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "url");
        return this.toModel(this.a.loadOpenGraph(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h modifyComment(long v, String s, String s1, CommentCreateRequestModel commentCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(s1, "commentId");
        kotlin.jvm.internal.A.checkNotNullParameter(commentCreateRequestModel0, "requestModel");
        CommentCreateRequestDTO commentCreateRequestDTO0 = CommentCreateRequestDTO.Companion.from(commentCreateRequestModel0);
        return this.toModel(this.a.modifyComment(v, s, s1, commentCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h modifyOtableType(long v, TableType tableType0) {
        kotlin.jvm.internal.A.checkNotNullParameter(tableType0, "tableType");
        OtableModifyTypeRequestDTO otableModifyTypeRequestDTO0 = new OtableModifyTypeRequestDTO(tableType0.toRequestModel());
        return this.toModel(this.a.modifyOtableType(v, otableModifyTypeRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h modifyPost(long v, String s, PostModifyRequestModel postModifyRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(postModifyRequestModel0, "requestModel");
        PostModifyRequestDTO postModifyRequestDTO0 = PostModifyRequestDTO.Companion.from(postModifyRequestModel0);
        return this.toModel(this.a.modifyPost(v, s, postModifyRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h modifyProfileInfo(String s, OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeProfileCreateRequestModel0, "requestModel");
        OcafeProfileCreateRequestDTO ocafeProfileCreateRequestDTO0 = OcafeProfileCreateRequestDTO.Companion.from(ocafeProfileCreateRequestModel0);
        return this.toModel(this.a.modifyProfileInfo(s, ocafeProfileCreateRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h mofidyOtableDetails(long v, OtableModifyRequestModel otableModifyRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableModifyRequestModel0, "requestModel");
        OtableModifyRequestDTO otableModifyRequestDTO0 = OtableModifyRequestDTO.Companion.from(otableModifyRequestModel0);
        return this.toModel(this.a.modifyOtable(v, otableModifyRequestDTO0));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h openCommentInput(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.openCommentInput(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h recommendPost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.recommendPost(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h registerNotice(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.registerNotice(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h requestCreateUser(OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeProfileCreateRequestModel0, "requestModel");
        OcafeProfileCreateRequestDTO ocafeProfileCreateRequestDTO0 = OcafeProfileCreateRequestDTO.Companion.from(ocafeProfileCreateRequestModel0);
        return this.toModel(this.a.createUser(ocafeProfileCreateRequestDTO0));
    }

    @Override  // Dc.h
    public Object setProfileGuidePutOffTime(OffsetDateTime offsetDateTime0, kotlin.coroutines.d d0) {
        String s = kotlinx.serialization.json.b.Default.encodeToString(this.c, offsetDateTime0);
        Object object0 = this.b.setProfileGuidePutOffTime(s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h setShotList(long v, String s, ShotsRequestModel shotsRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        kotlin.jvm.internal.A.checkNotNullParameter(shotsRequestModel0, "shots");
        ShotsRequestDTO shotsRequestDTO0 = ShotsRequestDTO.Companion.from(shotsRequestModel0);
        return this.toModel(this.a.setShots(v, s, shotsRequestDTO0));
    }

    @Override  // Dc.h
    public Object setSideMenuFoldState(String s, boolean z, kotlin.coroutines.d d0) {
        Object object0 = this.b.setSideMenuFold(s, z, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h setTableCreationLimit(LimitTypeOfUserModel limitTypeOfUserModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(limitTypeOfUserModel0, "limitType");
        switch(J.$EnumSwitchMapping$0[limitTypeOfUserModel0.ordinal()]) {
            case 1: {
                return this.toModel(this.a.setTableCreationLimit(LimitTypeOfUserDTO.DAILY));
            }
            case 2: {
                return this.toModel(this.a.setTableCreationLimit(LimitTypeOfUserDTO.TOTAL));
            }
            case 3: {
                return this.toModel(this.a.setTableCreationLimit(LimitTypeOfUserDTO.UNLIMITED));
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // Dc.h
    public Object setTableEntered(String s, long v, boolean z, kotlin.coroutines.d d0) {
        Object object0 = this.b.setTableEntered(s, v, z, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h suspendProfile(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.suspendProfile(v, s));
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public kotlinx.coroutines.flow.h toListModel(kotlinx.coroutines.flow.h h0) {
        return A.super.toListModel(h0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public kotlinx.coroutines.flow.h toModel(kotlinx.coroutines.flow.h h0) {
        return A.super.toModel(h0);
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h unRecommendPost(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "postId");
        return this.toModel(this.a.unRecommendPost(v, s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h unblockProfile(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.unblockProfile(s));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h unregisterNotice(long v) {
        return this.toModel(this.a.unregisterNotice(v));
    }

    @Override  // Dc.h
    public kotlinx.coroutines.flow.h unsuspendProfile(long v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "profileId");
        return this.toModel(this.a.unsuspendProfile(v, s));
    }
}


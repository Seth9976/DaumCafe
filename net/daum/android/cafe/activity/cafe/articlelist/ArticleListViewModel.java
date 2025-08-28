package net.daum.android.cafe.activity.cafe.articlelist;

import U7.p;
import Z7.B;
import ac.d;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import i9.c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.F0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.P;
import net.daum.android.cafe.activity.cafe.q;
import net.daum.android.cafe.db.RecentBoardRepository;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.model.legacy.SavedBoard;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.f;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import p9.b;
import sc.a;

@Metadata(d1 = {"\u0000\u00B2\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u0005B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020#H\u0002J\b\u0010S\u001A\u00020\'H\u0002J\b\u0010T\u001A\u00020\'H\u0002J\u0010\u0010U\u001A\u00020\'2\u0006\u0010V\u001A\u00020WH\u0002J\b\u0010X\u001A\u00020\'H\u0002J\u0010\u0010Y\u001A\u00020\'2\u0006\u0010Z\u001A\u00020#H\u0002J\u0016\u0010[\u001A\u00020\'2\u0006\u0010\\\u001A\u00020]2\u0006\u0010^\u001A\u00020_J\u0006\u0010`\u001A\u00020\'J\b\u0010a\u001A\u00020\'H\u0002J\b\u0010b\u001A\u00020\'H\u0002J\u0016\u0010c\u001A\u00020d2\f\u0010e\u001A\b\u0012\u0004\u0012\u00020g0fH\u0002J\u0010\u0010h\u001A\u00020\'2\u0006\u0010i\u001A\u00020@H\u0002J\u000E\u0010j\u001A\b\u0012\u0004\u0012\u00020l0kH\u0002J\u001C\u0010m\u001A\u00020n2\b\u0010Z\u001A\u0004\u0018\u00010#2\b\u0010o\u001A\u0004\u0018\u00010pH\u0002J\u001C\u0010q\u001A\u00020\'2\u0006\u0010i\u001A\u00020@2\f\u0010r\u001A\b\u0012\u0004\u0012\u00020\'0sJ\u0006\u0010t\u001A\u00020\'J\u001A\u0010u\u001A\u00020\'2\b\u0010\u001D\u001A\u0004\u0018\u00010\u000F2\b\u0010v\u001A\u0004\u0018\u00010\u000FJ\b\u0010w\u001A\u00020\'H\u0002J\u0006\u0010x\u001A\u00020\'J\b\u0010y\u001A\u00020\'H\u0002J\b\u0010z\u001A\u00020\'H\u0002J\b\u0010{\u001A\u00020\'H\u0002J\u000E\u0010|\u001A\b\u0012\u0004\u0012\u00020@0kH\u0002J\u000E\u0010}\u001A\b\u0012\u0004\u0012\u00020l0kH\u0002J\b\u0010~\u001A\u00020nH\u0002J\b\u0010\u007F\u001A\u0004\u0018\u00010#J\t\u0010\u0080\u0001\u001A\u00020nH\u0002J\u0007\u0010\u0081\u0001\u001A\u00020\'J\t\u0010\u0082\u0001\u001A\u00020\'H\u0002J\u0017\u0010\u0083\u0001\u001A\u00020\'2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u000FJ\u0019\u0010\u0084\u0001\u001A\u00020n2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u000FH\u0002J\u0010\u0010\u0085\u0001\u001A\u00020\'2\u0007\u0010\u0086\u0001\u001A\u00020gJ\u0011\u0010\u0088\u0001\u001A\u00020\'2\u0006\u0010e\u001A\u00020gH\u0002J \u0010\u0089\u0001\u001A\u00020d2\r\u0010\u008A\u0001\u001A\b\u0012\u0004\u0012\u00020g0f2\u0006\u0010e\u001A\u00020gH\u0002J\u0011\u0010\u008B\u0001\u001A\u00020\'2\b\u0010\u008B\u0001\u001A\u00030\u008C\u0001J0\u0010\u008D\u0001\u001A\u00020\'2\'\u0010\u008E\u0001\u001A\"\u0012\u0004\u0012\u00020\u000F\u0012\u0006\u0012\u0004\u0018\u00010K0Jj\u0010\u0012\u0004\u0012\u00020\u000F\u0012\u0006\u0012\u0004\u0018\u00010K`LJ\u0018\u0010\u008F\u0001\u001A\u00020\'2\r\u0010\u0090\u0001\u001A\b\u0012\u0004\u0012\u00020g0fH\u0016J\'\u0010\u0091\u0001\u001A\u00020\'2\r\u0010\u0092\u0001\u001A\b\u0012\u0004\u0012\u00020g0f2\r\u0010\u0093\u0001\u001A\b\u0012\u0004\u0012\u00020g0fH\u0016J\u0012\u0010\u0094\u0001\u001A\u00020\'2\u0007\u0010\u0095\u0001\u001A\u00020\u000FH\u0016J/\u0010\u0096\u0001\u001A\u00020\'2\u0014\u0010\u0097\u0001\u001A\u000F\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020K0\u0098\u00012\u000E\u0010\u0099\u0001\u001A\t\u0012\u0004\u0012\u00020\u000F0\u009A\u0001H\u0016J0\u0010\u009B\u0001\u001A\u00020\'2\'\u0010\u009C\u0001\u001A\"\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030\u009E\u00010\u009D\u0001j\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030\u009E\u0001`\u009F\u0001J\b\u0010\u00A0\u0001\u001A\u00030\u00A1\u0001J\u0013\u0010\u00A2\u0001\u001A\u00030\u00A1\u00012\u0007\u0010\u00A3\u0001\u001A\u00020nH\u0002J\u001C\u0010\u00A4\u0001\u001A\u00030\u00A1\u00012\u0007\u0010\u00A5\u0001\u001A\u00020n2\u0007\u0010\u00A6\u0001\u001A\u00020nH\u0002R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001E\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F@BX\u0082\u000E\u00A2\u0006\b\n\u0000\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F@BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0012R\u001A\u0010\u0017\u001A\u00020\u0018X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\"\u0010\u001D\u001A\u0004\u0018\u00010\u000F2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0015R\"\u0010\u001F\u001A\u0004\u0018\u00010\u000F2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0015R\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020#0\"\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0017\u0010)\u001A\b\u0012\u0004\u0012\u00020*0\"\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010%R\u0017\u0010,\u001A\b\u0012\u0004\u0012\u00020.0-\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0017\u00101\u001A\b\u0012\u0004\u0012\u00020302\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105R\u0017\u00106\u001A\b\u0012\u0004\u0012\u00020702\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00105R\u0017\u00109\u001A\b\u0012\u0004\u0012\u00020:02\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u00105R\u0017\u0010<\u001A\b\u0012\u0004\u0012\u00020=02\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u00105R\u0017\u0010?\u001A\b\u0012\u0004\u0012\u00020@02\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u00105R\u0019\u0010B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010C0\"\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u0010%R\u0014\u0010E\u001A\b\u0012\u0004\u0012\u00020F02X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010G\u001A\b\u0012\u0004\u0012\u00020F02\u00A2\u0006\b\n\u0000\u001A\u0004\bH\u00105R*\u0010I\u001A\u001E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020K0Jj\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020K`LX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010M\u001A\u00020NX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010O\u001A\u00020PX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010Q\u001A\u00020RX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000F\u0010\u0087\u0001\u001A\u00020dX\u0082D\u00A2\u0006\u0002\n\u0000\u00A8\u0006\u00A7\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/ArticleListViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/util/block/BlockMapController;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "visitLogRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;)V", "getVisitLogRepository", "()Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "value", "", "grpCode", "setGrpCode", "(Ljava/lang/String;)V", "fldId", "getFldId", "()Ljava/lang/String;", "setFldId", "syncTime", "", "getSyncTime", "()J", "setSyncTime", "(J)V", "headContent", "getHeadContent", "headContentSortType", "getHeadContentSortType", "boardLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lnet/daum/android/cafe/model/Board;", "getBoardLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setBoardLiveData", "", "it", "articlesLiveData", "Lnet/daum/android/cafe/activity/cafe/articlelist/BoardArticleListItem;", "getArticlesLiveData", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/cafe/home/composable/CafeHomeBottomTabBarState;", "getBottomTabBarState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "initLoadingEvent", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/cafe/articlelist/InitLoadingStatus;", "getInitLoadingEvent", "()Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "moreLoadingEvent", "Lnet/daum/android/cafe/activity/cafe/articlelist/MoreLoadingStatus;", "getMoreLoadingEvent", "scrollTopEvent", "Ljava/lang/Void;", "getScrollTopEvent", "showDialogEvent", "Lnet/daum/android/cafe/activity/cafe/articlelist/ShowDialogEvent;", "getShowDialogEvent", "articlesLoadInitSuccessEvent", "Lnet/daum/android/cafe/model/Articles;", "getArticlesLoadInitSuccessEvent", "errorLayoutTypeEvent", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getErrorLayoutTypeEvent", "_articleListEvent", "Lnet/daum/android/cafe/activity/cafe/articlelist/ArticleListEvent;", "articleListEvent", "getArticleListEvent", "blockHashMap", "Ljava/util/HashMap;", "Lnet/daum/android/cafe/model/block/Block;", "Lkotlin/collections/HashMap;", "articleListRepository", "Lnet/daum/android/cafe/activity/cafe/articlelist/repository/ArticleListRepository;", "recentBoardRepository", "Lnet/daum/android/cafe/db/RecentBoardRepository;", "blockMemberRepository", "Lnet/daum/android/cafe/repository/BlockMemberRepository;", "loadDataIfNeed", "loadBoard", "updateTabbar", "exceptionCode", "Lnet/daum/android/cafe/exception/ExceptionCode;", "updatePageInfo", "tiaraArticleListPageView", "board", "tiaraClick", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "loadInit", "loadMemo", "loadArticle", "getSplitIndex", "", "article", "", "Lnet/daum/android/cafe/model/Article;", "onLoadInitSuccess", "articles", "onLoadInitFailure", "Lio/reactivex/functions/Consumer;", "", "hasReadRole", "", "member", "Lnet/daum/android/cafe/model/Member;", "updateRecentBoard", "success", "Lkotlin/Function0;", "onClearHeadContent", "onChangedHeadContent", "sortType", "loadHeadContent", "loadMore", "loadMoreMemo", "loadMoreHeadContSearch", "loadMoreArticle", "onLoadMoreSuccess", "onLoadMoreFailure", "isHeadContentSelected", "getBoardLiveDataValue", "isMemoBoard", "onClickBellButton", "bellButtonWithoutReadPermission", "onContentChanged", "isSameBoard", "removeItem", "removeArticle", "NO_POSITION", "removeArticleItem", "findPosition", "articleList", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "updateBlockMap", "blockMapForUpdate", "initBlockMap", "initList", "moreBlockMapThenUpdate", "moreList", "articleListForUpdate", "removeBlockMapThenUpdate", "userId", "updateBlockMapThenUpdate", "blockMap", "", "unblockSet", "", "sync", "articleUpdateEventHistory", "Ljava/util/LinkedHashMap;", "Lnet/daum/android/cafe/activity/cafe/ArticleUpdateEvent;", "Lkotlin/collections/LinkedHashMap;", "visitCafeFolder", "Lkotlinx/coroutines/Job;", "setBottomTabBarVisible", "isVisible", "setBottomTabBarState", "isGuest", "writeEnabled", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleListViewModel extends CafeStateViewModel implements a {
    public static final int $stable = 8;
    public final t A;
    public final d B;
    public final d C;
    public final d D;
    public final d E;
    public final d F;
    public final X G;
    public final d H;
    public final d I;
    public final HashMap J;
    public final c K;
    public final RecentBoardRepository L;
    public final net.daum.android.cafe.repository.a M;
    public final int N;
    public final r0 r;
    public final V s;
    public final String t;
    public final String u;
    public long v;
    public String w;
    public String x;
    public final X y;
    public final X z;

    public ArticleListViewModel(r0 r00, V v0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(v0, "visitLogRepository");
        super(null, 1, null);
        this.r = r00;
        this.s = v0;
        String s = (String)r00.get("GRPCODE");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        this.t = s;
        String s2 = (String)r00.get("FLDID");
        if(s2 != null) {
            s1 = s2;
        }
        this.u = s1;
        this.v = System.currentTimeMillis();
        X x0 = r00.getLiveData("BOARD");
        this.y = x0;
        this.z = new X();
        b b0 = new b(false, false, false, 6, null);
        this.A = CafeFlow.Companion.stateFlow(b0);
        this.B = new d();
        this.C = new d();
        this.D = new d();
        this.E = new d();
        this.F = new d();
        X x1 = new X();
        this.G = x1;
        d d0 = new d();
        this.H = d0;
        this.I = d0;
        this.J = new HashMap();
        c c0 = new c(s, s1);
        this.K = c0;
        this.L = new RecentBoardRepository();
        this.M = new net.daum.android.cafe.repository.a();
        Board board0 = (Board)x0.getValue();
        if(s.length() <= 0 || s1.length() <= 0) {
            x1.postValue(ErrorLayoutType.BOARD_NOT_VALID);
        }
        else if(board0 != null) {
            this.e(board0);
            W.updateCafePageInfo$default(this.t, this.u, null, 4, null);
            this.loadInit();
        }
        else {
            c0.getBoard(new x(this, 4), new x(this, 1));
        }
        this.N = -1;
    }

    // 去混淆评级： 低(30)
    public static boolean b(Board board0, Member member0) {
        return board0 != null && member0 != null && (p0.hasReadRole(board0.getReadPerm(), member0.getRolecode()) || member0.isAdmin() || d0.INSTANCE.hasReadPerm(member0));
    }

    public final void c() {
        this.D.call();
        if(this.getBoardLiveDataValue() != null) {
            String s = this.w == null ? "" : this.w;
            String s1 = this.x == null ? "" : this.x;
            x x0 = new x(this, 7);
            x x1 = new x(this, 0);
            this.K.getArticlesFromBoard(true, s, s1, x0, x1);
        }
    }

    public final void d(Articles articles0) {
        X x0 = this.G;
        x0.postValue(null);
        this.B.postValue(InitLoadingStatus.Done);
        if(ArticleListViewModel.b(articles0.getBoard(), articles0.getMember())) {
            CafeStateViewModel.launch$default(this, null, new ArticleListViewModel.setBottomTabBarVisible.1(this, true, null), 1, null);
            List list0 = articles0.getArticle();
            A.checkNotNullExpressionValue(list0, "getArticle(...)");
            int v = list0.size();
            int v1;
            for(v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    v1 = 0;
                    break;
                }
                if(!((Article)list0.get(v1)).getNotice()) {
                    break;
                }
            }
            List list1 = articles0.getArticle();
            A.checkNotNullExpressionValue(list1, "getArticle(...)");
            List list2 = s0.slice(list1, B.until(0, v1));
            List list3 = articles0.getArticle();
            A.checkNotNullExpressionValue(list3, "getArticle(...)");
            List list4 = s0.toMutableList(s0.slice(list3, B.until(v1, articles0.getArticle().size())));
            CafeInfo cafeInfo0 = articles0.getCafeInfo();
            A.checkNotNullExpressionValue(cafeInfo0, "getCafeInfo(...)");
            Board board0 = articles0.getBoard();
            A.checkNotNullExpressionValue(board0, "getBoard(...)");
            C c0 = new C(articles0.getTotalSize(), articles0.getTotalNewSize(), list2, list4, cafeInfo0, board0, articles0.getMember());
            this.initBlockMap(c0.getArticles());
            this.z.postValue(c0);
            Member member0 = c0.getCurrentMember();
            if(member0 != null && member0.isGuest()) {
                CafeStateViewModel.launch$default(this, null, new ArticleListViewModel.setBottomTabBarState.1(this, true, false, null), 1, null);
                return;
            }
            CafeStateViewModel.launch$default(this, null, new ArticleListViewModel.setBottomTabBarState.1(this, false, c0.canWrite(), null), 1, null);
            return;
        }
        CafeStateViewModel.launch$default(this, null, new ArticleListViewModel.setBottomTabBarVisible.1(this, false, null), 1, null);
        x0.postValue(ErrorLayoutType.Companion.getNoPermLayout(articles0.getCafeInfo(), articles0.getBoard(), articles0.getMember(), Z0.MCAFE_NOT_AUTHENTICATED));
    }

    public final void e(Board board0) {
        Map map0 = new net.daum.android.cafe.external.tiara.c(this.t, null, this.u, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFA, null).toMap();
        net.daum.android.cafe.external.tiara.t.pageViewWithQuery$default(Section.Companion.getSectionByBoard(board0), Page.article_list, map0, null, 8, null);
    }

    public final d getArticleListEvent() {
        return this.I;
    }

    public final X getArticlesLiveData() {
        return this.z;
    }

    public final d getArticlesLoadInitSuccessEvent() {
        return this.F;
    }

    public final X getBoardLiveData() {
        return this.y;
    }

    public final Board getBoardLiveDataValue() {
        return (Board)this.y.getValue();
    }

    public final t getBottomTabBarState() {
        return this.A;
    }

    public final X getErrorLayoutTypeEvent() {
        return this.G;
    }

    public final String getFldId() {
        return this.u;
    }

    public final String getHeadContent() {
        return this.w;
    }

    public final String getHeadContentSortType() {
        return this.x;
    }

    public final d getInitLoadingEvent() {
        return this.B;
    }

    public final d getMoreLoadingEvent() {
        return this.C;
    }

    public final d getScrollTopEvent() {
        return this.D;
    }

    public final d getShowDialogEvent() {
        return this.E;
    }

    public final long getSyncTime() {
        return this.v;
    }

    public final V getVisitLogRepository() {
        return this.s;
    }

    @Override  // sc.a
    public void initBlockMap(List list0) {
        A.checkNotNullParameter(list0, "initList");
        sc.c.INSTANCE.init(this.J, list0);
    }

    public final void loadInit() {
        this.D.call();
        Board board0 = this.getBoardLiveDataValue();
        c c0 = this.K;
        if(board0 != null && board0.isMemoBoard()) {
            this.B.postValue(InitLoadingStatus.FirstPage);
            c0.getMemoList(true, new x(this, 3), new x(this, 0));
            return;
        }
        if(this.w != null && this.w.length() > 0) {
            this.c();
            return;
        }
        c0.getArticleList(true, new x(this, 6), new x(this, 0));
    }

    public final void loadMore() {
        boolean z = true;
        Board board0 = this.getBoardLiveDataValue();
        if(board0 == null || !board0.isMemoBoard()) {
            z = false;
        }
        c c0 = this.K;
        if(z) {
            this.B.postValue(InitLoadingStatus.FirstPage);
            c0.getMemoList(false, new x(this, 5), new x(this, 2));
            return;
        }
        if(this.w != null && this.w.length() > 0) {
            String s = this.w == null ? "" : this.w;
            String s1 = this.x == null ? "" : this.x;
            x x0 = new x(this, 5);
            x x1 = new x(this, 2);
            this.K.getArticlesFromBoard(false, s, s1, x0, x1);
            return;
        }
        c0.getArticleList(false, new x(this, 5), new x(this, 2));
    }

    @Override  // sc.a
    public void moreBlockMapThenUpdate(List list0, List list1) {
        A.checkNotNullParameter(list0, "moreList");
        A.checkNotNullParameter(list1, "articleListForUpdate");
        sc.c.INSTANCE.moreThenUpdate(this.J, list0, list1);
    }

    public final void onChangedHeadContent(String s, String s1) {
        this.w = s;
        this.x = s1;
        this.c();
    }

    public final void onClearHeadContent() {
        this.w = null;
        this.x = null;
    }

    public final void onClickBellButton() {
        C c0 = (C)this.z.getValue();
        d d0 = this.E;
        if(c0 != null) {
            Member member0 = c0.getCurrentMember();
            if(member0 != null && !member0.isGuest()) {
                if(c0.getBoard().isMemoBoard()) {
                    d0.postValue(ShowDialogEvent.KeywordNotiWithoutDialog);
                    return;
                }
                d0.postValue(ShowDialogEvent.SelectHotplyOrKeyWord);
                return;
            }
            d0.postValue(ShowDialogEvent.NeedJoin);
            return;
        }
        Board board0 = this.getBoardLiveDataValue();
        if(board0 != null && board0.isMemoBoard()) {
            d0.postValue(ShowDialogEvent.KeywordNotiWithoutDialog);
            return;
        }
        d0.postValue(ShowDialogEvent.SelectHotplyOrKeyWord);
    }

    public final void onContentChanged(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        if(A.areEqual(s, this.t) && A.areEqual(s1, this.u) && this.getBoardLiveDataValue() != null) {
            this.loadInit();
        }
    }

    @Override  // sc.a
    public void removeBlockMapThenUpdate(String s) {
        A.checkNotNullParameter(s, "userId");
        X x0 = this.z;
        C c0 = (C)x0.getValue();
        if(c0 == null) {
            c0 = null;
        }
        else {
            sc.c.INSTANCE.removeThenUpdate(this.J, s, c0.getArticles());
        }
        x0.setValue(c0);
    }

    public final void removeItem(Article article0) {
        A.checkNotNullParameter(article0, "removeArticle");
        X x0 = this.z;
        C c0 = (C)x0.getValue();
        if(c0 != null) {
            List list0 = c0.getArticles();
            int v = list0.size();
            int v1;
            for(v1 = 0; true; ++v1) {
                int v2 = this.N;
                if(v1 >= v) {
                    v1 = v2;
                    break;
                }
                if(f.equals(((Article)list0.get(v1)), article0)) {
                    break;
                }
            }
            if(v1 != v2) {
                list0.remove(v1);
                c0.setArticles(list0);
                x0.postValue(c0);
            }
        }
    }

    public final void setSyncTime(long v) {
        this.v = v;
    }

    public final void sync(LinkedHashMap linkedHashMap0) {
        A.checkNotNullParameter(linkedHashMap0, "articleUpdateEventHistory");
        for(Object object0: P.filterAfter(linkedHashMap0, this.v)) {
            q q0 = (q)object0;
            switch(y.$EnumSwitchMapping$0[q0.getType().ordinal()]) {
                case 1: {
                    this.removeItem(q0.getOriginArticle());
                    break;
                }
                case 2: {
                    this.removeItem(q0.getOriginArticle());
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        this.v = System.currentTimeMillis();
    }

    public final void tiaraClick(Page page0, Layer layer0) {
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        Board board0 = this.getBoardLiveDataValue();
        if(board0 != null) {
            net.daum.android.cafe.external.tiara.t.click$default(Section.Companion.getSectionByBoard(board0), page0, layer0, null, null, null, 56, null);
        }
    }

    public final void unblock(Unblock unblock0) {
        A.checkNotNullParameter(unblock0, "unblock");
        D9.q q0 = new D9.q(15, this, unblock0);
        x x0 = new x(this, 8);
        this.M.remove(unblock0.getGrpId(), unblock0.getBlockId(), q0, x0);
    }

    public final void updateBlockMap(HashMap hashMap0) {
        A.checkNotNullParameter(hashMap0, "blockMapForUpdate");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(map$Entry0.getValue() != null) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object1: linkedHashMap0.entrySet()) {
            Object object2 = ((Map.Entry)object1).getKey();
            Object object3 = ((Map.Entry)object1).getValue();
            A.checkNotNull(object3);
            linkedHashMap1.put(object2, ((Block)object3));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for(Object object4: hashMap0.entrySet()) {
            Map.Entry map$Entry1 = (Map.Entry)object4;
            if(map$Entry1.getValue() == null) {
                linkedHashMap2.put(map$Entry1.getKey(), map$Entry1.getValue());
            }
        }
        this.updateBlockMapThenUpdate(linkedHashMap1, linkedHashMap2.keySet());
    }

    @Override  // sc.a
    public void updateBlockMapThenUpdate(Map map0, Set set0) {
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        X x0 = this.z;
        C c0 = (C)x0.getValue();
        if(c0 == null) {
            c0 = null;
        }
        else {
            sc.c.INSTANCE.updateThenUpdate(this.J, map0, set0, c0.getArticles());
        }
        x0.setValue(c0);
    }

    public final void updateRecentBoard(Articles articles0, U7.a a0) {
        A.checkNotNullParameter(articles0, "articles");
        A.checkNotNullParameter(a0, "success");
        SavedBoard savedBoard0 = new SavedBoard();
        Board board0 = this.getBoardLiveDataValue();
        if(board0 == null) {
            return;
        }
        savedBoard0.setUserid(articles0.getMember().getUserid());
        savedBoard0.setGrpcode(this.t);
        savedBoard0.setFldid(this.u);
        savedBoard0.setFldname(board0.getName());
        savedBoard0.setFldtype(board0.getBoardType());
        x x0 = new x(a0, 9);
        this.L.addRecentBoard(savedBoard0, x0);
    }

    public final N0 visitCafeFolder() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                ArticleListViewModel.this = articleListViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.cafe.articlelist.ArticleListViewModel.visitCafeFolder.1(ArticleListViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.cafe.articlelist.ArticleListViewModel.visitCafeFolder.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ((VisitLogRepositoryImpl)ArticleListViewModel.this.getVisitLogRepository()).visitCafeFolder(ArticleListViewModel.this.t, ArticleListViewModel.this.getFldId(), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}


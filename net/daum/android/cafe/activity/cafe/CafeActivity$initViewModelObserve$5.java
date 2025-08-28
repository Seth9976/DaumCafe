package net.daum.android.cafe.activity.cafe;

import O7.a;
import O7.d;
import U7.p;
import android.content.DialogInterface;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.model.image.ImageItem;
import xd.m;
import xd.q;

@d(c = "net.daum.android.cafe.activity.cafe.CafeActivity$initViewModelObserve$5", f = "CafeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lnet/daum/android/cafe/activity/cafe/ArticleListEvent;", "Lnet/daum/android/cafe/model/CafeDataModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeActivity.initViewModelObserve.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeActivity.initViewModelObserve.5(CafeActivity cafeActivity0, kotlin.coroutines.d d0) {
        CafeActivity.this = cafeActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeActivity.initViewModelObserve.5(CafeActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Pair)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Pair pair0, kotlin.coroutines.d d0) {
        return ((CafeActivity.initViewModelObserve.5)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        q q0;
        Pair pair0 = (Pair)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        net.daum.android.cafe.activity.cafe.p p0 = (net.daum.android.cafe.activity.cafe.p)pair0.component1();
        CafeDataModel cafeDataModel0 = (CafeDataModel)pair0.component2();
        if(p0 instanceof i) {
            CafeActivity.this.getViewController().openDrawer();
            return L.INSTANCE;
        }
        if(p0 instanceof g) {
            CafeActivity.access$onRequestGoJoin(CafeActivity.this);
            return L.INSTANCE;
        }
        if(p0 instanceof l) {
            CafeActivity.this.onRequestUpdateDrawer(FolderType.RECENT);
            return L.INSTANCE;
        }
        if(p0 instanceof n) {
            Board board0 = ((n)p0).getBoard();
            if(board0 == null) {
                q0 = null;
            }
            else {
                CafeActivity cafeActivity0 = CafeActivity.this;
                if(A.areEqual(board0.getBoardType(), "V")) {
                    q0 = new m(cafeActivity0, 0, 2, null).setTitle(Z0.AlertDialog_board_write_post_blocked_message).setNegativeButton(Z0.ok, new E(0)).setPositiveButton(Z0.BoardFragment_notice_on, new F(cafeActivity0, 0)).show();
                }
                else {
                    CafeActivity.access$onRequestWriteActivity(cafeActivity0, board0.getFldid());
                    q0 = L.INSTANCE;
                }
            }
            CafeActivity cafeActivity1 = CafeActivity.this;
            if(q0 != null) {
                return L.INSTANCE;
            }
            CafeActivity.access$onRequestWriteActivity(cafeActivity1, null);
            return L.INSTANCE;
        }
        if(p0 instanceof o) {
            String s = ((o)p0).getBoard().getFldid();
            A.checkNotNullExpressionValue(s, "getFldid(...)");
            CafeActivity.access$onRequestWriteMemoActivity(CafeActivity.this, s);
            return L.INSTANCE;
        }
        if(p0 instanceof h) {
            String s1 = ((h)p0).getBoard().getFldid();
            CafeActivity.access$onRequestGoKeywordNotiSetting(CafeActivity.this, s1);
            return L.INSTANCE;
        }
        if(p0 instanceof k) {
            Board board1 = ((k)p0).getBoard();
            String s2 = ((k)p0).getHeadContent();
            String s3 = ((k)p0).getSortType();
            CafeActivity.access$onRequestGoBoardSearch(CafeActivity.this, board1, s2, s3);
            return L.INSTANCE;
        }
        if(p0 instanceof e) {
            Board board2 = ((e)p0).getBoard();
            CafeActivity.access$onRequestGoHotplaceNotiSetting(CafeActivity.this, board2, cafeDataModel0);
            return L.INSTANCE;
        }
        if(p0 instanceof j) {
            String s4 = ((j)p0).getArticle().getUserid();
            Long long0 = a.boxLong(((j)p0).getArticle().getRegDateTime());
            CafeActivity.access$onRequestGoUserProfile(CafeActivity.this, s4, long0);
            return L.INSTANCE;
        }
        if(p0 instanceof f) {
            Addfile addfiles$Addfile0 = ((f)p0).getArticle().getAddFileAt(0);
            ArrayList arrayList0 = new ArrayList();
            A.checkNotNull(addfiles$Addfile0);
            arrayList0.add(new ImageItem(addfiles$Addfile0.getDownurl()));
            CafeActivity.access$onRequestOpenImageViewer(CafeActivity.this, arrayList0, 0);
            return L.INSTANCE;
        }
        if(p0 instanceof net.daum.android.cafe.activity.cafe.m) {
            Addfile addfiles$Addfile1 = ((net.daum.android.cafe.activity.cafe.m)p0).getArticle().getAddFileAt(0);
            A.checkNotNull(addfiles$Addfile1);
            net.daum.android.cafe.activity.video.a.play(CafeActivity.this, addfiles$Addfile1.getMovieType(), addfiles$Addfile1.getFilekey());
            return L.INSTANCE;
        }
        if(p0 instanceof c) {
            Article article0 = ((c)p0).getArticle();
            CafeActivity.access$onRequestGoArticle(CafeActivity.this, article0);
            return L.INSTANCE;
        }
        if(p0 instanceof net.daum.android.cafe.activity.cafe.d) {
            Article article1 = ((net.daum.android.cafe.activity.cafe.d)p0).getArticle();
            CafeActivity.access$onRequestGoComment(CafeActivity.this, article1);
            return L.INSTANCE;
        }
        if(p0 instanceof b) {
            String s5 = ((b)p0).getArticle().getBoard().getFldid();
            A.checkNotNullExpressionValue(s5, "getFldid(...)");
            String s6 = ((b)p0).getArticle().getDataidToString();
            CafeActivity.this.onRequestGoArticleFromAlbumBoard("5", s5, s6);
            return L.INSTANCE;
        }
        if(!(p0 instanceof net.daum.android.cafe.activity.cafe.a)) {
            throw new NoWhenBranchMatchedException();
        }
        String s7 = ((net.daum.android.cafe.activity.cafe.a)p0).getArticle().getFldid();
        CafeActivity.this.refreshWhenArticleRemove(s7);
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$2$lambda$0(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
    }

    private static final void invokeSuspend$lambda$2$lambda$1(CafeActivity cafeActivity0, DialogInterface dialogInterface0, int v) {
        WebBrowserActivity.Companion.intent(cafeActivity0).type(WebBrowserType.Default).url("https://cafe.daum.net/supporters/MbmU/259").start();
        dialogInterface0.dismiss();
    }
}


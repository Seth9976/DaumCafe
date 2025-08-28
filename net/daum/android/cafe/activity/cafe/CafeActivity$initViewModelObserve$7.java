package net.daum.android.cafe.activity.cafe;

import O7.a;
import O7.d;
import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeDataModel;

@d(c = "net.daum.android.cafe.activity.cafe.CafeActivity$initViewModelObserve$7", f = "CafeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lnet/daum/android/cafe/activity/cafe/MovePageAction;", "Lnet/daum/android/cafe/model/CafeDataModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeActivity.initViewModelObserve.7 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeActivity.initViewModelObserve.7(CafeActivity cafeActivity0, kotlin.coroutines.d d0) {
        CafeActivity.this = cafeActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeActivity.initViewModelObserve.7(CafeActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Pair)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Pair pair0, kotlin.coroutines.d d0) {
        return ((CafeActivity.initViewModelObserve.7)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Pair pair0 = (Pair)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        A0 a00 = (A0)pair0.component1();
        CafeDataModel cafeDataModel0 = (CafeDataModel)pair0.component2();
        if(a00 instanceof n0) {
            CafeActivity.access$onRequestGoCafeProfile(CafeActivity.this, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof q0) {
            String s = ((q0)a00).getCurrentBannerSrc();
            CafeActivity.access$onRequestGoEditCafeHome(CafeActivity.this, cafeDataModel0, s);
            return L.INSTANCE;
        }
        if(a00 instanceof u0) {
            CafeActivity.access$onRequestGoManagement(CafeActivity.this);
            return L.INSTANCE;
        }
        if(a00 instanceof j0) {
            CafeActivity.access$onRequestGoManageArticle(CafeActivity.this, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof v0) {
            CafeActivity.access$onRequestGoSearch(CafeActivity.this);
            return L.INSTANCE;
        }
        if(a00 instanceof m0) {
            CafeActivity.access$onRequestGoCafeHome(CafeActivity.this);
            return L.INSTANCE;
        }
        if(a00 instanceof k0) {
            Board board0 = ((k0)a00).getBoard();
            CafeActivity.access$onRequestGoBoard(CafeActivity.this, board0);
            return L.INSTANCE;
        }
        if(a00 instanceof l0) {
            String s1 = ((l0)a00).getFldId();
            CafeActivity.access$onRequestGoBoard(CafeActivity.this, s1);
            return L.INSTANCE;
        }
        if(a00 instanceof i0) {
            Article article0 = ((i0)a00).getArticle();
            CafeActivity.access$onRequestGoArticle(CafeActivity.this, article0, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof o0) {
            CafeActivity.access$onRequestGoChat(CafeActivity.this, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof z0) {
            ArrayList arrayList0 = ((z0)a00).getImages();
            int v = ((z0)a00).getPosition();
            CafeActivity.access$onRequestOpenImageViewer(CafeActivity.this, arrayList0, v);
            return L.INSTANCE;
        }
        if(a00 instanceof s0) {
            CafeActivity.access$onRequestGoJoin(CafeActivity.this);
            return L.INSTANCE;
        }
        if(a00 instanceof r0) {
            CafeActivity.access$onRequestGoHotplaceNotiSetting(CafeActivity.this, null, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof y0) {
            CafeActivity.access$onRequestWriteActivity(CafeActivity.this, null);
            return L.INSTANCE;
        }
        if(a00 instanceof t0) {
            CafeActivity.access$onRequestNotiAndSubscriptionSetting(CafeActivity.this, cafeDataModel0);
            return L.INSTANCE;
        }
        if(a00 instanceof p0) {
            Article article1 = ((p0)a00).getArticle();
            CafeActivity.access$onRequestGoComment(CafeActivity.this, article1);
            return L.INSTANCE;
        }
        if(a00 instanceof w0) {
            CafeActivity cafeActivity0 = CafeActivity.this;
            String s2 = ((w0)a00).getUserId();
            if(s2 == null) {
                s2 = cafeDataModel0.getMember().getUserid();
            }
            A.checkNotNull(s2);
            CafeActivity.access$onRequestGoUserProfile(cafeActivity0, s2, a.boxLong(((w0)a00).getDate()));
            return L.INSTANCE;
        }
        if(a00 instanceof x0) {
            String s3 = cafeDataModel0.getMember().getUserid();
            A.checkNotNullExpressionValue(s3, "getUserid(...)");
            CafeActivity.access$onRequestGoUserProfileSetting(CafeActivity.this, s3);
            return L.INSTANCE;
        }
        if(a00 instanceof h0) {
            String s4 = ((h0)a00).getFldId();
            String s5 = ((h0)a00).getTitle();
            String s6 = ((h0)a00).getPeriod();
            boolean z = ((h0)a00).isLevelUp();
            CafeActivity.access$onRequestGoApplyWrite(CafeActivity.this, s4, s5, s6, z);
            return L.INSTANCE;
        }
        if(a00 instanceof f0) {
            String s7 = ((f0)a00).getFldId();
            int v1 = ((f0)a00).getArticleId();
            String s8 = ((f0)a00).getTitle();
            CafeActivity.access$onRequestGoApplyDetail(CafeActivity.this, s7, v1, s8);
            return L.INSTANCE;
        }
        if(!(a00 instanceof g0)) {
            throw new NoWhenBranchMatchedException();
        }
        String s9 = ((g0)a00).getFldId();
        String s10 = ((g0)a00).getTitle();
        String s11 = ((g0)a00).getPeriod();
        int v2 = ((g0)a00).getArticleId();
        boolean z1 = ((g0)a00).isLevelUp();
        CafeActivity.access$onRequestGoApplyModify(CafeActivity.this, s9, s10, s11, v2, z1);
        return L.INSTANCE;
    }
}


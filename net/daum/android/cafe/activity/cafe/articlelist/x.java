package net.daum.android.cafe.activity.cafe.articlelist;

import A7.g;
import ac.d;
import androidx.lifecycle.X;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class x implements g {
    public final int b;
    public final Object c;

    public x(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                ((ArticleListViewModel)object1).B.postValue(InitLoadingStatus.Done);
                ((ArticleListViewModel)object1).C.postValue(MoreLoadingStatus.Hide);
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Throwable)object0));
                A.checkNotNullExpressionValue(exceptionCode0, "getExceptionCode(...)");
                X x0 = ((ArticleListViewModel)object1).G;
                if(((Throwable)object0) instanceof NestedCafeException && (exceptionCode0.isBoardNotValidException() && !ArticleListViewModel.b(((NestedCafeException)(((Throwable)object0))).getBoard(), ((NestedCafeException)(((Throwable)object0))).getMember()) || ExceptionCode.MCAFE_NOT_AUTHENTICATED == exceptionCode0)) {
                    CafeStateViewModel.launch$default(((ArticleListViewModel)object1), null, new ArticleListViewModel.setBottomTabBarVisible.1(((ArticleListViewModel)object1), false, null), 1, null);
                    CafeInfo cafeInfo0 = ((NestedCafeException)(((Throwable)object0))).getCafeInfo();
                    Board board0 = ((NestedCafeException)(((Throwable)object0))).getBoard();
                    Member member0 = ((NestedCafeException)(((Throwable)object0))).getMember();
                    x0.postValue(ErrorLayoutType.Companion.getNoPermLayout(cafeInfo0, board0, member0, Z0.MCAFE_NOT_AUTHENTICATED));
                    return;
                }
                x0.postValue(exceptionCode0.getErrorLayoutTypeForBoard());
                CafeStateViewModel.launch$default(((ArticleListViewModel)object1), null, new ArticleListViewModel.setBottomTabBarVisible.1(((ArticleListViewModel)object1), !exceptionCode0.isHideTabbarException(), null), 1, null);
                return;
            }
            case 1: {
                ExceptionCode exceptionCode1 = ExceptionCode.getExceptionCode(((Throwable)object0));
                A.checkNotNullExpressionValue(exceptionCode1, "getExceptionCode(...)");
                ErrorLayoutType errorLayoutType0 = exceptionCode1.getErrorLayoutTypeForBoard();
                ((ArticleListViewModel)object1).G.postValue(errorLayoutType0);
                CafeStateViewModel.launch$default(((ArticleListViewModel)object1), null, new ArticleListViewModel.setBottomTabBarVisible.1(((ArticleListViewModel)object1), !exceptionCode1.isHideTabbarException(), null), 1, null);
                return;
            }
            case 2: {
                ((ArticleListViewModel)object1).B.postValue(InitLoadingStatus.Done);
                d d0 = ((ArticleListViewModel)object1).C;
                if(((Throwable)object0) instanceof NestedCafeException && A.areEqual("60073", ((NestedCafeException)(((Throwable)object0))).getInternalResultCode())) {
                    d0.postValue(MoreLoadingStatus.Hide);
                    return;
                }
                d0.postValue(MoreLoadingStatus.Retry);
                return;
            }
            case 3: {
                A.checkNotNull(((Articles)object0));
                ((ArticleListViewModel)object1).d(((Articles)object0));
                return;
            }
            case 4: {
                A.checkNotNull(((Board)object0));
                ((ArticleListViewModel)object1).r.set("BOARD", ((Board)object0));
                ((ArticleListViewModel)object1).e(((Board)object0));
                W.updateCafePageInfo$default(((ArticleListViewModel)object1).t, ((ArticleListViewModel)object1).u, null, 4, null);
                ((ArticleListViewModel)object1).loadInit();
                return;
            }
            case 5: {
                A.checkNotNullParameter(((Articles)object0), "articles");
                ((ArticleListViewModel)object1).G.postValue(null);
                ((ArticleListViewModel)object1).B.postValue(InitLoadingStatus.Done);
                if(((Articles)object0).getArticle() == null) {
                    ((ArticleListViewModel)object1).C.postValue(MoreLoadingStatus.Hide);
                }
                else {
                    List list0 = ((Articles)object0).getArticle();
                    A.checkNotNullExpressionValue(list0, "getArticle(...)");
                    if(list0.isEmpty()) {
                        ((ArticleListViewModel)object1).C.postValue(MoreLoadingStatus.Hide);
                        return;
                    }
                    X x1 = ((ArticleListViewModel)object1).z;
                    C c0 = (C)x1.getValue();
                    if(c0 != null) {
                        List list1 = ((Articles)object0).getArticle();
                        A.checkNotNullExpressionValue(list1, "getArticle(...)");
                        ((ArticleListViewModel)object1).moreBlockMapThenUpdate(list1, c0.getArticles());
                        List list2 = ((Articles)object0).getArticle();
                        A.checkNotNullExpressionValue(list2, "getArticle(...)");
                        c0.getArticles().addAll(list2);
                        x1.postValue(c0);
                        return;
                    }
                }
                return;
            }
            case 6: {
                A.checkNotNull(((Articles)object0));
                ((ArticleListViewModel)object1).d(((Articles)object0));
                ((ArticleListViewModel)object1).F.postValue(((Articles)object0));
                return;
            }
            case 7: {
                A.checkNotNull(((Articles)object0));
                ((ArticleListViewModel)object1).d(((Articles)object0));
                return;
            }
            case 8: {
                Throwable throwable0 = (Throwable)object0;
                ((ArticleListViewModel)object1).H.setValue(a.INSTANCE);
                return;
            }
            default: {
                if(((Boolean)object0).booleanValue()) {
                    ((U7.a)object1).invoke();
                }
            }
        }
    }
}


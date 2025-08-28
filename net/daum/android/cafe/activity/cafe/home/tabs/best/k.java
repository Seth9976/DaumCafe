package net.daum.android.cafe.activity.cafe.home.tabs.best;

import U7.l;
import ac.d;
import androidx.lifecycle.X;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class k implements l {
    public final int b;
    public final m c;

    public k(m m0, int v) {
        this.b = v;
        this.c = m0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Articles)object0), "it");
                this.c.b(((Articles)object0));
                int v = ((Articles)object0).getArticle().size();
                d d0 = this.c.j;
                if(v > 0) {
                    d0.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d0.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                m m1 = this.c;
                m1.i.postValue(InitLoadingStatus.Done);
                m1.j.postValue(MoreLoadingStatus.Hide);
                if(((Throwable)object0) instanceof Exception) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    d d1 = m1.l;
                    if(ExceptionCode.MCAFE_NOT_AUTHENTICATED == exceptionCode0) {
                        d1.postValue(ErrorLayoutType.BOARD_NOT_VALID);
                        return L.INSTANCE;
                    }
                    d1.postValue(exceptionCode0.getErrorLayoutType());
                }
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Articles)object0), "it");
                m m2 = this.c;
                m2.i.postValue(InitLoadingStatus.Done);
                X x0 = m2.g;
                Articles articles1 = (Articles)x0.getValue();
                if(articles1 != null) {
                    List list1 = ((Articles)object0).getArticle();
                    A.checkNotNullExpressionValue(list1, "getArticle(...)");
                    List list2 = articles1.getArticle();
                    A.checkNotNullExpressionValue(list2, "getArticle(...)");
                    m2.moreBlockMapThenUpdate(list1, list2);
                    articles1.setArticle(B.join(articles1.getArticle(), ((Articles)object0).getArticle()));
                    x0.postValue(articles1);
                }
                int v1 = ((Articles)object0).getArticle().size();
                d d2 = m2.j;
                if(v1 > 0) {
                    d2.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d2.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                m m0 = this.c;
                Articles articles0 = (Articles)m0.g.getValue();
                if(articles0 != null) {
                    List list0 = articles0.getArticle();
                    if(list0 != null && !list0.isEmpty() == 1) {
                        m0.i.postValue(InitLoadingStatus.Done);
                        m0.j.postValue(MoreLoadingStatus.Retry);
                    }
                }
                return L.INSTANCE;
            }
        }
    }
}


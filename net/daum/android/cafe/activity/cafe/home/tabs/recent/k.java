package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import U7.l;
import ac.d;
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
                this.c.j.postValue(InitLoadingStatus.Done);
                Object object1 = this.c.h.getValue();
                A.checkNotNull(object1);
                List list0 = ((Articles)object1).getArticle();
                List list1 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list1, "getArticle(...)");
                A.checkNotNull(list0);
                this.c.moreBlockMapThenUpdate(list1, list0);
                ((Articles)object0).setArticle(B.join(list0, ((Articles)object0).getArticle()));
                this.c.h.postValue(((Articles)object0));
                int v = ((Articles)object0).getArticle().size();
                d d1 = this.c.k;
                if(((Articles)object0).getTotalSize() > v) {
                    d1.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d1.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                m m1 = this.c;
                Articles articles0 = (Articles)m1.h.getValue();
                if(articles0 != null) {
                    List list2 = articles0.getArticle();
                    if(list2 != null && !list2.isEmpty() == 1) {
                        m1.j.postValue(InitLoadingStatus.Done);
                        m1.k.postValue(MoreLoadingStatus.Retry);
                    }
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                m m0 = this.c;
                m0.j.postValue(InitLoadingStatus.Done);
                m0.k.postValue(MoreLoadingStatus.Hide);
                if(((Throwable)object0) instanceof Exception) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    d d0 = m0.m;
                    if(ExceptionCode.MCAFE_NOT_AUTHENTICATED == exceptionCode0) {
                        d0.postValue(ErrorLayoutType.BOARD_NOT_VALID);
                        return L.INSTANCE;
                    }
                    d0.postValue(exceptionCode0.getErrorLayoutType());
                }
                return L.INSTANCE;
            }
        }
    }
}


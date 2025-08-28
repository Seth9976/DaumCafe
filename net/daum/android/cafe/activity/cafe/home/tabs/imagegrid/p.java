package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import U7.l;
import ac.d;
import androidx.lifecycle.X;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class p implements l {
    public final int b;
    public final r c;

    public p(r r0, int v) {
        this.b = v;
        this.c = r0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Articles)object0), "it");
                this.c.v.setValue(InitLoadingStatus.Done);
                this.c.x.call();
                this.c.t.setValue(((Articles)object0));
                List list1 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list1, "getArticle(...)");
                this.c.initBlockMap(list1);
                int v = ((Articles)object0).getArticle().size();
                d d1 = this.c.w;
                if(v > 0) {
                    d1.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d1.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                r r1 = this.c;
                r1.v.postValue(InitLoadingStatus.Done);
                r1.w.postValue(MoreLoadingStatus.Hide);
                if(((Throwable)object0) instanceof Exception) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    d d2 = r1.y;
                    if(ExceptionCode.MCAFE_NOT_AUTHENTICATED == exceptionCode0) {
                        d2.postValue(ErrorLayoutType.BOARD_NOT_VALID);
                        return L.INSTANCE;
                    }
                    d2.postValue(exceptionCode0.getErrorLayoutType());
                }
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Articles)object0), "it");
                r r2 = this.c;
                r2.v.postValue(InitLoadingStatus.Done);
                X x0 = r2.t;
                Articles articles1 = (Articles)x0.getValue();
                if(articles1 != null) {
                    List list2 = ((Articles)object0).getArticle();
                    A.checkNotNullExpressionValue(list2, "getArticle(...)");
                    List list3 = articles1.getArticle();
                    A.checkNotNullExpressionValue(list3, "getArticle(...)");
                    r2.moreBlockMapThenUpdate(list2, list3);
                    articles1.setArticle(B.join(articles1.getArticle(), ((Articles)object0).getArticle()));
                    x0.postValue(articles1);
                }
                int v1 = ((Articles)object0).getArticle().size();
                d d3 = r2.w;
                if(v1 > 0) {
                    d3.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d3.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                r r0 = this.c;
                Articles articles0 = (Articles)r0.t.getValue();
                if(articles0 != null) {
                    List list0 = articles0.getArticle();
                    if(list0 != null && !list0.isEmpty() == 1) {
                        r0.v.postValue(InitLoadingStatus.Done);
                        d d0 = r0.w;
                        if(((Throwable)object0) instanceof NestedCafeException && A.areEqual("60093", ((NestedCafeException)(((Throwable)object0))).getInternalResultCode())) {
                            r0.tryEmit(r0.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.cafe_error_code_60093_message, new Object[0]).setTitle(Z0.cafe_error_code_60093_title, new Object[0]), null, null, false, 0, 0, 62, null));
                            d0.postValue(MoreLoadingStatus.Hide);
                            return L.INSTANCE;
                        }
                        d0.postValue(MoreLoadingStatus.Retry);
                    }
                }
                return L.INSTANCE;
            }
        }
    }
}


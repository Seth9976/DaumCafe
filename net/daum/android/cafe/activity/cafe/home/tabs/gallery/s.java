package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import U7.l;
import ac.d;
import androidx.lifecycle.X;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.photogallery.PhotoGallery;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class s implements l {
    public final int b;
    public final u c;

    public s(u u0, int v) {
        this.b = v;
        this.c = u0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((PhotoGallery)object0), "it");
                u u1 = this.c;
                u1.v.postValue(InitLoadingStatus.Done);
                X x0 = u1.t;
                PhotoGallery photoGallery0 = (PhotoGallery)x0.getValue();
                if(photoGallery0 != null) {
                    List list0 = ((PhotoGallery)object0).getGallery();
                    A.checkNotNullExpressionValue(list0, "getGallery(...)");
                    List list1 = i0.flatten(list0);
                    List list2 = photoGallery0.getGallery();
                    A.checkNotNullExpressionValue(list2, "getGallery(...)");
                    u1.moreBlockMapThenUpdate(list1, i0.flatten(list2));
                    photoGallery0.setGallery(B.join(photoGallery0.getGallery(), ((PhotoGallery)object0).getGallery()));
                    x0.postValue(photoGallery0);
                }
                d d1 = u1.w;
                if(((PhotoGallery)object0).getGallery().size() > 0) {
                    d1.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d1.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                u u2 = this.c;
                PhotoGallery photoGallery1 = (PhotoGallery)u2.t.getValue();
                if(photoGallery1 != null) {
                    List list3 = photoGallery1.getGallery();
                    if(list3 != null && !list3.isEmpty() == 1) {
                        u2.v.postValue(InitLoadingStatus.Done);
                        d d2 = u2.w;
                        if(((Throwable)object0) instanceof NestedCafeException && A.areEqual("60093", ((NestedCafeException)(((Throwable)object0))).getInternalResultCode())) {
                            u2.tryEmit(u2.getShowAlertMessageEvent(), new E(OcafeError.Companion.message(Z0.cafe_error_code_60093_message, new Object[0]).setTitle(Z0.cafe_error_code_60093_title, new Object[0]), null, null, false, 0, 0, 62, null));
                            d2.postValue(MoreLoadingStatus.Hide);
                            return L.INSTANCE;
                        }
                        d2.postValue(MoreLoadingStatus.Retry);
                    }
                }
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((PhotoGallery)object0), "it");
                this.c.v.setValue(InitLoadingStatus.Done);
                this.c.x.call();
                this.c.t.setValue(((PhotoGallery)object0));
                List list4 = ((PhotoGallery)object0).getGallery();
                A.checkNotNullExpressionValue(list4, "getGallery(...)");
                List list5 = i0.flatten(list4);
                this.c.initBlockMap(list5);
                d d3 = this.c.w;
                if(((PhotoGallery)object0).getGallery().size() > 0) {
                    d3.postValue(MoreLoadingStatus.HasMoreItem);
                    return L.INSTANCE;
                }
                d3.postValue(MoreLoadingStatus.Hide);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                u u0 = this.c;
                u0.v.postValue(InitLoadingStatus.Done);
                u0.w.postValue(MoreLoadingStatus.Hide);
                if(((Throwable)object0) instanceof Exception) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    d d0 = u0.y;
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


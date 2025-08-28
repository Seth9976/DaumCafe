package net.daum.android.cafe.activity.myfeed.bookmark;

import O7.d;
import U7.p;
import android.os.Parcelable;
import androidx.recyclerview.widget.f1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment$syncViewModel$1", f = "BookmarkFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Landroid/os/Parcelable;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class BookmarkFragment.syncViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public BookmarkFragment.syncViewModel.1(BookmarkFragment bookmarkFragment0, kotlin.coroutines.d d0) {
        BookmarkFragment.this = bookmarkFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new BookmarkFragment.syncViewModel.1(BookmarkFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(Parcelable parcelable0, kotlin.coroutines.d d0) {
        return ((BookmarkFragment.syncViewModel.1)this.create(parcelable0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Parcelable)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Parcelable parcelable0 = (Parcelable)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(parcelable0 != null) {
            f1 f10 = BookmarkFragment.this.getBinding().bookmarksList.getLayoutManager();
            if(f10 != null) {
                f10.onRestoreInstanceState(parcelable0);
            }
        }
        return L.INSTANCE;
    }
}


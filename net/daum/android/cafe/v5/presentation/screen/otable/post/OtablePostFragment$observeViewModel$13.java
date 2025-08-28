package net.daum.android.cafe.v5.presentation.screen.otable.post;

import O7.d;
import U7.p;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.model.Shot;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment$observeViewModel$13", f = "OtablePostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/WebViewPostInfo;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePostFragment.observeViewModel.13 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePostFragment.observeViewModel.13(OtablePostFragment otablePostFragment0, kotlin.coroutines.d d0) {
        OtablePostFragment.this = otablePostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePostFragment.observeViewModel.13(OtablePostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafeAsyncState)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
        return ((OtablePostFragment.observeViewModel.13)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(cafeAsyncState0 instanceof Success) {
            U0 u00 = (U0)((Success)cafeAsyncState0).getData();
            Meta meta0 = new Builder().id(u00.getTableId() + "_" + u00.getPostId()).name(u00.getPostTitle()).author(u00.getWriterNickname()).authorId(u00.getWriterProfileId()).build();
            CafeBaseFragment.pageView$default(OtablePostFragment.this, null, meta0, 1, null);
            c c0 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(u00.getTableId()), u00.getPostId(), null, null, s0.joinToString$default(u00.getShots().all(), ",", null, null, 0, null, new S(0), 30, null), null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFD9FF, null);
            OtablePostFragment.this.viewImpUserAction(c0);
            return L.INSTANCE;
        }
        if(cafeAsyncState0 instanceof Error) {
            Meta meta1 = new Builder().id(OtablePostFragment.access$getViewModel(OtablePostFragment.this).getTableId() + "_" + OtablePostFragment.access$getViewModel(OtablePostFragment.this).getPostId()).build();
            CafeBaseFragment.pageView$default(OtablePostFragment.this, null, meta1, 1, null);
        }
        return L.INSTANCE;
    }

    private static final CharSequence invokeSuspend$lambda$0(Shot shot0) {
        return shot0.getName();
    }
}


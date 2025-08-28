package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import android.content.Intent;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.extension.Y;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$5", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableWriteActivity.observeViewModel.5(OtableWriteActivity otableWriteActivity0, kotlin.coroutines.d d0) {
        OtableWriteActivity.this = otableWriteActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteActivity.observeViewModel.5(OtableWriteActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((w)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(w w0, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.5)this.create(w0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        w w0 = (w)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!(w0 instanceof v)) {
            throw new NoWhenBranchMatchedException();
        }
        Y.toast(Z0.WriteFragment_toast_success);
        Meta meta0 = new Builder().id(((v)w0).getTableId() + "_" + ((v)w0).getPostId()).name(((v)w0).getPostTitle()).build();
        a.pageView$default(OtableWriteActivity.this, null, meta0, 1, null);
        Intent intent0 = new Intent();
        intent0.putExtra("POST_ID", ((v)w0).getPostId());
        intent0.putExtra("TABLE_ID", ((v)w0).getTableId());
        OtableWriteActivity.this.setResult(-1, intent0);
        OtableWriteActivity.this.finish();
        return L.INSTANCE;
    }
}


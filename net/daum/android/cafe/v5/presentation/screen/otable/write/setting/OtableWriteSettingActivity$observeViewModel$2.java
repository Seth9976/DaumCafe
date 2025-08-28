package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import Ib.s;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.util.setting.PhotoSize;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity$observeViewModel$2", f = "OtableWriteSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/util/setting/PhotoSize;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteSettingActivity.observeViewModel.2 extends SuspendLambda implements p {
    final s $binding;
    Object L$0;
    int label;

    public OtableWriteSettingActivity.observeViewModel.2(OtableWriteSettingActivity otableWriteSettingActivity0, s s0, kotlin.coroutines.d d0) {
        OtableWriteSettingActivity.this = otableWriteSettingActivity0;
        this.$binding = s0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteSettingActivity.observeViewModel.2(OtableWriteSettingActivity.this, this.$binding, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((PhotoSize)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(PhotoSize photoSize0, kotlin.coroutines.d d0) {
        return ((OtableWriteSettingActivity.observeViewModel.2)this.create(photoSize0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        PhotoSize photoSize0 = (PhotoSize)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        A.checkNotNullExpressionValue(this.$binding.wsvivPhotoSize, "wsvivPhotoSize");
        OtableWriteSettingActivity.access$setContent(OtableWriteSettingActivity.this, this.$binding.wsvivPhotoSize, photoSize0);
        return L.INSTANCE;
    }
}


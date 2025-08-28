package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import O7.d;
import U7.p;
import android.widget.TextView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$2", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000E\u0010\u0000\u001A\u00020\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.2 extends SuspendLambda implements p {
    final r $binding;
    Object L$0;
    int label;

    public OtableWriteActivity.observeViewModel.2(r r0, OtableWriteActivity otableWriteActivity0, kotlin.coroutines.d d0) {
        this.$binding = r0;
        OtableWriteActivity.this = otableWriteActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteActivity.observeViewModel.2(this.$binding, OtableWriteActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(String s, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.2)this.create(s, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        String s = (String)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        kotlin.r.throwOnFailure(object0);
        TextView textView0 = this.$binding.tvTableName;
        if(s == null) {
            s = OtableWriteActivity.this.getString(Z0.NavigationBar_string_title_otable_write_select);
            A.checkNotNullExpressionValue(s, "getString(...)");
        }
        textView0.setText(s);
        return L.INSTANCE;
    }
}


package net.daum.android.cafe.activity.myhome;

import O7.d;
import U7.l;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.myhome.MyHomeFragment$initViewPager$1$1$1", f = "MyHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyHomeFragment.initViewPager.1.1.1 extends SuspendLambda implements l {
    final ViewPager2 $this_apply;
    int label;

    public MyHomeFragment.initViewPager.1.1.1(ViewPager2 viewPager20, MyHomeFragment myHomeFragment0, kotlin.coroutines.d d0) {
        this.$this_apply = viewPager20;
        MyHomeFragment.this = myHomeFragment0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new MyHomeFragment.initViewPager.1.1.1(this.$this_apply, MyHomeFragment.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((MyHomeFragment.initViewPager.1.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        int v = MyHomeFragment.access$getViewModel(MyHomeFragment.this).getStartTab().ordinal();
        this.$this_apply.setCurrentItem(v, false);
        return L.INSTANCE;
    }
}


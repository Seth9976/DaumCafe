package com.kakao.emoticon.controller;

import O6.b;
import O7.d;
import U6.g;
import U7.p;
import V6.e;
import V6.f;
import V6.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.o0;
import com.kakao.emoticon.KakaoEmoticon;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.controller.EmoticonSectionViewController$reloadEmoticonTabs$1", f = "EmoticonSectionViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonSectionViewController.reloadEmoticonTabs.1 extends SuspendLambda implements p {
    int label;
    private V p$;

    public EmoticonSectionViewController.reloadEmoticonTabs.1(l l0, kotlin.coroutines.d d0) {
        l.this = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonSectionViewController.reloadEmoticonTabs.1(l.this, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonSectionViewController.reloadEmoticonTabs.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f1 f10;
        String s;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!l.access$isDestroy$p(l.this) && l.access$getBinding$p(l.this) != null) {
            l.access$showGuideViewIfNeeded(l.this);
            f f0 = l.access$getTabAdapter$p(l.this).getSelectedItem();
            boolean z = l.access$getTabAdapter$p(l.this).getItemCount() == 0;
            List list0 = l.access$loadTabItems(l.this);
            l.access$getTabAdapter$p(l.this).setItems(list0);
            g g0 = l.access$getEmoticonViewPagerCoordinator$p(l.this);
            if(g0 != null) {
                g0.setItems(list0);
            }
            e e0 = l.access$getTabAdapter$p(l.this);
            if(f0 == null) {
                c c0 = c.getInstance();
                A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
                s = c0.a();
            }
            else {
                s = f0.getItemId();
            }
            e0.setSelectedPosition(s);
            RecyclerView recyclerView0 = null;
            if(z) {
                e e1 = l.access$getTabAdapter$p(l.this);
                b b0 = l.access$getBinding$p(l.this);
                if(b0 == null) {
                    f10 = null;
                }
                else {
                    RecyclerView recyclerView1 = b0.tabRecyclerview;
                    f10 = recyclerView1 == null ? null : recyclerView1.getLayoutManager();
                }
                c c1 = c.getInstance();
                A.checkNotNullExpressionValue(c1, "EmoticonPreference.getInstance()");
                e1.scrollToTabPageIndex(((LinearLayoutManager)f10), c1.a());
            }
            l.access$getTabAdapter$p(l.this).notifyDataSetChanged();
            g g1 = l.access$getEmoticonViewPagerCoordinator$p(l.this);
            if(g1 != null) {
                g1.setCurrentItem(l.access$getTabAdapter$p(l.this).getSelectedPosition());
            }
            if(KakaoEmoticon.isConnectedAccount() && l.access$getTabTouchCallback$p(l.this) == null) {
                b b1 = l.access$getBinding$p(l.this);
                b b2 = l.access$getBinding$p(l.this);
                l.access$setTabTouchCallback$p(l.this, new s((b1 == null ? null : b1.tabRecyclerview), l.access$getTabAdapter$p(l.this), new V6.p(l.access$getMContext$p(l.this), (b2 == null ? null : b2.getRoot()))));
                if(l.access$getItemTouchHelper$p(l.this) == null) {
                    l l0 = l.this;
                    s s1 = l.access$getTabTouchCallback$p(l0);
                    A.checkNotNull(s1);
                    o0 o00 = new o0(s1);
                    b b3 = l.access$getBinding$p(l.this);
                    if(b3 != null) {
                        recyclerView0 = b3.tabRecyclerview;
                    }
                    o00.attachToRecyclerView(recyclerView0);
                    l.access$setItemTouchHelper$p(l0, o00);
                }
            }
            return L.INSTANCE;
        }
        return L.INSTANCE;
    }
}


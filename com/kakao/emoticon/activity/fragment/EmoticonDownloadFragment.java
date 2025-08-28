package com.kakao.emoticon.activity.fragment;

import D6.g;
import O6.e;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.J;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.ui.widget.o;
import com.kakao.emoticon.util.ActionTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001A\u0004\u0018\u00010\u000B2\u0006\u0010\u0006\u001A\u00020\u00052\b\u0010\b\u001A\u0004\u0018\u00010\u00072\b\u0010\n\u001A\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000B2\b\u0010\n\u001A\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001A\u00020\u000F¢\u0006\u0004\b\u0012\u0010\u0004J\u000F\u0010\u0013\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u001B\u0010\u0017\u001A\u00020\u000F2\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\u000F2\u0006\u0010\u001A\u001A\u00020\u0019H\u0016¢\u0006\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/emoticon/activity/fragment/EmoticonDownloadFragment;", "Landroidx/fragment/app/J;", "Lcom/kakao/emoticon/ui/widget/o;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lkotlin/L;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "startRefreshing", "onDestroy", "", "Lcom/kakao/emoticon/net/response/Emoticon;", "items", "addDownloadableEmoticons", "(Ljava/util/List;)V", "", "direction", "onRefresh", "(I)V", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class EmoticonDownloadFragment extends J implements o {
    public g b;
    public List c;
    public boolean d;
    public boolean e;
    public e f;
    public final d g;
    public HashMap h;

    public EmoticonDownloadFragment() {
        super();
        this.c = new ArrayList();
        this.g = new d(this);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this.h;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this.h == null) {
            this.h = new HashMap();
        }
        View view0 = (View)this.h.get(v);
        if(view0 == null) {
            View view1 = this.getView();
            if(view1 == null) {
                return null;
            }
            view0 = view1.findViewById(v);
            this.h.put(v, view0);
        }
        return view0;
    }

    public static final e access$getBinding$p(EmoticonDownloadFragment emoticonDownloadFragment0) {
        e e0 = emoticonDownloadFragment0.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return e0;
    }

    public static final g access$getMAdapter$p(EmoticonDownloadFragment emoticonDownloadFragment0) {
        return emoticonDownloadFragment0.b;
    }

    public static final boolean access$isFirstSync$p(EmoticonDownloadFragment emoticonDownloadFragment0) {
        return emoticonDownloadFragment0.d;
    }

    public static final void access$reloadEmoticonList(EmoticonDownloadFragment emoticonDownloadFragment0) {
        emoticonDownloadFragment0.f();
        l.launch$default(W.CoroutineScope(j0.getMain()), null, null, new EmoticonDownloadFragment.reloadEmoticonList.1(emoticonDownloadFragment0, null), 3, null);
    }

    public static final void access$setBinding$p(EmoticonDownloadFragment emoticonDownloadFragment0, e e0) {
        emoticonDownloadFragment0.f = e0;
    }

    public static final void access$setDestroy$p(EmoticonDownloadFragment emoticonDownloadFragment0, boolean z) {
        emoticonDownloadFragment0.e = z;
    }

    public static final void access$setEmoticonList$p(EmoticonDownloadFragment emoticonDownloadFragment0, List list0) {
        emoticonDownloadFragment0.c = list0;
    }

    public static final void access$setMAdapter$p(EmoticonDownloadFragment emoticonDownloadFragment0, g g0) {
        emoticonDownloadFragment0.b = g0;
    }

    public static final void access$stopRefreshing(EmoticonDownloadFragment emoticonDownloadFragment0) {
        e e0 = emoticonDownloadFragment0.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        e0.swipeLayout.stopRefreshing();
    }

    public final void addDownloadableEmoticons(List list0) {
        A.checkNotNullParameter(list0, "items");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(!((Emoticon)object0).isEventItem() && !this.c.contains(((Emoticon)object0))) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            this.c.add(((Emoticon)object1));
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object2: list0) {
            if(!((Emoticon)object2).isEventItem() && this.c.contains(((Emoticon)object2))) {
                arrayList1.add(object2);
            }
        }
        for(Object object3: arrayList1) {
            ((Emoticon)object3).setShow(false);
        }
        g g0 = this.b;
        if(g0 != null) {
            g0.notifyDataSetChanged();
        }
    }

    public final void f() {
        Iterable iterable0 = EmoticonManager.INSTANCE.getAllEmoticonList();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            Emoticon emoticon0 = (Emoticon)object0;
            if(!emoticon0.isEventItem() || emoticon0.getExpiredAt() <= 0L || emoticon0.getExpiredAt() * 1000L >= System.currentTimeMillis()) {
                arrayList0.add(object0);
            }
        }
        this.c = s0.toMutableList(s0.sortedWith(arrayList0, new a()));
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        e e0 = e.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(e0, "LayoutEmoticonDownloadBi…flater, container, false)");
        this.f = e0;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return e0.getRoot();
    }

    @Override  // androidx.fragment.app.J
    public void onDestroy() {
        this.e = true;
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        e0.rvDownload.removeOnScrollListener(this.g);
        super.onDestroy();
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        super.onDestroyView();
        this._$_clearFindViewByIdCache();
    }

    @Override  // com.kakao.emoticon.ui.widget.o
    public void onRefresh(int v) {
        if(this.d) {
            this.d = false;
        }
        else {
            ActionTracker.pushLog$default("A002", "04", null, 4, null);
        }
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(null) {
            int label;
            private V p$;

            {
                EmoticonDownloadFragment.this = emoticonDownloadFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                A.checkNotNullParameter(d0, "completion");
                kotlin.coroutines.d d1 = new com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment.onRefresh.1(EmoticonDownloadFragment.this, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment.onRefresh.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Q6.a.instance().insertOrUpdate(EmoticonDownloadFragment.this.c);
                EmoticonDownloadFragment.access$reloadEmoticonList(EmoticonDownloadFragment.this);
                c c0 = new c(this);
                EmoticonManager.requestSyncEmoticons$default(EmoticonManager.INSTANCE, c0, null, 2, null);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        e0.swipeLayout.setOnRefreshListener(this);
        e0.swipeLayout.setDragRefresh(true);
        e0.swipeLayout.setDirection(1);
        e0.swipeLayout.setNestedScrollingEnabled(true);
        this.f();
        g g0 = new g();
        g0.setEmoticonList(this.c, EmoticonManager.INSTANCE.getSettingBannerImageUrl());
        g0.setDownloadItemListener(new b(this));
        this.b = g0;
        e e1 = this.f;
        if(e1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        RecyclerView recyclerView0 = e1.rvDownload;
        recyclerView0.setHasFixedSize(true);
        Y0 y00 = recyclerView0.getItemAnimator();
        if(y00 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        }
        ((C1)y00).setSupportsChangeAnimations(false);
        recyclerView0.setLayoutManager(new LinearLayoutManager(recyclerView0.getContext()));
        recyclerView0.setAdapter(this.b);
        recyclerView0.addOnScrollListener(this.g);
    }

    public final void startRefreshing() {
        e e0 = this.f;
        if(e0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        f f0 = new f(this);
        e0.swipeLayout.post(f0);
    }
}


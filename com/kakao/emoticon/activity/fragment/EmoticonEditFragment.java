package com.kakao.emoticon.activity.fragment;

import B6.h;
import D6.k;
import E6.e;
import O6.f;
import Q6.a;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o0;
import com.kakao.emoticon.activity.EmoticonSettingActivity;
import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.util.ActionTracker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000B\u001A\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001A\u00020\u00042\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000B\u0010\fJ!\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\n2\b\u0010\t\u001A\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\r\u0010\u0011\u001A\u00020\u000E¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001A\u00020\u000E¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/emoticon/activity/fragment/EmoticonEditFragment;", "Landroidx/fragment/app/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lkotlin/L;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onBackPressed", "reloadEditList", "Lcom/kakao/emoticon/net/response/Emoticon;", "emoticon", "addDownloadedItem", "(Lcom/kakao/emoticon/net/response/Emoticon;)V", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class EmoticonEditFragment extends J {
    public List b;
    public o0 c;
    public boolean d;
    public boolean e;
    public f f;
    public k g;
    public HashMap h;

    public EmoticonEditFragment() {
        super();
        this.b = new ArrayList();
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

    public static final k access$getAdapter$p(EmoticonEditFragment emoticonEditFragment0) {
        k k0 = emoticonEditFragment0.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        return k0;
    }

    public static final f access$getBinding$p(EmoticonEditFragment emoticonEditFragment0) {
        f f0 = emoticonEditFragment0.f;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return f0;
    }

    public static final void access$hiddenItems(EmoticonEditFragment emoticonEditFragment0) {
        emoticonEditFragment0.e = true;
        k k0 = emoticonEditFragment0.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        Set set0 = k0.getSelectedItems();
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: emoticonEditFragment0.b) {
            Emoticon emoticon0 = (Emoticon)object0;
            if(set0.contains(emoticon0.getId())) {
                emoticon0.setShow(false);
                arrayList1.add(emoticon0);
                a.instance().insertOrUpdate(emoticon0);
            }
            else {
                arrayList0.add(emoticon0);
            }
        }
        k k1 = emoticonEditFragment0.g;
        if(k1 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        k1.clearSelectedItems();
        k k2 = emoticonEditFragment0.g;
        if(k2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        emoticonEditFragment0.b = arrayList0;
        k2.setEmoticonList(arrayList0);
        O o0 = emoticonEditFragment0.getActivity();
        if(o0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.kakao.emoticon.activity.EmoticonSettingActivity");
        }
        EmoticonDownloadFragment emoticonDownloadFragment0 = ((EmoticonSettingActivity)o0).getEmoticonDownloadFragment();
        if(emoticonDownloadFragment0 != null) {
            emoticonDownloadFragment0.addDownloadableEmoticons(arrayList1);
        }
        emoticonEditFragment0.f();
    }

    public static final void access$setAdapter$p(EmoticonEditFragment emoticonEditFragment0, k k0) {
        emoticonEditFragment0.g = k0;
    }

    public static final void access$setBinding$p(EmoticonEditFragment emoticonEditFragment0, f f0) {
        emoticonEditFragment0.f = f0;
    }

    public static final void access$setEmoticonGlobalList$p(EmoticonEditFragment emoticonEditFragment0, List list0) {
        emoticonEditFragment0.b = list0;
    }

    public static final void access$setItemTouchHelper$p(EmoticonEditFragment emoticonEditFragment0, o0 o00) {
        emoticonEditFragment0.c = o00;
    }

    public final void addDownloadedItem(Emoticon emoticon0) {
        A.checkNotNullParameter(emoticon0, "emoticon");
        this.d = true;
        emoticon0.setShow(true);
        if(!this.b.contains(emoticon0)) {
            this.b.add(0, emoticon0);
            k k0 = this.g;
            if(k0 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            k0.notifyDataSetChanged();
        }
    }

    public final void f() {
        k k0 = this.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        Set set0 = k0.getSelectedItems();
        A.checkNotNullExpressionValue(set0, "adapter.selectedItems");
        if(!set0.isEmpty()) {
            f f0 = this.f;
            if(f0 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            Button button0 = f0.btnDelete;
            A.checkNotNullExpressionValue(button0, "binding.btnDelete");
            String s = this.getResources().getString(h.emoticon_delete);
            k k1 = this.g;
            if(k1 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            String s1 = String.format("%s(%d)", Arrays.copyOf(new Object[]{s, k1.getSelectedItems().size()}, 2));
            A.checkNotNullExpressionValue(s1, "java.lang.String.format(format, *args)");
            button0.setText(s1);
            f f1 = this.f;
            if(f1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            A.checkNotNullExpressionValue(f1.btnDelete, "binding.btnDelete");
            f1.btnDelete.setEnabled(true);
            return;
        }
        f f2 = this.f;
        if(f2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        f2.btnDelete.setText(h.emoticon_delete);
        f f3 = this.f;
        if(f3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(f3.btnDelete, "binding.btnDelete");
        f3.btnDelete.setEnabled(false);
    }

    public final void onBackPressed() {
        k k0 = this.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        if(k0.isReOrder() || this.d || this.e) {
            try {
                JSONObject jSONObject0 = new JSONObject();
                k k1 = this.g;
                if(k1 == null) {
                    A.throwUninitializedPropertyAccessException("adapter");
                }
                jSONObject0.put("o", k1.isReOrder());
                jSONObject0.put("d", this.e);
                jSONObject0.put("a", this.d);
                ActionTracker.pushLog("A002", "05", jSONObject0);
            }
            catch(JSONException unused_ex) {
            }
            int v = 0;
            for(Object object0: this.b) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                ((Emoticon)object0).setOrderIndex(v);
                ++v;
            }
            l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p(null) {
                Object L$0;
                int label;
                private V p$;

                {
                    EmoticonEditFragment.this = emoticonEditFragment0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    A.checkNotNullParameter(d0, "completion");
                    d d1 = new com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2(EmoticonEditFragment.this, d0);
                    d1.p$ = (V)object0;
                    return d1;
                }

                @Override  // U7.p
                public final Object invoke(Object object0, Object object1) {
                    return ((com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    V v1;
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            v1 = this.p$;
                            a.instance().insertOrUpdate(EmoticonEditFragment.this.b);
                            this.L$0 = v1;
                            this.label = 1;
                            if(EmoticonManager.INSTANCE.reloadLocalEmoticons(this) == object1) {
                                return object1;
                            }
                            break;
                        }
                        case 1: {
                            v1 = (V)this.L$0;
                            r.throwOnFailure(object0);
                            break;
                        }
                        case 2: {
                            V v0 = (V)this.L$0;
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    EmoticonManager.INSTANCE.setNeedRefreshKeyboard(true);
                    com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2.1 emoticonEditFragment$onBackPressed$2$10 = new p(null) {
                        int label;
                        private V p$;

                        {
                            com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2.this = emoticonEditFragment$onBackPressed$20;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            A.checkNotNullParameter(d0, "completion");
                            d d1 = new com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2.1(com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2.this, d0);
                            d1.p$ = (V)object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public final Object invoke(Object object0, Object object1) {
                            return ((com.kakao.emoticon.activity.fragment.EmoticonEditFragment.onBackPressed.2.1)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            O o0 = EmoticonEditFragment.this.getActivity();
                            if(o0 != null) {
                                o0.finish();
                            }
                            return L.INSTANCE;
                        }
                    };
                    this.L$0 = v1;
                    this.label = 2;
                    return j.withContext(j0.getMain(), emoticonEditFragment$onBackPressed$2$10, this) == object1 ? object1 : L.INSTANCE;
                }
            }, 3, null);
        }
        else {
            O o0 = this.getActivity();
            if(o0 != null) {
                o0.finish();
            }
        }
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        f f0 = f.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(f0, "LayoutEmoticonEditBindin…flater, container, false)");
        this.f = f0;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return f0.getRoot();
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        super.onDestroyView();
        this._$_clearFindViewByIdCache();
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        f f0 = this.f;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        f0.emoticonSetList.setHasFixedSize(true);
        f f1 = this.f;
        if(f1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(f1.emoticonSetList, "binding.emoticonSetList");
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.getContext(), 1, false);
        f1.emoticonSetList.setLayoutManager(linearLayoutManager0);
        this.b = EmoticonManager.INSTANCE.getEmoticonList(true);
        List list0 = this.b;
        this.g = new k(this.getContext(), list0, new g(this));
        f f2 = this.f;
        if(f2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        RecyclerView recyclerView0 = f2.emoticonSetList;
        A.checkNotNullExpressionValue(recyclerView0, "binding.emoticonSetList");
        k k0 = this.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView0.setAdapter(k0);
        k k1 = this.g;
        if(k1 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        o0 o00 = new o0(new e(k1));
        f f3 = this.f;
        if(f3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        o00.attachToRecyclerView(f3.emoticonSetList);
        this.c = o00;
        f f4 = this.f;
        if(f4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        com.kakao.emoticon.activity.fragment.h h0 = new com.kakao.emoticon.activity.fragment.h(this);
        f4.btnDelete.setOnClickListener(h0);
        f f5 = this.f;
        if(f5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(f5.emoticonSetList, "binding.emoticonSetList");
        Q0 q00 = f5.emoticonSetList.getAdapter();
        if(q00 != null) {
            ((k)q00).registerAdapterDataObserver(new i(this));
        }
        k k2 = this.g;
        if(k2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        k2.notifyDataSetChanged();
    }

    public final void reloadEditList() {
        Iterable iterable0 = EmoticonManager.INSTANCE.getEmoticonList(true);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!this.b.contains(((Emoticon)object0))) {
                arrayList0.add(object0);
            }
        }
        int v = 0;
        for(Object object1: arrayList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            this.b.add(v, ((Emoticon)object1));
            ++v;
        }
        k k0 = this.g;
        if(k0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        k0.setEmoticonList(this.b);
        k k1 = this.g;
        if(k1 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        k1.notifyDataSetChanged();
    }
}


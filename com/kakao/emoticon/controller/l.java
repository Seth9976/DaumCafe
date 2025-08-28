package com.kakao.emoticon.controller;

import B6.f;
import O6.b;
import S6.d;
import U6.g;
import V6.a;
import V6.e;
import V6.m;
import V6.s;
import V6.u;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.o0;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.ui.EmoticonSectionView;
import com.kakao.emoticon.ui.GuideView;
import com.kakao.emoticon.ui.widget.EmptyRetryView;
import com.kakao.emoticon.util.ActionTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;

public final class l {
    public d a;
    public String b;
    public String c;
    public final ArrayList d;
    public GuideView e;
    public e f;
    public g g;
    public o0 h;
    public s i;
    public u j;
    public boolean k;
    public boolean l;
    public b m;
    public final com.kakao.emoticon.controller.g n;
    public final i o;
    public final k p;
    public final h q;
    public Context r;
    public S6.b s;

    public l(Context context0, S6.b b0) {
        super();
        this.r = context0;
        this.s = b0;
        this.d = new ArrayList();
        this.f = new e();
        this.n = new com.kakao.emoticon.controller.g(this);
        this.o = new i(this);
        this.p = new k(this);
        this.q = new h(this);
    }

    public final void a() {
        kotlinx.coroutines.l.launch$default(W.CoroutineScope(j0.getMain()), null, null, new EmoticonSectionViewController.reloadEmoticonTabs.1(this, null), 3, null);
    }

    public static final b access$getBinding$p(l l0) {
        return l0.m;
    }

    public static final S6.g access$getEmoticonUpdateListener$p(l l0) {
        return l0.q;
    }

    public static final g access$getEmoticonViewPagerCoordinator$p(l l0) {
        return l0.g;
    }

    public static final GuideView access$getGuideView$p(l l0) {
        return l0.e;
    }

    public static final o0 access$getItemTouchHelper$p(l l0) {
        return l0.h;
    }

    public static final Context access$getMContext$p(l l0) {
        return l0.r;
    }

    public static final e access$getTabAdapter$p(l l0) {
        return l0.f;
    }

    public static final s access$getTabTouchCallback$p(l l0) {
        return l0.i;
    }

    public static final void access$hideEmptyView(l l0) {
        b b0 = l0.m;
        if(b0 != null) {
            EmptyRetryView emptyRetryView0 = b0.empty;
            if(emptyRetryView0 != null) {
                emptyRetryView0.setVisibility(8);
            }
        }
    }

    public static final void access$hideGuideView(l l0, boolean z) {
        GuideView guideView0 = l0.e;
        if(guideView0 != null) {
            guideView0.hideWithAnimation(z);
        }
        b b0 = l0.m;
        if(b0 != null) {
            RecyclerView recyclerView0 = b0.tabRecyclerview;
            if(recyclerView0 != null) {
                recyclerView0.setVisibility(0);
            }
        }
        b b1 = l0.m;
        if(b1 != null) {
            View view0 = b1.vBottomLine;
            if(view0 != null) {
                view0.setVisibility(0);
            }
        }
    }

    public static final boolean access$isDestroy$p(l l0) {
        return l0.k;
    }

    public static final void access$keyboardUpdateIfNeeded(l l0) {
        l0.getClass();
        if(l0.l) {
            EmoticonManager emoticonManager0 = EmoticonManager.INSTANCE;
            if(emoticonManager0.isNeedSyncKeyboard()) {
                emoticonManager0.setNeedSyncKeyboard(false);
                emoticonManager0.setNeedRefreshKeyboard(false);
                EmoticonManager.requestSyncEmoticons$default(emoticonManager0, l0.n, null, 2, null);
                return;
            }
            if(emoticonManager0.isNeedRefreshKeyboard()) {
                emoticonManager0.setNeedRefreshKeyboard(false);
                l0.a();
            }
        }
    }

    public static final List access$loadTabItems(l l0) {
        l0.getClass();
        List list0 = l0.d;
        ((ArrayList)list0).clear();
        List list1 = EmoticonManager.INSTANCE.getEmoticonList(true);
        stringBuilder0.toString();
        for(Object object0: list1) {
            Emoticon emoticon0 = (Emoticon)object0;
            if(emoticon0.showAsExpiredItemView()) {
                ((ArrayList)list0).add(new V6.h(emoticon0, l0.o));
            }
            else {
                ((ArrayList)list0).add(new a(emoticon0, l0.s));
            }
        }
        if(KakaoEmoticon.isEnabledLoginTab() && !KakaoEmoticon.isConnectedAccount()) {
            ((ArrayList)list0).add(new V6.i(l0.a, l0.b, l0.c));
        }
        if(KakaoEmoticon.isConnectedAccount()) {
            ((ArrayList)list0).add(new V6.k());
        }
        if(KakaoEmoticon.isConnectedAccount() && com.kakao.emoticon.util.e.isInstalledApplication(KakaoEmoticon.getApplication(), "com.kakao.talk")) {
            ((ArrayList)list0).add(new m());
        }
        return list0;
    }

    public static final void access$reloadEmoticonTabs(l l0) {
        l0.a();
    }

    public static final void access$setBinding$p(l l0, b b0) {
        l0.m = b0;
    }

    public static final void access$setDestroy$p(l l0, boolean z) {
        l0.k = z;
    }

    public static final void access$setEmoticonViewPagerCoordinator$p(l l0, g g0) {
        l0.g = g0;
    }

    public static final void access$setGuideView$p(l l0, GuideView guideView0) {
        l0.e = guideView0;
    }

    public static final void access$setItemTouchHelper$p(l l0, o0 o00) {
        l0.h = o00;
    }

    public static final void access$setMContext$p(l l0, Context context0) {
        l0.r = context0;
    }

    public static final void access$setTabAdapter$p(l l0, e e0) {
        l0.f = e0;
    }

    public static final void access$setTabTouchCallback$p(l l0, s s0) {
        l0.i = s0;
    }

    public static final void access$showEmptyView(l l0) {
        b b0 = l0.m;
        if(b0 != null) {
            EmptyRetryView emptyRetryView0 = b0.empty;
            if(emptyRetryView0 != null) {
                emptyRetryView0.setVisibility(0);
            }
        }
        b b1 = l0.m;
        if(b1 != null) {
            EmptyRetryView emptyRetryView1 = b1.empty;
            if(emptyRetryView1 != null) {
                emptyRetryView1.setReloadButton();
            }
        }
    }

    public static final void access$showGuideViewIfNeeded(l l0) {
        l0.getClass();
        if(KakaoEmoticon.isEnabledLoginTab() || KakaoEmoticon.isConnectedAccount()) {
            c c0 = c.getInstance();
            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
            if(!c0.c.getBoolean("normal_cp_guide_displayed", false)) {
                b b0 = l0.m;
                if(b0 != null) {
                    RecyclerView recyclerView0 = b0.tabRecyclerview;
                    if(recyclerView0 != null) {
                        recyclerView0.setVisibility(4);
                    }
                }
                b b1 = l0.m;
                if(b1 != null) {
                    View view0 = b1.vBottomLine;
                    if(view0 != null) {
                        view0.setVisibility(4);
                    }
                }
                if(l0.e != null && l0.e.shouldRecreate()) {
                    b b2 = l0.m;
                    if(b2 != null) {
                        EmoticonSectionView emoticonSectionView0 = b2.getRoot();
                        if(emoticonSectionView0 != null) {
                            emoticonSectionView0.removeView(l0.e);
                        }
                    }
                    l0.e = null;
                }
                if(l0.e == null) {
                    View view1 = LayoutInflater.from(l0.r).inflate(f.emoticon_guide_2, null);
                    if(view1 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.kakao.emoticon.ui.GuideView");
                    }
                    l0.e = (GuideView)view1;
                    b b3 = l0.m;
                    if(b3 != null) {
                        EmoticonSectionView emoticonSectionView1 = b3.getRoot();
                        if(emoticonSectionView1 != null) {
                            emoticonSectionView1.addView(l0.e);
                        }
                    }
                    GuideView guideView0 = l0.e;
                    if(guideView0 != null) {
                        guideView0.setVisibility(0);
                    }
                    GuideView guideView1 = l0.e;
                    A.checkNotNull(guideView1);
                    View view2 = guideView1.findViewById(B6.e.start);
                    if(view2 != null) {
                        view2.setOnClickListener(new j(l0));
                    }
                }
            }
        }
    }

    public static final void access$syncEmoticons(l l0) {
        l0.getClass();
        EmoticonManager.requestSyncEmoticons$default(EmoticonManager.INSTANCE, l0.n, null, 2, null);
    }

    public final View getContentView() {
        if(this.m == null) {
            b b0 = b.inflate(LayoutInflater.from(this.r));
            b0.getRoot().setViewEventListener(this.p);
            b0.empty.setViewEventListener(this.p);
            b0.tabRecyclerview.setHasFixedSize(true);
            u u0 = new u(b0.keyboardViewpager);
            b0.tabRecyclerview.addOnItemTouchListener(u0);
            A.checkNotNullExpressionValue(b0.tabRecyclerview, "tabRecyclerview");
            EmoticonSectionViewController.initializeViews..inlined.apply.lambda.1 emoticonSectionViewController$initializeViews$$inlined$apply$lambda$10 = new EmoticonSectionViewController.initializeViews..inlined.apply.lambda.1(u0, this.r);
            b0.tabRecyclerview.setLayoutManager(emoticonSectionViewController$initializeViews$$inlined$apply$lambda$10);
            this.j = u0;
            A.checkNotNullExpressionValue(b0.tabRecyclerview, "tabRecyclerview");
            Y0 y00 = b0.tabRecyclerview.getItemAnimator();
            if(y00 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            }
            ((C1)y00).setSupportsChangeAnimations(false);
            this.f.setHasStableIds(true);
            A.checkNotNullExpressionValue(b0.tabRecyclerview, "tabRecyclerview");
            b0.tabRecyclerview.setAdapter(this.f);
            this.g = new g(this.r, this.s, b0.keyboardViewpager, b0.tabRecyclerview, this.f);
            this.m = b0;
        }
        else {
            EmoticonManager emoticonManager0 = EmoticonManager.INSTANCE;
            if(emoticonManager0.isNeedRefreshKeyboard()) {
                emoticonManager0.setNeedRefreshKeyboard(false);
                this.a();
            }
        }
        b b1 = this.m;
        if(b1 != null) {
            EmoticonSectionView emoticonSectionView0 = b1.getRoot();
            if(emoticonSectionView0 != null) {
                emoticonSectionView0.setVisibility(0);
            }
        }
        b b2 = this.m;
        return b2 != null ? b2.getRoot() : null;
    }

    public final void hideContentView() {
        b b0 = this.m;
        if(b0 != null) {
            EmoticonSectionView emoticonSectionView0 = b0.getRoot();
            if(emoticonSectionView0 != null) {
                emoticonSectionView0.setVisibility(4);
            }
        }
    }

    public final void onConfigurationChanged() {
        u u0 = this.j;
        if(u0 != null) {
            u0.reset();
        }
        if(this.m != null) {
            g g0 = this.g;
            if(g0 != null) {
                g0.onConfigurationChanged();
            }
        }
    }

    public final void onDestroy() {
        this.k = true;
        EmoticonManager.INSTANCE.setEmoticonUpdateListener(null);
        EmoticonManager.INSTANCE.removeSessionListener();
        this.r = null;
        this.s = null;
        b b0 = this.m;
        if(b0 != null) {
            EmoticonSectionView emoticonSectionView0 = b0.getRoot();
            if(emoticonSectionView0 != null) {
                emoticonSectionView0.removeAllViews();
            }
        }
        V6.f f0 = this.f.getSelectedItem();
        if(f0 != null) {
            c c0 = c.getInstance();
            A.checkNotNullExpressionValue(c0, "EmoticonPreference.getInstance()");
            String s = f0.getItemId();
            if(s == null) {
                c0.getClass();
            }
            else if(!s.equals(c0.b)) {
                c0.b = s;
                SharedPreferences.Editor sharedPreferences$Editor0 = c0.c.edit();
                sharedPreferences$Editor0.putString("tab_index", s);
                sharedPreferences$Editor0.apply();
            }
        }
        this.f.release();
        ActionTracker.INSTANCE.sendLog();
    }

    public final void onViewAppear() {
        if(!this.l) {
            this.l = true;
            EmoticonManager.INSTANCE.init(this.n);
        }
    }

    public final void setLoginClickListener(d d0) {
        this.a = d0;
    }

    public final void setLoginText(String s, String s1) {
        this.b = s;
        this.c = s1;
    }
}


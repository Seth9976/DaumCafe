package com.kakao.emoticon.ui.widget;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.O;
import androidx.fragment.app.v;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.controller.e;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.EmoticonApiLauncher;
import com.kakao.emoticon.net.response.EmoticonInfo;
import com.kakao.emoticon.net.response.ItemSubType;
import com.kakao.emoticon.util.ActionTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001A2\u00020\u00012\u00020\u0002:\u0001\u001BB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001A\u00020\u00072\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0010\u001A\u0004\u0018\u00010\u000F2\u0006\u0010\f\u001A\u00020\u000B2\b\u0010\u000E\u001A\u0004\u0018\u00010\r2\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001A\u00020\u00072\u0006\u0010\u0013\u001A\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u0017\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001C"}, d2 = {"Lcom/kakao/emoticon/ui/widget/j;", "Landroidx/fragment/app/v;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "dismiss", "v", "onClick", "(Landroid/view/View;)V", "Companion", "com/kakao/emoticon/ui/widget/d", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class j extends v implements View.OnClickListener {
    public static final d Companion;
    public EmoticonViewParam b;
    public EmoticonInfo c;
    public int d;
    public boolean e;
    public final ArrayList f;
    public int g;
    public boolean h;
    public int i;
    public O6.d j;
    public final Handler k;
    public HashMap l;

    static {
        j.Companion = new d(null);
    }

    public j() {
        super();
        this.f = new ArrayList();
        this.h = true;
        this.k = new Handler(new i(this));
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this.l;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this.l == null) {
            this.l = new HashMap();
        }
        View view0 = (View)this.l.get(v);
        if(view0 == null) {
            View view1 = this.getView();
            if(view1 == null) {
                return null;
            }
            view0 = view1.findViewById(v);
            this.l.put(v, view0);
        }
        return view0;
    }

    public static final O6.d access$getBinding$p(j j0) {
        O6.d d0 = j0.j;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return d0;
    }

    public static final int access$getCountedLoop$p(j j0) {
        return j0.i;
    }

    public static final int access$getCurrentPlayIdx$p(j j0) {
        return j0.d;
    }

    public static final EmoticonInfo access$getEmoticonInfoItem$p(j j0) {
        return j0.c;
    }

    public static final List access$getEmoticonPlayList$p(j j0) {
        return j0.f;
    }

    public static final EmoticonViewParam access$getEmoticonViewParam$p(j j0) {
        return j0.b;
    }

    public static final int access$getTotalDurationTime$p(j j0) {
        return j0.g;
    }

    public static final boolean access$isFirstLoop$p(j j0) {
        return j0.h;
    }

    public static final boolean access$isMoreBtnOn$p(j j0) {
        return j0.e;
    }

    public static final void access$onMoreBtn(j j0) {
        j0.h();
    }

    public static final void access$removeAndPlayMessage(j j0) {
        j0.k.removeMessages(0);
        j0.k.sendEmptyMessageDelayed(0, 500L);
    }

    public static final void access$setBinding$p(j j0, O6.d d0) {
        j0.j = d0;
    }

    public static final void access$setCountedLoop$p(j j0, int v) {
        j0.i = v;
    }

    public static final void access$setCurrentPlayIdx$p(j j0, int v) {
        j0.d = v;
    }

    public static final void access$setEmoticonInfo(j j0) {
        if(j0.j == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        O6.d d0 = j0.j;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(d0.tvEmoticonTitle, "binding.tvEmoticonTitle");
        d0.tvEmoticonTitle.setText((j0.c == null ? null : j0.c.getTitle()));
        O6.d d1 = j0.j;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(d1.tvEmoticonArtist, "binding.tvEmoticonArtist");
        d1.tvEmoticonArtist.setText((j0.c == null ? null : j0.c.getEditorName()));
        ArrayList arrayList0 = j0.f;
        EmoticonViewParam emoticonViewParam0 = j0.b;
        A.checkNotNull(emoticonViewParam0);
        arrayList0.add(j0.g(emoticonViewParam0.getResourceId()));
        EmoticonInfo emoticonInfo0 = j0.c;
        A.checkNotNull(emoticonInfo0);
        int v = emoticonInfo0.getCount();
        int v1 = 1;
        if(1 <= v) {
            while(true) {
                EmoticonViewParam emoticonViewParam1 = j0.b;
                A.checkNotNull(emoticonViewParam1);
                if(v1 != emoticonViewParam1.getResourceId()) {
                    EmoticonViewParam emoticonViewParam2 = j0.g(v1);
                    arrayList0.add(emoticonViewParam2);
                    A.checkNotNull(emoticonViewParam2);
                    e.INSTANCE.downloadEmoticon(emoticonViewParam2, null);
                    if(arrayList0.size() != 5) {
                        goto label_29;
                    }
                    break;
                }
            label_29:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
        j0.i();
    }

    public static final void access$setEmoticonInfoItem$p(j j0, EmoticonInfo emoticonInfo0) {
        j0.c = emoticonInfo0;
    }

    public static final void access$setEmoticonViewParam$p(j j0, EmoticonViewParam emoticonViewParam0) {
        j0.b = emoticonViewParam0;
    }

    public static final void access$setFirstLoop$p(j j0, boolean z) {
        j0.h = z;
    }

    public static final void access$setMoreBtnOn$p(j j0, boolean z) {
        j0.e = z;
    }

    public static final void access$setTotalDurationTime$p(j j0, int v) {
        j0.g = v;
    }

    public static final void access$stopEmoticon(j j0) {
        j0.i = 0;
        j0.g = 0;
        j0.h = true;
        j0.d = 0;
        ArrayList arrayList0 = j0.f;
        if((j0.c == null ? null : j0.c.getItemSubType()) == ItemSubType.STICKER) {
            O6.d d0 = j0.j;
            if(d0 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            EmoticonViewParam emoticonViewParam0 = (EmoticonViewParam)arrayList0.get(0);
            d0.emoticonView.loadEmoticon(emoticonViewParam0, null);
        }
        else {
            O6.d d1 = j0.j;
            if(d1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            EmoticonViewParam emoticonViewParam1 = (EmoticonViewParam)arrayList0.get(0);
            d1.emoticonView.loadThumbnail(emoticonViewParam1, null);
        }
        O6.d d2 = j0.j;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(d2.btnPlaybtn, "binding.btnPlaybtn");
        d2.btnPlaybtn.setVisibility(0);
    }

    @Override  // androidx.fragment.app.v
    public void dismiss() {
        this.k.removeMessages(0);
        super.dismiss();
    }

    public final EmoticonViewParam g(int v) {
        try {
            EmoticonViewParam emoticonViewParam0 = this.b;
            if(emoticonViewParam0 != null) {
                JSONObject jSONObject0 = new JSONObject();
                jSONObject0.put("item_id", emoticonViewParam0.getEmoticonId());
                jSONObject0.put("item_sub_type", emoticonViewParam0.getEmoticonType().getType());
                jSONObject0.put("item_ver", emoticonViewParam0.getEmoticonVersion());
                jSONObject0.put("resource_id", v);
                return EmoticonViewParam.get(jSONObject0.toString());
            }
        }
        catch(Exception unused_ex) {
        }
        return null;
    }

    public static final v getInstance(EmoticonViewParam emoticonViewParam0) {
        return j.Companion.getInstance(emoticonViewParam0);
    }

    public final void h() {
        this.e = true;
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(300L);
        AnimatorSet animatorSet0 = new AnimatorSet();
        valueAnimator0.addUpdateListener(new f(this));
        animatorSet0.play(valueAnimator0);
        animatorSet0.start();
    }

    public final void i() {
        this.h = true;
        this.i = 0;
        O6.d d0 = this.j;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        EmoticonViewParam emoticonViewParam0 = (EmoticonViewParam)this.f.get(0);
        ItemSubType itemSubType0 = null;
        d0.emoticonView.loadEmoticon(emoticonViewParam0, null);
        O6.d d1 = this.j;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(d1.btnPlaybtn, "binding.btnPlaybtn");
        d1.btnPlaybtn.setVisibility(8);
        EmoticonInfo emoticonInfo0 = this.c;
        if(emoticonInfo0 != null) {
            itemSubType0 = emoticonInfo0.getItemSubType();
        }
        if(itemSubType0 == ItemSubType.STICKER) {
            this.k.removeMessages(0);
            this.k.sendEmptyMessageDelayed(0, 500L);
            return;
        }
        O6.d d2 = this.j;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        h h0 = new h(this);
        d2.emoticonView.setOnIndexChangeListener(h0);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        O6.d d0 = this.j;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        if(A.areEqual(view0, d0.root)) {
            this.dismiss();
            return;
        }
        O6.d d1 = this.j;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        String s = null;
        if(!A.areEqual(view0, d1.tvEmoticonMore)) {
            O6.d d2 = this.j;
            if(d2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            if(!A.areEqual(view0, d2.tvEmoticonMoreOver)) {
                O6.d d3 = this.j;
                if(d3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                if(A.areEqual(view0, d3.rlShare)) {
                    ActionTracker.pushLog$default("A003", "04", null, 4, null);
                    if(this.c != null && !TextUtils.isEmpty(this.c.getStoreUrl())) {
                        Context context0 = view0.getContext();
                        EmoticonInfo emoticonInfo0 = this.c;
                        if(emoticonInfo0 != null) {
                            s = emoticonInfo0.getStoreUrl();
                        }
                        com.kakao.emoticon.util.e.shareItemUrl(context0, s + "?referer=sdk_longtap_share");
                        return;
                    }
                }
                else {
                    O6.d d4 = this.j;
                    if(d4 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    if(A.areEqual(view0, d4.btnPlaybtn) && this.c != null) {
                        ActionTracker.pushLog$default("A003", "05", null, 4, null);
                        this.i();
                    }
                }
                return;
            }
        }
        ActionTracker.pushLog$default("A003", "03", null, 4, null);
        String s1 = this.b == null ? null : this.b.getEmoticonId();
        Application application0 = KakaoEmoticon.getApplication();
        if(application0 != null) {
            s = application0.getPackageName();
        }
        com.kakao.emoticon.util.e.goToEmoticonStoreAndShowItem(s1, s, "longtap");
        this.dismiss();
    }

    @Override  // androidx.fragment.app.J
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        ViewGroup viewGroup0 = (ViewGroup)this.getView();
        if(viewGroup0 != null) {
            viewGroup0.removeAllViewsInLayout();
        }
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity()");
        LayoutInflater layoutInflater0 = o0.getLayoutInflater();
        A.checkNotNullExpressionValue(layoutInflater0, "requireActivity().layoutInflater");
        View view0 = this.onCreateView(layoutInflater0, viewGroup0, null);
        A.checkNotNull(viewGroup0);
        viewGroup0.addView(view0);
    }

    @Override  // androidx.fragment.app.v
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setStyle(2, B6.i.EmoticonPreview_Dialog);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        this.k.removeMessages(0);
        this.g = 0;
        this.d = 0;
        O6.d d0 = O6.d.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(d0, "LayoutDialogEmoticonPrev…flater, container, false)");
        this.j = d0;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d0.root.setOnClickListener(this);
        O6.d d1 = this.j;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d1.tvEmoticonMore.setOnClickListener(this);
        O6.d d2 = this.j;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d2.tvEmoticonMoreOver.setOnClickListener(this);
        O6.d d3 = this.j;
        if(d3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d3.rlShare.setOnClickListener(this);
        O6.d d4 = this.j;
        if(d4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d4.emoticonView.setOnTouchListener(com.kakao.emoticon.ui.widget.e.INSTANCE);
        O6.d d5 = this.j;
        if(d5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        d5.btnPlaybtn.setOnClickListener(this);
        Bundle bundle1 = this.getArguments();
        this.b = bundle1 == null ? null : ((EmoticonViewParam)bundle1.getParcelable("emoticon_item"));
        if(this.e) {
            this.h();
        }
        EmoticonViewParam emoticonViewParam0 = this.b;
        if(emoticonViewParam0 != null) {
            String s = emoticonViewParam0.getEmoticonId();
            if(s != null) {
                EmoticonInfoDialogFragment.requestItemDetailInfo.1.1 emoticonInfoDialogFragment$requestItemDetailInfo$1$10 = new EmoticonInfoDialogFragment.requestItemDetailInfo.1.1(s, null);
                EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.1 emoticonInfoDialogFragment$requestItemDetailInfo$$inlined$let$lambda$10 = new EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.1(null, this);
                EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2 emoticonInfoDialogFragment$requestItemDetailInfo$$inlined$let$lambda$20 = new EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2(null, this);
                EmoticonApiLauncher.launchMain$default(EmoticonApiLauncher.INSTANCE, emoticonInfoDialogFragment$requestItemDetailInfo$1$10, emoticonInfoDialogFragment$requestItemDetailInfo$$inlined$let$lambda$10, emoticonInfoDialogFragment$requestItemDetailInfo$$inlined$let$lambda$20, null, 8, null);
            }
        }
        O6.d d6 = this.j;
        if(d6 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return d6.root;
    }

    @Override  // androidx.fragment.app.v
    public void onDestroyView() {
        super.onDestroyView();
        this._$_clearFindViewByIdCache();
    }

    @Override  // androidx.fragment.app.v
    public void onStart() {
        super.onStart();
        Dialog dialog0 = this.getDialog();
        if(dialog0 != null) {
            Window window0 = dialog0.getWindow();
            A.checkNotNull(window0);
            window0.setLayout(-1, -1);
        }
    }
}


package com.kakao.emoticon.activity;

import B6.e;
import C6.b;
import C6.c;
import O6.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.A0;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.activity.fragment.EmoticonDownloadFragment;
import com.kakao.emoticon.activity.fragment.EmoticonEditFragment;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\f\u001A\u0004\u0018\u00010\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000E¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\n\u0010\u000BR(\u0010\u0012\u001A\u0004\u0018\u00010\r2\b\u0010\u0007\u001A\u0004\u0018\u00010\r8\u0006@BX\u0086\u000E¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/kakao/emoticon/activity/EmoticonSettingActivity;", "Ll/w;", "<init>", "()V", "Lkotlin/L;", "onBackPressed", "Lcom/kakao/emoticon/activity/fragment/EmoticonEditFragment;", "<set-?>", "m", "Lcom/kakao/emoticon/activity/fragment/EmoticonEditFragment;", "getEmoticonEditFragment", "()Lcom/kakao/emoticon/activity/fragment/EmoticonEditFragment;", "emoticonEditFragment", "Lcom/kakao/emoticon/activity/fragment/EmoticonDownloadFragment;", "n", "Lcom/kakao/emoticon/activity/fragment/EmoticonDownloadFragment;", "getEmoticonDownloadFragment", "()Lcom/kakao/emoticon/activity/fragment/EmoticonDownloadFragment;", "emoticonDownloadFragment", "C6/a", "kakaoemoticon-sdk-lib_release"}, k = 1, mv = {1, 4, 0})
public final class EmoticonSettingActivity extends w {
    public EmoticonEditFragment m;
    public EmoticonDownloadFragment n;
    public boolean o;
    public a p;
    public final c q;
    public HashMap r;

    public EmoticonSettingActivity() {
        super();
        this.o = true;
        this.q = new c(this);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this.r;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public View _$_findCachedViewById(int v) {
        if(this.r == null) {
            this.r = new HashMap();
        }
        View view0 = (View)this.r.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this.r.put(v, view0);
        }
        return view0;
    }

    public static final a access$getBinding$p(EmoticonSettingActivity emoticonSettingActivity0) {
        a a0 = emoticonSettingActivity0.p;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        return a0;
    }

    public static final EmoticonDownloadFragment access$getEmoticonDownloadFragment$p(EmoticonSettingActivity emoticonSettingActivity0) {
        return emoticonSettingActivity0.n;
    }

    public static final EmoticonEditFragment access$getEmoticonEditFragment$p(EmoticonSettingActivity emoticonSettingActivity0) {
        return emoticonSettingActivity0.m;
    }

    public static final View.OnClickListener access$getTabOnClickListener$p(EmoticonSettingActivity emoticonSettingActivity0) {
        return emoticonSettingActivity0.q;
    }

    public static final void access$setBinding$p(EmoticonSettingActivity emoticonSettingActivity0, a a0) {
        emoticonSettingActivity0.p = a0;
    }

    public static final void access$setEmoticonDownloadFragment$p(EmoticonSettingActivity emoticonSettingActivity0, EmoticonDownloadFragment emoticonDownloadFragment0) {
        emoticonSettingActivity0.n = emoticonDownloadFragment0;
    }

    public static final void access$setEmoticonEditFragment$p(EmoticonSettingActivity emoticonSettingActivity0, EmoticonEditFragment emoticonEditFragment0) {
        emoticonSettingActivity0.m = emoticonEditFragment0;
    }

    public static final void access$startDownloadRefreshing(EmoticonSettingActivity emoticonSettingActivity0) {
        if(emoticonSettingActivity0.o) {
            emoticonSettingActivity0.o = false;
            if(emoticonSettingActivity0.isFinishing() || emoticonSettingActivity0.n != null) {
                EmoticonDownloadFragment emoticonDownloadFragment0 = emoticonSettingActivity0.n;
                if(emoticonDownloadFragment0 != null) {
                    emoticonDownloadFragment0.startRefreshing();
                }
            }
        }
    }

    public final EmoticonDownloadFragment getEmoticonDownloadFragment() {
        return this.n;
    }

    public final EmoticonEditFragment getEmoticonEditFragment() {
        return this.m;
    }

    @Override  // androidx.activity.ComponentActivity
    public void onBackPressed() {
        EmoticonEditFragment emoticonEditFragment0 = this.m;
        if(emoticonEditFragment0 != null) {
            emoticonEditFragment0.onBackPressed();
        }
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        a a0 = a.inflate(LayoutInflater.from(this));
        A.checkNotNullExpressionValue(a0, "ActivityKakaoEmoticonSet…ayoutInflater.from(this))");
        this.p = a0;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        this.setContentView(a0.getRoot());
        a a1 = this.p;
        if(a1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        A.checkNotNullExpressionValue(a1.container, "binding.container");
        A0 a00 = this.getSupportFragmentManager();
        A.checkNotNullExpressionValue(a00, "supportFragmentManager");
        C6.a a2 = new C6.a(this, a00);
        a1.container.setAdapter(a2);
        a a3 = this.p;
        if(a3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        b b0 = new b(this);
        a3.container.addOnPageChangeListener(b0);
        a a4 = this.p;
        if(a4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        c c0 = this.q;
        a4.radioEdit.setOnClickListener(c0);
        a a5 = this.p;
        if(a5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        a5.radioDownload.setOnClickListener(c0);
        this.findViewById(e.rl_back).setOnClickListener(c0);
        this.findViewById(e.rl_go_store).setOnClickListener(c0);
        if(!com.kakao.emoticon.util.e.isInstalledApplication(KakaoEmoticon.getApplication(), "com.kakao.talk")) {
            View view0 = this.findViewById(e.rl_go_store);
            A.checkNotNullExpressionValue(view0, "findViewById<View>(R.id.rl_go_store)");
            view0.setVisibility(8);
        }
    }
}


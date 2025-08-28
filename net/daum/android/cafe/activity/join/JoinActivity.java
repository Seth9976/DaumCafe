package net.daum.android.cafe.activity.join;

import Hb.l;
import Kd.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.fragment.app.Q0;
import fa.b;
import fa.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.photo.m;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.join.Join;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import v7.N;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001A\u00020\u0015H\u0002J\b\u0010\u0019\u001A\u00020\u0015H\u0002J\b\u0010\u001A\u001A\u00020\u0015H\u0002J\u000E\u0010\u001B\u001A\u00020\u00152\u0006\u0010\u001C\u001A\u00020\u0005J>\u0010\u001D\u001A\u00020\u00152\u0006\u0010\u001E\u001A\u00020\u00052\u0006\u0010\u001F\u001A\u00020\u00052\u0006\u0010 \u001A\u00020\u00052\u0006\u0010\u0007\u001A\u00020\u00052\u0006\u0010!\u001A\u00020\u00052\u0006\u0010\"\u001A\u00020\u00052\u0006\u0010#\u001A\u00020\u0005J\u0010\u0010$\u001A\u00020\u00152\u0006\u0010%\u001A\u00020&H\u0002J\u0010\u0010\'\u001A\u00020\u00152\u0006\u0010%\u001A\u00020&H\u0002J\u0010\u0010(\u001A\u00020\u00152\b\u0010%\u001A\u0004\u0018\u00010&J\u0010\u0010)\u001A\u00020\u00152\u0006\u0010*\u001A\u00020+H\u0002J\u0010\u0010,\u001A\u00020\u00152\u0006\u0010%\u001A\u00020&H\u0002J\u0010\u0010-\u001A\u00020\u00152\u0006\u0010.\u001A\u00020/H\u0002J\u0006\u00100\u001A\u00020\u0015J\"\u00101\u001A\u00020\u00152\u0006\u00102\u001A\u0002032\u0006\u00104\u001A\u0002032\b\u00105\u001A\u0004\u0018\u000106H\u0014J\u0010\u00107\u001A\u00020\u00152\u0006\u00108\u001A\u00020\u0005H\u0002J\b\u00109\u001A\u00020\u0015H\u0014J\b\u0010:\u001A\u00020\u0015H\u0016J\b\u0010;\u001A\u00020\u0015H\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0007\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0005@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u001E\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0006\u001A\u00020\n@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/activity/join/JoinActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "grpCode", "", "value", "joinQuizAnswer", "getJoinQuizAnswer", "()Ljava/lang/String;", "Lnet/daum/android/cafe/activity/join/mediator/JoinMediator;", "mediator", "getMediator", "()Lnet/daum/android/cafe/activity/join/mediator/JoinMediator;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "retrofitManager", "Lnet/daum/android/cafe/external/retrofit/RetrofitManager;", "joinApi", "Lnet/daum/android/cafe/dao/JoinApi;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "initCafeLayoutNavigation", "loadJoinForm", "submitJoinQuizAnswer", "answer", "submitJoinForm", "nickname", "mailrcvyn", "profileimg", "answer1", "answer2", "answer3", "showJoinMessageDialogAndFinish", "join", "Lnet/daum/android/cafe/model/join/Join;", "selectFragment", "joinFormFragment", "joinErrorFragment", "requestResult", "Lnet/daum/android/cafe/model/RequestResult;", "joinQuizFragment", "replaceFragment", "fragment", "Landroidx/fragment/app/Fragment;", "startJoinProfilePhotoActivity", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "handleGetPhotoResult", "uri", "onResume", "finish", "hideSoftKeyboard", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinActivity extends a {
    public static final int $stable;
    public static final b Companion;
    public String r;
    public String s;
    public final ga.a t;
    public c u;
    public final RetrofitManager v;
    public final l w;

    static {
        JoinActivity.Companion = new b(null);
        JoinActivity.$stable = 8;
    }

    public JoinActivity() {
        super();
        this.s = "";
        ga.a a0 = ga.a.getInstance();
        A.checkNotNullExpressionValue(a0, "getInstance(...)");
        this.t = a0;
        this.v = new RetrofitManager();
        this.w = v.getJoinApi();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        if(this.getCurrentFocus() != null) {
            View view0 = this.getCurrentFocus();
            A.checkNotNull(view0);
            if(view0.getApplicationWindowToken() != null) {
                Object object0 = this.getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                View view1 = this.getCurrentFocus();
                A.checkNotNull(view1);
                ((InputMethodManager)object0).hideSoftInputFromWindow(view1.getApplicationWindowToken(), 0);
            }
        }
        super.finish();
    }

    public final String getJoinQuizAnswer() {
        return this.s;
    }

    public final ga.a getMediator() {
        return this.t;
    }

    public final void h() {
        c c0 = this.u;
        A.checkNotNull(c0);
        c0.show();
        String s = this.r;
        A.checkNotNull(s);
        N n0 = this.w.joinForm(s);
        fa.a a0 = new fa.a(this, 4);
        fa.a a1 = new fa.a(this, 5);
        this.v.subscribe(n0, a0, a1);
    }

    public final void i(CafeBaseFragment cafeBaseFragment0) {
        if(this.isFinishing()) {
            return;
        }
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
        q00.replace(T0.cafe_layout_content, cafeBaseFragment0);
        q00.commitAllowingStateLoss();
    }

    public final void joinFormFragment(Join join0) {
        e e0 = e.newInstance(join0);
        A.checkNotNullExpressionValue(e0, "newInstance(...)");
        this.i(e0);
    }

    public static final Intent newIntent(Context context0, String s) {
        return JoinActivity.Companion.newIntent(context0, s);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            if(v == RequestCode.GET_PHOTO.getCode()) {
                try {
                    A.checkNotNull(intent0);
                    ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
                    A.checkNotNull(arrayList0);
                    String s = (String)arrayList0.get(0);
                    this.t.onUpdateImage(s);
                }
                catch(Exception unused_ex) {
                    Toast.makeText(this, Z0.ResizePhotoException_attach_fail, 0).show();
                }
                return;
            }
            if(v == RequestCode.JOIN_ACTIVITY_CHECK_REALNAME.getCode()) {
                this.h();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_join);
        this.r = this.getIntent().getStringExtra("GRPCODE");
        c c0 = c.Companion.getInstance(this);
        this.u = c0;
        A.checkNotNull(c0);
        c0.afterSetContentView();
        View view0 = this.findViewById(T0.cafe_layout);
        A.checkNotNull(view0, "null cannot be cast to non-null type net.daum.android.cafe.widget.cafelayout.CafeLayout");
        ((CafeLayout)view0).setOnClickNavigationBarMenuListener(new Bb.c(this, 8));
        this.h();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            this.n = false;
            Map map0 = new net.daum.android.cafe.external.tiara.c((this.r == null ? "" : this.r), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFE, null).toMap();
            t.pageViewWithQuery$default(Section.cafe, Page.cafe_join, map0, null, 8, null);
        }
    }

    public final void startJoinProfilePhotoActivity() {
        m m0 = m.Companion.builder().cropRatio(0.0f);
        String s = this.r;
        A.checkNotNull(s);
        m0.needUpload(s, UploadContentType.JOIN_PROFILE, "userProfileJoin").startActivity(this, RequestCode.GET_PHOTO.getCode());
    }

    public final void submitJoinForm(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "nickname");
        A.checkNotNullParameter(s1, "mailrcvyn");
        A.checkNotNullParameter(s2, "profileimg");
        A.checkNotNullParameter(s3, "joinQuizAnswer");
        A.checkNotNullParameter(s4, "answer1");
        A.checkNotNullParameter(s5, "answer2");
        A.checkNotNullParameter(s6, "answer3");
        c c0 = this.u;
        A.checkNotNull(c0);
        c0.show();
        HashMap hashMap0 = new HashMap();
        hashMap0.put("nickname", s);
        hashMap0.put("mailrcvyn", s1);
        hashMap0.put("profileimg", s2);
        hashMap0.put("joinQuizAnswer", s3);
        hashMap0.put("answer1", s4);
        hashMap0.put("answer2", s5);
        hashMap0.put("answer3", s6);
        String s7 = this.r;
        A.checkNotNull(s7);
        N n0 = this.w.joinSubmit(s7, hashMap0);
        fa.a a0 = new fa.a(this, 2);
        fa.a a1 = new fa.a(this, 3);
        this.v.subscribe(n0, a0, a1);
    }

    public final void submitJoinQuizAnswer(String s) {
        A.checkNotNullParameter(s, "answer");
        this.s = s;
        c c0 = this.u;
        A.checkNotNull(c0);
        c0.show();
        String s1 = this.r;
        A.checkNotNull(s1);
        N n0 = this.w.joinQuizAnswer(s1, this.s);
        fa.a a0 = new fa.a(this, 0);
        fa.a a1 = new fa.a(this, 1);
        this.v.subscribe(n0, a0, a1);
    }
}


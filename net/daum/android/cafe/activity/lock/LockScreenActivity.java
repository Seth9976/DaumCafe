package net.daum.android.cafe.activity.lock;

import Bb.h;
import E9.f;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import ia.a;
import ia.b;
import ia.c;
import ia.d;
import ia.e;
import ia.g;
import ia.o;
import ia.q;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.favorite.FavoriteActionInfo.Cafe;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;
import v7.N;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FH\u0014J\b\u0010 \u001A\u00020\u001DH\u0002J\b\u0010!\u001A\u00020\u001DH\u0002J\b\u0010\"\u001A\u00020\u001DH\u0002J\b\u0010#\u001A\u00020\u001DH\u0002J\u0010\u0010$\u001A\u00020\u001D2\u0006\u0010%\u001A\u00020\nH\u0002J\u0012\u0010&\u001A\u00020\u001D2\b\u0010\'\u001A\u0004\u0018\u00010\nH\u0002J\u0012\u0010(\u001A\u00020\u001D2\b\u0010\'\u001A\u0004\u0018\u00010\nH\u0002J\u0012\u0010)\u001A\u00020\u001D2\b\u0010\'\u001A\u0004\u0018\u00010\nH\u0002J\u001C\u0010*\u001A\u00020\u001D2\b\u0010+\u001A\u0004\u0018\u00010\n2\b\u0010,\u001A\u0004\u0018\u00010\nH\u0002J\u0018\u0010-\u001A\u00020\u001D2\u0006\u0010+\u001A\u00020\n2\u0006\u0010,\u001A\u00020\nH\u0002J\u0018\u0010.\u001A\u00020\u001D2\u0006\u0010+\u001A\u00020\n2\u0006\u0010,\u001A\u00020\nH\u0002J\u0018\u0010/\u001A\u00020\u001D2\u0006\u0010+\u001A\u00020\n2\u0006\u0010,\u001A\u00020\nH\u0002J\u0018\u00100\u001A\u00020\u001D2\u0006\u0010+\u001A\u00020\n2\u0006\u0010,\u001A\u00020\nH\u0002J\u0010\u00101\u001A\u00020\u001D2\u0006\u0010+\u001A\u00020\nH\u0002J\b\u00102\u001A\u00020\u001DH\u0002J\u0010\u00103\u001A\u00020\u001D2\u0006\u00104\u001A\u00020\nH\u0002J\b\u00105\u001A\u00020\u001DH\u0002J\b\u00106\u001A\u00020\u001DH\u0002J\u0012\u00107\u001A\u00020\u001D2\b\u00108\u001A\u0004\u0018\u000109H\u0002J\b\u0010:\u001A\u00020\u001DH\u0014J\b\u0010;\u001A\u00020\u001DH\u0014J\b\u0010<\u001A\u00020\u001DH\u0002J\b\u0010=\u001A\u00020\u001DH\u0014J\b\u0010>\u001A\u00020\u001DH\u0002J\b\u0010A\u001A\u00020\u0005H\u0002J\b\u0010B\u001A\u00020\u001DH\u0016R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0011X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010?\u001A\u00020\u00058BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b?\u0010@\u00A8\u0006D"}, d2 = {"Lnet/daum/android/cafe/activity/lock/LockScreenActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "isChangePw", "", "isRegister", "isUnregister", "isRestMember", "grpcode", "", "fldid", "dataid", "chatInfo", "Lnet/daum/android/cafe/model/chat/ChatInfo;", "referrer", "favCafeInfo", "Lnet/daum/android/cafe/favorite/FavoriteActionInfo$Cafe;", "retryPw", "finishLockScreen", "viewAction", "Lnet/daum/android/cafe/activity/lock/LockScreenAction;", "keyPadView", "Lnet/daum/android/cafe/activity/lock/LockScreenKeyPadViewController;", "keypadClickListener", "Landroid/view/View$OnClickListener;", "textWatcher", "Landroid/text/TextWatcher;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "initParam", "initView", "doAfterViews", "inputKey", "key", "onPwTextChange", "newPw", "passwordTextChangeRestMember", "passwordTextChangeLockScreen", "comparePw", "inputPassword", "savedPassword", "changePw", "unResistePw", "resistePw", "setBasePassword", "setNewPasswordIfEqualBasePasswordSuccess", "vibrate", "clearSharedPreference", "name", "requestReleaseRest", "moveToChatRoom", "finishWithResultOK", "intent", "Landroid/content/Intent;", "onPause", "onDestroy", "destroyLockScreen", "onResume", "requestFingerPrintAuth", "isAuthSituation", "()Z", "enableCancel", "finish", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LockScreenActivity extends w {
    public static final int $stable = 0;
    public final h A;
    public final e B;
    public static final String BACK = "back_key";
    public static boolean C = false;
    public static final String CAFE = "CAFE";
    public static final String CANCEL = "cancel_key";
    public static final String CHANGE_PW = "change_pw";
    public static final c Companion = null;
    public static final String KEY_CAFE_INFO = "cafe_info";
    public static final String REGISTER = "register";
    public static final String REST_MEMBER = "rest_member";
    public static final String UNREGISTER = "unregister";
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public String r;
    public String s;
    public ChatInfo t;
    public String u;
    public FavoriteActionInfo.Cafe v;
    public String w;
    public boolean x;
    public g y;
    public ia.h z;

    static {
        LockScreenActivity.Companion = new c(null);
        LockScreenActivity.$stable = 8;
    }

    public LockScreenActivity() {
        super();
        this.w = "";
        this.A = new h(this, 27);
        this.B = new e(this);
    }

    public static final boolean access$enableCancel(LockScreenActivity lockScreenActivity0) {
        return lockScreenActivity0.h();
    }

    public static final a access$getViewAction$p(LockScreenActivity lockScreenActivity0) {
        return lockScreenActivity0.y;
    }

    public static final boolean access$isReleased$cp() {
        return LockScreenActivity.C;
    }

    public static final boolean access$isRestMember$p(LockScreenActivity lockScreenActivity0) {
        return lockScreenActivity0.p;
    }

    public static final void access$onPwTextChange(LockScreenActivity lockScreenActivity0, String s) {
        if(lockScreenActivity0.p) {
            lockScreenActivity0.g(s, (lockScreenActivity0.y == null ? null : ((a)lockScreenActivity0.y).getGeneratedPw()));
            return;
        }
        String s1 = tc.a.encrypt(s);
        String s2 = SettingManager.getLockScreenEncryptedPassword();
        if(lockScreenActivity0.n) {
            A.checkNotNull(s1);
            if(!z.isEmpty(lockScreenActivity0.w)) {
                if(A.areEqual(s1, lockScreenActivity0.w)) {
                    SettingManager.setLockScreenEncryptedPassword(lockScreenActivity0.w);
                    lockScreenActivity0.finish();
                    return;
                }
                g g2 = lockScreenActivity0.y;
                if(g2 != null) {
                    ((a)g2).clearForErrorConfirmPw(lockScreenActivity0.m);
                }
            }
            else if(lockScreenActivity0.m && A.areEqual(s1, s2)) {
                g g0 = lockScreenActivity0.y;
                if(g0 != null) {
                    ((a)g0).clearForErrorChangePw();
                }
            }
            else {
                lockScreenActivity0.w = s1;
                g g1 = lockScreenActivity0.y;
                if(g1 != null) {
                    ((a)g1).clearForConfirmPw(lockScreenActivity0.m);
                }
            }
        }
        else if(lockScreenActivity0.o) {
            A.checkNotNull(s1);
            if(A.areEqual(s1, s2)) {
                DataStoreManager.removeString("lockScreenEncryptedPw");
                lockScreenActivity0.finish();
                return;
            }
            g g3 = lockScreenActivity0.y;
            if(g3 != null) {
                ((a)g3).clearByIncorrectPw();
            }
        }
        else if(lockScreenActivity0.m) {
            A.checkNotNull(s1);
            if(A.areEqual(s1, s2)) {
                lockScreenActivity0.n = true;
                g g4 = lockScreenActivity0.y;
                if(g4 != null) {
                    ((a)g4).clearForChangePw();
                }
            }
            else {
                g g5 = lockScreenActivity0.y;
                if(g5 != null) {
                    ((a)g5).clearByIncorrectPw();
                }
            }
        }
        else {
            lockScreenActivity0.g(s1, s2);
        }
    }

    public static final void access$setReleased$cp(boolean z) {
        LockScreenActivity.C = z;
    }

    @Override  // android.app.Activity
    public void finish() {
        super.finish();
        this.overridePendingTransition(0, 0);
    }

    public final void g(String s, String s1) {
        if(A.areEqual(s, s1)) {
            if(this.p) {
                RetrofitManager retrofitManager0 = new RetrofitManager();
                N n0 = v.getCafeApi().updateLastCafeVisit(this.q);
                A.checkNotNullExpressionValue(n0, "updateLastCafeVisit(...)");
                retrofitManager0.subscribe(n0, new b(this, 0), new b(this, 1));
                return;
            }
            this.i(null);
            return;
        }
        Object object0 = this.getSystemService("vibrator");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator)object0).vibrate(100L);
        g g0 = this.y;
        if(g0 != null) {
            ((a)g0).clearByIncorrectPw();
        }
    }

    public static final Intent getRestChatMemberIntent(Context context0, String s, int v, ChatInfo chatInfo0) {
        return LockScreenActivity.Companion.getRestChatMemberIntent(context0, s, v, chatInfo0);
    }

    public static final Intent getRestIntentFavorite(Context context0, String s, int v, FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0) {
        return LockScreenActivity.Companion.getRestIntentFavorite(context0, s, v, favoriteActionInfo$Cafe0);
    }

    public static final Intent getRestIntentNotiKeyword(Context context0, String s, int v) {
        return LockScreenActivity.Companion.getRestIntentNotiKeyword(context0, s, v);
    }

    public static final Intent getRestMemberUnlockReturnCafeIntent(Context context0, Cafe cafe0) {
        return LockScreenActivity.Companion.getRestMemberUnlockReturnCafeIntent(context0, cafe0);
    }

    // 去混淆评级： 低(30)
    public final boolean h() {
        return this.n || this.o || this.m;
    }

    public final void i(Intent intent0) {
        this.x = true;
        if(this.getIntent().hasExtra("cafe_info") && intent0 != null) {
            Intent intent1 = this.getIntent();
            A.checkNotNullExpressionValue(intent1, "getIntent(...)");
            intent0.putExtra("cafe_info", y.requireSerializableExtraCompat(intent1, "cafe_info", Cafe.class));
        }
        this.setResult(-1, intent0);
        LockScreenActivity.C = true;
        this.finish();
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        boolean z = false;
        LockScreenActivity.C = false;
        Intent intent0 = this.getIntent();
        A.checkNotNull(intent0);
        this.t = (ChatInfo)y.getSerializableExtraCompat(intent0, "chat_info", ChatInfo.class);
        this.v = (FavoriteActionInfo.Cafe)y.getParcelableExtraCompat(intent0, "CAFE", FavoriteActionInfo.Cafe.class);
        this.u = intent0.getStringExtra("referrer");
        this.m = intent0.getBooleanExtra("change_pw", false);
        this.n = intent0.getBooleanExtra("register", false);
        this.o = intent0.getBooleanExtra("unregister", false);
        this.p = intent0.getBooleanExtra("rest_member", false);
        this.q = intent0.getStringExtra("grp_code");
        this.r = intent0.getStringExtra("fld_id");
        this.s = intent0.getStringExtra("data_id");
        this.setContentView((this.p ? V0.activity_rest_member_screen : V0.activity_lock_screen));
        tc.a.initialize();
        this.getOnBackPressedDispatcher().addCallback(this, new d(this));
        this.z = new ia.h(this, this.A);
        e e0 = this.B;
        q q0 = this.p ? new q(this, e0) : new o(this, e0);
        this.y = q0;
        q0.initViewDescription(this.n, this.o);
        ia.h h0 = this.z;
        if(h0 != null) {
            if(this.h() || this.p) {
                z = true;
            }
            h0.initView(z);
        }
        this.getSupportFragmentManager().setFragmentResultListener("RECOMMEND_USE_FINGERPRINT_DIALOG_REQUEST_KEY", this, new Bd.g(this, 24));
    }

    @Override  // l.w
    public final void onDestroy() {
        super.onDestroy();
        DataStoreManager.putSync("isLockScreenActive", false);
    }

    @Override  // androidx.fragment.app.O
    public final void onPause() {
        super.onPause();
        if(SettingManager.isLockScreenSetting() && !this.x) {
            this.m = false;
            this.n = false;
            this.o = false;
            ia.h h0 = this.z;
            if(h0 != null) {
                h0.initView(this.h());
            }
            g g0 = this.y;
            if(g0 != null) {
                ((a)g0).clear();
            }
        }
        this.x = false;
    }

    @Override  // androidx.fragment.app.O
    public final void onResume() {
        super.onResume();
        if(LockScreenActivity.C && !this.p) {
            this.i(null);
        }
        if(!this.m && !this.p && !this.n && !this.o) {
            if(ja.c.isAvailableFingerPrint(this)) {
                f f0 = new f(this, 17);
                ja.b.INSTANCE.requestFingerPrint(this, f0);
                return;
            }
            if(ja.c.isFirstFingerprintAuth(this)) {
                ja.f.Companion.newInstance().show(this.getSupportFragmentManager(), ja.f.Companion.getTAG());
            }
        }
    }
}


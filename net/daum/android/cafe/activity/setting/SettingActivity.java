package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import gb.f;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.setting.keyword.h;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001A\u001A\u00020\u0017H\u0002J\b\u0010\u001B\u001A\u00020\u0017H\u0002J\u001C\u0010\u001C\u001A\u00020\u00172\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010\u0005H\u0002J\u001A\u0010 \u001A\u00020\u00172\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010\u0005J\"\u0010!\u001A\u00020\u00172\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020#2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\b\u0010\'\u001A\u00020\u0017H\u0014J\b\u0010(\u001A\u00020\u0017H\u0002J\u0010\u0010)\u001A\u00020\u00172\u0006\u0010*\u001A\u00020&H\u0016R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001C\u0010\n\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\u0007\"\u0004\b\f\u0010\tR\u001C\u0010\r\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u0007\"\u0004\b\u000F\u0010\tR\u001C\u0010\u0010\u001A\u0004\u0018\u00010\u0011X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lnet/daum/android/cafe/activity/setting/SettingActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "setGrpCode", "(Ljava/lang/String;)V", "fldId", "getFldId", "setFldId", "keyword", "getKeyword", "setKeyword", "fragmentType", "Lnet/daum/android/cafe/activity/cafe/CafeFragmentType;", "getFragmentType", "()Lnet/daum/android/cafe/activity/cafe/CafeFragmentType;", "setFragmentType", "(Lnet/daum/android/cafe/activity/cafe/CafeFragmentType;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "initSetting", "initFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "addNewFragment", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onResume", "injectExtras", "setIntent", "newIntent", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SettingActivity extends s {
    public static final int $stable;
    public static final x0 Companion;
    public String v;
    public String w;
    public String x;
    public CafeFragmentType y;
    public static final int z;

    static {
        SettingActivity.Companion = new x0(null);
        SettingActivity.$stable = 8;
        SettingActivity.z = T0.activity_setting_layout_for_fragments;
    }

    public SettingActivity() {
        super();
    }

    public final void addNewFragment(J j0, String s) {
        if(!this.isFinishing() && j0 != null) {
            A0 a00 = this.getSupportFragmentManager();
            A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
            Q0 q00 = a00.beginTransaction();
            A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
            q00.replace(SettingActivity.z, j0, s);
            q00.addToBackStack(null);
            q00.commitAllowingStateLoss();
        }
    }

    public final String getFldId() {
        return this.w;
    }

    public final CafeFragmentType getFragmentType() {
        return this.y;
    }

    public final String getGrpCode() {
        return this.v;
    }

    public final String getKeyword() {
        return this.x;
    }

    public final void h(CafeBaseFragment cafeBaseFragment0, String s) {
        if(!this.isFinishing() && cafeBaseFragment0 != null) {
            A0 a00 = this.getSupportFragmentManager();
            A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
            Q0 q00 = a00.beginTransaction();
            A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
            q00.replace(SettingActivity.z, cafeBaseFragment0, s);
            q00.commitAllowingStateLoss();
        }
    }

    public final void i() {
        Intent intent0 = this.getIntent();
        this.w = intent0.getStringExtra("fldId");
        this.v = intent0.getStringExtra("grpCode");
        A.checkNotNull(intent0);
        this.y = (CafeFragmentType)y.getSerializableExtraCompat(intent0, "fragmentType", CafeFragmentType.class);
        this.x = intent0.getStringExtra("keyword");
    }

    public static final y0 intent(Context context0) {
        return SettingActivity.Companion.intent(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            J j0 = this.getSupportFragmentManager().findFragmentByTag(f.TAG);
            if(j0 != null) {
                j0.onActivityResult(v, -1, intent0);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.setting.s
    public void onCreate(Bundle bundle0) {
        this.i();
        super.onCreate(bundle0);
        this.setContentView(V0.activity_setting);
        if(bundle0 == null) {
            CafeFragmentType cafeFragmentType0 = this.y;
            if(cafeFragmentType0 == null) {
                this.h(new SettingFragment(), SettingFragment.Companion.getTAG());
            }
            else {
                if(cafeFragmentType0.isKeywordNotiSetting()) {
                    this.h(h.Companion.builder().grpCode(this.v).fldId(this.w).keyword(this.x).build(), h.Companion.getTAG());
                    return;
                }
                if(cafeFragmentType0.isHotplaceNotiSetting()) {
                    this.h(new f(), f.TAG);
                    return;
                }
                if(cafeFragmentType0.isNotiSetting()) {
                    this.h(new U(), U.TAG);
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            t.pageView(Section.top, Page.setting_page);
            this.n = false;
        }
    }

    public final void setFldId(String s) {
        this.w = s;
    }

    public final void setFragmentType(CafeFragmentType cafeFragmentType0) {
        this.y = cafeFragmentType0;
    }

    public final void setGrpCode(String s) {
        this.v = s;
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "newIntent");
        super.setIntent(intent0);
        this.i();
    }

    public final void setKeyword(String s) {
        this.x = s;
    }
}


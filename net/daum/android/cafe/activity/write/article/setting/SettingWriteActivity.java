package net.daum.android.cafe.activity.write.article.setting;

import Ab.w;
import Ib.A;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import n1.c;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.i;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0014J\b\u0010\u0010\u001A\u00020\rH\u0002J\b\u0010\u0011\u001A\u00020\rH\u0002J\b\u0010\u0012\u001A\u00020\rH\u0002J\b\u0010\u0013\u001A\u00020\rH\u0002J\b\u0010\u0014\u001A\u00020\rH\u0002J\b\u0010\u0015\u001A\u00020\rH\u0002J\b\u0010\u0016\u001A\u00020\rH\u0002J\b\u0010\u0017\u001A\u00020\rH\u0002J\b\u0010\u0018\u001A\u00020\rH\u0002J\b\u0010\u0019\u001A\u00020\rH\u0002J\b\u0010\u001A\u001A\u00020\rH\u0002J\b\u0010\u001B\u001A\u00020\rH\u0002J\b\u0010\u001C\u001A\u00020\rH\u0002J\b\u0010\u001D\u001A\u00020\rH\u0002J\b\u0010\u001E\u001A\u00020\rH\u0016J\b\u0010\u001F\u001A\u00020\rH\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/setting/SettingWriteActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityWriteSettingBinding;", "viewModel", "Lnet/daum/android/cafe/activity/write/article/setting/SettingWriteViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/write/article/setting/SettingWriteViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initContentDescription", "initVisible", "updateViewState", "updateNotice", "updateReadOnlyMode", "updateCheckboxes", "updateScrapCopy", "updateGuestOpen", "initOnClick", "updateMustReadContentDescription", "updateScrapContentDescription", "updateCopyContentDescription", "updateAllowSearchContentDescription", "updateViewPhotoResolution", "finish", "setResult", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SettingWriteActivity extends a {
    public static final int $stable;
    public static final d Companion;
    public A r;
    public final ViewModelLazy s;

    static {
        SettingWriteActivity.Companion = new d(null);
        SettingWriteActivity.$stable = 8;
    }

    public SettingWriteActivity() {
        super();
        net.daum.android.cafe.activity.write.article.setting.SettingWriteActivity.special..inlined.viewModels.default.1 settingWriteActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.s = new ViewModelLazy(G.getOrCreateKotlinClass(e.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, settingWriteActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        Intent intent0 = new Intent();
        intent0.putExtra("WRITE_ARTICLE_SETTING_INFO", this.h().getResult());
        this.setResult(-1, intent0);
        super.finish();
    }

    public final e h() {
        return (e)this.s.getValue();
    }

    public final void i() {
        boolean z = this.h().getGuestOpen();
        A a0 = this.r;
        if(a0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a0 = null;
        }
        if(z) {
            a0.settingLayoutAllowSearch.setChecked(true);
        }
        a0.settingLayoutAllowSearch.setEnabled(!z);
        String[] arr_s = this.getResources().getStringArray(P0.open_setting);
        String s = arr_s[true ^ this.h().getGuestOpen()];
        kotlin.jvm.internal.A.checkNotNull(s);
        a0.settingLayoutGuestOpenSetting.setValue(s);
        String s1 = this.getString(Z0.setting_item_open_setting_content_description, new Object[]{s});
        a0.settingLayoutGuestOpenSetting.setContentDescription(s1);
    }

    public final void j() {
        String s;
        String[] arr_s = this.getResources().getStringArray(P0.notice_type);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        boolean z = true;
        if(this.h().getAllNotice()) {
            s = arr_s[2];
        }
        else {
            s = this.h().getNotice() ? arr_s[1] : arr_s[0];
        }
        A a0 = this.r;
        A a1 = null;
        if(a0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a0 = null;
        }
        kotlin.jvm.internal.A.checkNotNull(s);
        a0.settingLayoutNotice.setValue(s);
        A a2 = this.r;
        if(a2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a2 = null;
        }
        a2.settingLayoutNotice.setValueDescription(s);
        if(!this.h().getNotice() && !this.h().getAllNotice()) {
            z = false;
        }
        A a3 = this.r;
        if(a3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a3 = null;
        }
        a3.settingLayoutMustReadNotice.setEnabled(z);
        if(!z) {
            A a4 = this.r;
            if(a4 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                a4 = null;
            }
            a4.settingLayoutMustReadNotice.setChecked(false);
        }
        A a5 = this.r;
        if(a5 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            a1 = a5;
        }
        a1.settingLayoutMustReadNotice.setContentDescription(Z0.setting_item_must_read_notice_content_description);
    }

    public final void k() {
        String s = w.getMenuString(this, P0.photo_size, this.h().getPhotoSize().ordinal());
        A a0 = this.r;
        A a1 = null;
        if(a0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a0 = null;
        }
        kotlin.jvm.internal.A.checkNotNull(s);
        a0.settingLayoutPhotoSize.setValue(s);
        A a2 = this.r;
        if(a2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            a1 = a2;
        }
        a1.settingLayoutPhotoSize.setValueDescription(s);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        A a0 = A.inflate(this.getLayoutInflater());
        kotlin.jvm.internal.A.checkNotNullExpressionValue(a0, "inflate(...)");
        this.r = a0;
        A a1 = null;
        if(a0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a0 = null;
        }
        this.setContentView(a0.getRoot());
        A a2 = this.r;
        if(a2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a2 = null;
        }
        i i0 = a2.settingCafeLayout.getNavigationBar();
        View view0 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.BACK);
        if(!(view0 instanceof ImageView)) {
            view0 = null;
        }
        if(((ImageView)view0) != null) {
            ((ImageView)view0).setContentDescription(this.getString(Z0.close));
        }
        A a3 = this.r;
        if(a3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a3 = null;
        }
        String s = this.getString(Z0.setting_item_notice_title_content_description);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s, "getString(...)");
        a3.settingLayoutNotice.setTitleDescription(s);
        A a4 = this.r;
        if(a4 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a4 = null;
        }
        String s1 = this.getString(Z0.setting_item_must_read_notice_content_description);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s1, "getString(...)");
        a4.settingLayoutMustReadNotice.setTitleDescription(s1);
        A a5 = this.r;
        if(a5 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a5 = null;
        }
        String s2 = this.getString(Z0.setting_item_photo_size_content_description);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s2, "getString(...)");
        a5.settingLayoutPhotoSize.setTitleDescription(s2);
        Member member0 = this.h().getMember();
        Board board0 = this.h().getBoard();
        boolean z = member0.isAdmin() || d0.INSTANCE.hasModifyPerm(member0);
        boolean z1 = this.h().isReply();
        boolean z2 = this.h().isPublicCafe();
        boolean z3 = (z || w.isBoardManager(member0, board0.getUserid())) && !board0.isAlbumBoard() && !z1;
        boolean z4 = board0.isUseArticleSearchConf() && z2 && !board0.isAnonymous();
        String s3 = board0.getFldid();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(s3, "getFldid(...)");
        boolean z5 = this.h().isSearchAllowBoard() || s3.length() == 0;
        A a6 = this.r;
        if(a6 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a6 = null;
        }
        ViewKt.setVisibleOrGone(a6.settingLayoutNotice, z3);
        ViewKt.setVisibleOrGone(a6.settingLayoutMustReadNotice, z3);
        ViewKt.setVisibleOrGone(a6.settingLayoutAllowSearch, z4);
        ViewKt.setVisibleOrGone(a6.settingLayoutGuestOpenSetting, z4);
        ViewKt.setVisibleOrGone(a6.settingLayoutAllowSearchBoard, z5);
        A a7 = this.r;
        if(a7 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a7 = null;
        }
        Bb.c c0 = new Bb.c(this, 20);
        a7.settingCafeLayout.setOnClickNavigationBarMenuListener(c0);
        A a8 = this.r;
        if(a8 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a8 = null;
        }
        b b0 = new b(this, 0);
        a8.settingLayoutNotice.setOnClickListener(b0);
        A a9 = this.r;
        if(a9 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a9 = null;
        }
        net.daum.android.cafe.activity.write.article.setting.c c1 = new net.daum.android.cafe.activity.write.article.setting.c(this, 0);
        a9.settingLayoutMustReadNotice.setOnCheckChanged(c1);
        A a10 = this.r;
        if(a10 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a10 = null;
        }
        net.daum.android.cafe.activity.write.article.setting.c c2 = new net.daum.android.cafe.activity.write.article.setting.c(this, 1);
        a10.settingLayoutAllowScrap.setOnCheckChanged(c2);
        A a11 = this.r;
        if(a11 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a11 = null;
        }
        net.daum.android.cafe.activity.write.article.setting.c c3 = new net.daum.android.cafe.activity.write.article.setting.c(this, 2);
        a11.settingLayoutAllowCopy.setOnCheckChanged(c3);
        A a12 = this.r;
        if(a12 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a12 = null;
        }
        net.daum.android.cafe.activity.write.article.setting.c c4 = new net.daum.android.cafe.activity.write.article.setting.c(this, 3);
        a12.settingLayoutAllowSearch.setOnCheckChanged(c4);
        A a13 = this.r;
        if(a13 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a13 = null;
        }
        b b1 = new b(this, 1);
        a13.settingLayoutGuestOpenSetting.setOnClickListener(b1);
        A a14 = this.r;
        if(a14 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a14 = null;
        }
        b b2 = new b(this, 2);
        a14.settingLayoutPhotoSize.setOnClickListener(b2);
        A a15 = this.r;
        if(a15 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a15 = null;
        }
        boolean z6 = this.h().getMustReadNotice();
        a15.settingLayoutMustReadNotice.setChecked(z6);
        A a16 = this.r;
        if(a16 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a16 = null;
        }
        boolean z7 = this.h().getScrap();
        a16.settingLayoutAllowScrap.setChecked(z7);
        A a17 = this.r;
        if(a17 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a17 = null;
        }
        boolean z8 = this.h().getCopy();
        a17.settingLayoutAllowCopy.setChecked(z8);
        A a18 = this.r;
        if(a18 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a18 = null;
        }
        boolean z9 = this.h().getSearchOpen();
        a18.settingLayoutAllowSearch.setChecked(z9);
        this.j();
        boolean z10 = this.h().isScrapped();
        A a19 = this.r;
        if(a19 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a19 = null;
        }
        a19.settingLayoutAllowScrap.setEnabled(!z10);
        A a20 = this.r;
        if(a20 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            a20 = null;
        }
        a20.settingLayoutAllowCopy.setEnabled(!z10);
        this.i();
        this.k();
        if(this.h().isReadOnlyMode()) {
            A a21 = this.r;
            if(a21 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                a21 = null;
            }
            a21.settingLayoutAllowScrap.setEnabled(false);
            A a22 = this.r;
            if(a22 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                a22 = null;
            }
            a22.settingLayoutAllowCopy.setEnabled(false);
            A a23 = this.r;
            if(a23 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                a23 = null;
            }
            a23.settingLayoutAllowSearch.setEnabled(false);
            A a24 = this.r;
            if(a24 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                a24 = null;
            }
            a24.settingLayoutGuestOpenSetting.setEnabled(false);
            A a25 = this.r;
            if(a25 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                a1 = a25;
            }
            a1.settingLayoutPhotoSize.setEnabled(false);
        }
    }
}


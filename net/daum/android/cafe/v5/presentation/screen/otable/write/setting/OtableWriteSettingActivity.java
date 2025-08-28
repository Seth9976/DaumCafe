package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import Ab.w;
import Ib.s;
import android.os.Bundle;
import androidx.activity.G;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import l9.f;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.setting.general.GeneralSettingTextItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BH\u0014J\u0010\u0010\u001C\u001A\u00020\u00192\u0006\u0010\u000E\u001A\u00020\u000FH\u0002J\f\u0010\u001D\u001A\u00020\u001E*\u00020\u001FH\u0003J\f\u0010 \u001A\u00020\u001E*\u00020\u001FH\u0003J\u0010\u0010!\u001A\u00020\u00192\u0006\u0010\u000E\u001A\u00020\u000FH\u0002J\u0014\u0010\"\u001A\u00020\u0019*\u00020#2\u0006\u0010$\u001A\u00020%H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001A\u0010\u000E\u001A\u00020\u000FX\u0086.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001A\u00020\u0015X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/setting/OtableWriteSettingActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/setting/OtableWriteSettingViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/setting/OtableWriteSettingViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "binding", "Lnet/daum/android/cafe/databinding/ActivityOtableWriteSettingBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ActivityOtableWriteSettingBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/ActivityOtableWriteSettingBinding;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "allowSearchTitle", "", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "allowSearchDescription", "observeViewModel", "setContent", "Lnet/daum/android/cafe/widget/setting/general/GeneralSettingValueItemView;", "photoSize", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteSettingActivity extends b {
    public static final int $stable;
    public static final z[] A;
    public static final c Companion;
    public s binding;
    public final OtableWriteSettingActivity.special..inlined.cafeViewModels.default.1 x;
    public final n y;
    public final e z;

    static {
        OtableWriteSettingActivity.A = new z[]{com.google.common.base.z.t(OtableWriteSettingActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/setting/OtableWriteSettingViewModel;", 0)};
        OtableWriteSettingActivity.Companion = new c(null);
        OtableWriteSettingActivity.$stable = 8;
    }

    public OtableWriteSettingActivity() {
        super();
        this.x = new OtableWriteSettingActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.y = new n(Section.table_write, Page.write_setting, null, true, false, 20, null);
        this.z = new e(this);
    }

    public static final void access$setContent(OtableWriteSettingActivity otableWriteSettingActivity0, GeneralSettingValueItemView generalSettingValueItemView0, PhotoSize photoSize0) {
        otableWriteSettingActivity0.getClass();
        String s = w.getMenuString(generalSettingValueItemView0.getContext(), P0.photo_size, photoSize0.ordinal());
        A.checkNotNull(s);
        generalSettingValueItemView0.setValue(s);
        generalSettingValueItemView0.setValueDescription(s);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final n g() {
        return this.y;
    }

    public final s getBinding() {
        s s0 = this.binding;
        if(s0 != null) {
            return s0;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final G getOnBackPressedCallback() {
        return this.z;
    }

    public final h h() {
        return (h)this.x.getValue(this, OtableWriteSettingActivity.A[0]);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.setting.b
    public final void onCreate(Bundle bundle0) {
        int v1;
        int v;
        super.onCreate(bundle0);
        s s0 = s.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(s0, "inflate(...)");
        this.setBinding(s0);
        this.setContentView(this.getBinding().getRoot());
        s s1 = this.getBinding();
        s1.navigationBar.setTemplate(NavigationBarTemplate.WRITE_ARTICLE_SETTING);
        net.daum.android.cafe.v5.presentation.screen.otable.restricted.e e0 = new net.daum.android.cafe.v5.presentation.screen.otable.restricted.e(this, 2);
        s1.navigationBar.setMenuClickListener(e0);
        boolean z = this.h().isAllowCopy();
        s1.wscbivAllowCopy.setChecked(z);
        net.daum.android.cafe.v5.presentation.screen.composable.common.b b0 = new net.daum.android.cafe.v5.presentation.screen.composable.common.b(this, 6);
        s1.wscbivAllowCopy.setOnCheckChanged(b0);
        String s2 = this.getString(Z0.setting_item_photo_size_content_description);
        A.checkNotNullExpressionValue(s2, "getString(...)");
        s1.wsvivPhotoSize.setTitleDescription(s2);
        f f0 = new f(this, 27);
        s1.wsvivPhotoSize.setOnClickListener(f0);
        TableType tableType0 = this.h().getTableType();
        if(tableType0 == null) {
            s1.wscbivAllowSearch.setVisibility(8);
        }
        else {
            s1.wscbivAllowSearch.setVisibility(0);
            GeneralSettingTextItemView generalSettingTextItemView0 = s1.wscbivAllowSearch;
            int[] arr_v = d.$EnumSwitchMapping$0;
            switch(arr_v[tableType0.ordinal()]) {
                case 1: 
                case 2: {
                    v = Z0.OtableWriteSettingActivity_public_table_allow_search_title;
                    break;
                }
                case 3: {
                    v = Z0.OtableWriteSettingActivity_certified_table_allow_search_title;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            generalSettingTextItemView0.setTitle(v);
            GeneralSettingTextItemView generalSettingTextItemView1 = s1.wscbivAllowSearch;
            switch(arr_v[tableType0.ordinal()]) {
                case 1: 
                case 2: {
                    v1 = Z0.OtableWriteSettingActivity_public_table_allow_search_description;
                    break;
                }
                case 3: {
                    v1 = Z0.OtableWriteSettingActivity_certified_table_allow_search_description;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            generalSettingTextItemView1.setDescription(v1);
        }
        s s3 = this.getBinding();
        FlowKt.launchWithLifecycle$default(this.h().isAllowCopyLiveData(), this, null, new OtableWriteSettingActivity.observeViewModel.1(s3, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.h().getPhotoSizeLiveData(), this, null, new OtableWriteSettingActivity.observeViewModel.2(this, s3, null), 2, null);
    }

    public final void setBinding(s s0) {
        A.checkNotNullParameter(s0, "<set-?>");
        this.binding = s0;
    }
}


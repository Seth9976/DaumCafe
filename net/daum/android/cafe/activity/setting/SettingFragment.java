package net.daum.android.cafe.activity.setting;

import Ib.g1;
import Yb.b;
import Yb.f;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import kotlin.text.N;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.AndroidVersionInfo;
import net.daum.android.cafe.util.F;
import net.daum.android.cafe.util.UpdateUtils;
import net.daum.android.cafe.util.Y;
import net.daum.android.cafe.util.b0;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.widget.setting.general.BaseGeneralSettingItemView.ItemPosition;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;
import xd.m;

@Metadata(d1 = {"\u0000\u00AA\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 m2\u00020\u0001:\u0006hijklmB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010+\u001A\u00020,H\u0002J\u0012\u0010-\u001A\u00020,2\b\u0010.\u001A\u0004\u0018\u00010/H\u0016J\b\u00100\u001A\u00020,H\u0002J$\u00101\u001A\u0002022\u0006\u00103\u001A\u0002042\b\u00105\u001A\u0004\u0018\u0001062\b\u0010.\u001A\u0004\u0018\u00010/H\u0016J\u001A\u00107\u001A\u00020,2\u0006\u00108\u001A\u0002022\b\u0010.\u001A\u0004\u0018\u00010/H\u0016J\b\u00109\u001A\u00020,H\u0002J\b\u0010:\u001A\u00020,H\u0002J\b\u0010;\u001A\u00020,H\u0002J\u0010\u0010?\u001A\u00020,2\u0006\u0010@\u001A\u00020%H\u0002J\b\u0010A\u001A\u00020,H\u0002J\u0012\u0010B\u001A\u00020,2\b\u0010C\u001A\u0004\u0018\u00010DH\u0002J\u0010\u0010E\u001A\u00020,2\u0006\u0010F\u001A\u00020GH\u0002J\b\u0010H\u001A\u00020,H\u0002J\b\u0010I\u001A\u00020,H\u0002J\b\u0010J\u001A\u00020,H\u0002J\b\u0010K\u001A\u00020,H\u0002J\b\u0010L\u001A\u00020,H\u0002J\b\u0010M\u001A\u00020,H\u0002J\b\u0010N\u001A\u00020,H\u0002J\b\u0010O\u001A\u00020,H\u0002J\b\u0010P\u001A\u00020,H\u0002J\b\u0010Q\u001A\u00020,H\u0002J\b\u0010R\u001A\u00020,H\u0002J\u0012\u0010S\u001A\u00020,2\b\u0010C\u001A\u0004\u0018\u00010DH\u0002J\b\u0010T\u001A\u00020,H\u0002J\b\u0010U\u001A\u00020,H\u0002J\b\u0010V\u001A\u00020,H\u0002J\b\u0010W\u001A\u00020,H\u0002J5\u0010X\u001A\u00020,2\b\u0010Y\u001A\u0004\u0018\u00010Z2\f\u0010[\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001E2\u0006\u0010\\\u001A\u00020]2\u0006\u0010^\u001A\u00020\u001FH\u0002\u00A2\u0006\u0002\u0010_J\u0010\u0010`\u001A\u00020,2\u0006\u0010a\u001A\u00020bH\u0002J\u0018\u0010c\u001A\u00020,2\u0006\u0010d\u001A\u00020e2\u0006\u0010f\u001A\u00020\u001FH\u0002J\b\u0010g\u001A\u00020,H\u0016R+\u0010\u0006\u001A\u00020\u00052\u0006\u0010\u0004\u001A\u00020\u00058B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u000B\u0010\f\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001B\u0010\r\u001A\u00020\u000E8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u000F\u0010\u0010R\u0010\u0010\u0013\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001A\b\u0018\u00010\u0016R\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001A\b\u0018\u00010\u0018R\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\b\u0018\u00010\u001AR\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u001B\u001A\b\u0018\u00010\u001CR\u00020\u0000X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010 R\u0016\u0010!\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010 R\u0016\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010 R\u0016\u0010#\u001A\b\u0012\u0004\u0012\u00020\u001F0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010 R\u0016\u0010$\u001A\b\u0012\u0004\u0012\u00020%0\u001EX\u0082.\u00A2\u0006\u0004\n\u0002\u0010&R\u0014\u0010\'\u001A\u00020(X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0014\u0010<\u001A\u00020%8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b=\u0010>\u00A8\u0006n"}, d2 = {"Lnet/daum/android/cafe/activity/setting/SettingFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentSettingBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentSettingBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentSettingBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "viewModel", "Lnet/daum/android/cafe/activity/setting/SettingViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/setting/SettingViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "guideManager", "Lnet/daum/android/cafe/util/GuideManager;", "startScreenChangeListener", "Lnet/daum/android/cafe/activity/setting/SettingFragment$StartScreenChangeListener;", "myCafeDefaultTabChangeListener", "Lnet/daum/android/cafe/activity/setting/SettingFragment$MyCafeDefaultTabChangeListener;", "myFeedDefaultTabChangeListener", "Lnet/daum/android/cafe/activity/setting/SettingFragment$MyFeedDefaultTabChangeListener;", "displayLanguageChangeListener", "Lnet/daum/android/cafe/activity/setting/SettingFragment$DisplayLanguageChangeListener;", "mainStartTabList", "", "", "[Ljava/lang/String;", "myCafeDefaultTabList", "myFeedDefaultTabList", "nightModeList", "displayLanguageList", "Lnet/daum/android/cafe/activity/setting/SettingFragment$Language;", "[Lnet/daum/android/cafe/activity/setting/SettingFragment$Language;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "init", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "afterSetContentView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "observeViewModel", "initDisplaySettingVars", "setNightModeSetting", "appDisplayLanguages", "getAppDisplayLanguages", "()Lnet/daum/android/cafe/activity/setting/SettingFragment$Language;", "renderAppDisplayLanguage", "language", "initLockSettingInfo", "renderLatestVersionInfo", "androidVersionInfo", "Lnet/daum/android/cafe/model/AndroidVersionInfo;", "setVisibilitySettingItems", "isLoggedIn", "", "goNotiSettingFragment", "onClickPushTest", "goWriteSettingFragment", "goBoardSettingFragment", "goReadSettingFragment", "goChatBlockSettingFragment", "goLabSettingFragment", "goPrivateSettingFragment", "goManageDataFragment", "goCafeNightModeSetting", "goServiceInfoFragment", "openPlayStore", "selectStartScreen", "selectMyCafeDefaultTab", "selectMyFeedDefaultTab", "selectAppDisplayLanguage", "showSelectDialog", "cafeLayouthangeListener", "Landroid/content/DialogInterface$OnClickListener;", "items", "position", "", "title", "(Landroid/content/DialogInterface$OnClickListener;[Ljava/lang/String;ILjava/lang/String;)V", "setLoginUserIdtoUserIdText", "loginState", "Lnet/daum/android/cafe/feature/login/domain/model/CafeLoginState;", "addNewFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "onResume", "StartScreenChangeListener", "MyCafeDefaultTabChangeListener", "MyFeedDefaultTabChangeListener", "DisplayLanguageChangeListener", "Language", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SettingFragment extends t {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001A\u0010\u0006\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u000E\"\u0004\b\u0012\u0010\u0010j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/activity/setting/SettingFragment$Language;", "", "strResId", "", "key", "", "clickCode", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getStrResId", "()I", "setStrResId", "(I)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getClickCode", "setClickCode", "DEFAULT", "KOREAN", "ENGLISH", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Language extends Enum {
        private static final a $ENTRIES;
        private static final Language[] $VALUES;
        public static final enum Language DEFAULT;
        public static final enum Language ENGLISH;
        public static final enum Language KOREAN;
        private String clickCode;
        private String key;
        private int strResId;

        private static final Language[] $values() [...] // Inlined contents

        static {
            Language.DEFAULT = new Language("DEFAULT", 0, Z0.SettingFragment_language_system_default, "", "system");
            Language.KOREAN = new Language("KOREAN", 1, Z0.SettingFragment_language_ko_kr, "ko", "korean");
            Language.ENGLISH = new Language("ENGLISH", 2, Z0.SettingFragment_language_en_us, "en", "english");
            Language[] arr_settingFragment$Language = {Language.DEFAULT, Language.KOREAN, Language.ENGLISH};
            Language.$VALUES = arr_settingFragment$Language;
            A.checkNotNullParameter(arr_settingFragment$Language, "entries");
            Language.$ENTRIES = new EnumEntriesList(arr_settingFragment$Language);
        }

        private Language(String s, int v, int v1, String s1, String s2) {
            super(s, v);
            this.strResId = v1;
            this.key = s1;
            this.clickCode = s2;
        }

        public final String getClickCode() {
            return this.clickCode;
        }

        public static a getEntries() {
            return Language.$ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getStrResId() {
            return this.strResId;
        }

        public final void setClickCode(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.clickCode = s;
        }

        public final void setKey(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.key = s;
        }

        public final void setStrResId(int v) {
            this.strResId = v;
        }

        public static Language valueOf(String s) {
            return (Language)Enum.valueOf(Language.class, s);
        }

        public static Language[] values() {
            return (Language[])Language.$VALUES.clone();
        }
    }

    public static final int $stable;
    public String[] A;
    public Language[] B;
    public final n C;
    public static final B0 Companion;
    public static final z[] D;
    public static final String E;
    public final i q;
    public final SettingFragment.special..inlined.cafeViewModels.default.1 r;
    public Y s;
    public F0 t;
    public D0 u;
    public E0 v;
    public C0 w;
    public String[] x;
    public String[] y;
    public String[] z;

    static {
        SettingFragment.D = new z[]{androidx.compose.ui.contentcapture.a.z(SettingFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentSettingBinding;", 0), com.google.common.base.z.t(SettingFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/setting/SettingViewModel;", 0)};
        SettingFragment.Companion = new B0(null);
        SettingFragment.$stable = 8;
        String s = SettingFragment.class.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        SettingFragment.E = s;
    }

    public SettingFragment() {
        super();
        this.q = k.autoCleared(this);
        O o0 = new O(this);
        this.r = new SettingFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.C = new n(Section.top, Page.setting_page, null, false, false, 28, null);
    }

    public static final void access$finish(SettingFragment settingFragment0) {
        settingFragment0.f();
    }

    public static final g1 access$getBinding(SettingFragment settingFragment0) {
        return settingFragment0.o();
    }

    public static final Language[] access$getDisplayLanguageList$p(SettingFragment settingFragment0) {
        return settingFragment0.B;
    }

    public static final String[] access$getMainStartTabList$p(SettingFragment settingFragment0) {
        return settingFragment0.x;
    }

    public static final String[] access$getMyCafeDefaultTabList$p(SettingFragment settingFragment0) {
        return settingFragment0.y;
    }

    public static final String[] access$getMyFeedDefaultTabList$p(SettingFragment settingFragment0) {
        return settingFragment0.z;
    }

    public static final String access$getTAG$cp() {
        return SettingFragment.E;
    }

    public static final SettingViewModel access$getViewModel(SettingFragment settingFragment0) {
        return settingFragment0.p();
    }

    public static final void access$openPlayStore(SettingFragment settingFragment0, AndroidVersionInfo androidVersionInfo0) {
        if(androidVersionInfo0 != null) {
            settingFragment0.o().viewSettingAppInfo.setHasUpdate(false);
        }
        F.openMarketDaumCafe(settingFragment0.requireContext());
    }

    public static final void access$renderLatestVersionInfo(SettingFragment settingFragment0, AndroidVersionInfo androidVersionInfo0) {
        int v;
        settingFragment0.getClass();
        if(androidVersionInfo0 == null || androidVersionInfo0.getLastestVersionCode() == null) {
            v = 0;
        }
        else {
            String s = androidVersionInfo0.getLastestVersionCode();
            A.checkNotNullExpressionValue(s, "getLastestVersionCode(...)");
            v = Integer.parseInt(s);
        }
        String s1 = net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse() ? "6.5.1-202507301635" : "6.5.1";
        if(androidVersionInfo0 != null && !UpdateUtils.INSTANCE.isNeedUpdate(v)) {
            g1 g10 = settingFragment0.o();
            String s2 = net.daum.android.cafe.util.z.getTemplateMessage(settingFragment0.getContext(), Z0.SettingFragment_version_now_version, new String[]{s1}).toString();
            g10.viewSettingAppInfo.setDescription(s2);
            settingFragment0.o().viewSettingAppInfo.setValue(Z0.SettingFragment_version_latest);
            settingFragment0.o().viewSettingAppInfo.setHasUpdate(false);
            return;
        }
        settingFragment0.o().viewSettingAppInfo.setDescription(net.daum.android.cafe.util.z.getTemplateMessage(settingFragment0.getContext(), Z0.SettingFragment_version_update_version, new String[]{s1, (androidVersionInfo0 == null ? null : androidVersionInfo0.getLastestVersionString())}).toString());
        settingFragment0.o().viewSettingAppInfo.setValue(Z0.SettingFragment_version_need_update);
        settingFragment0.o().viewSettingAppInfo.setHasUpdate(true);
    }

    public static final void access$setLoginUserIdtoUserIdText(SettingFragment settingFragment0, f f0) {
        settingFragment0.getClass();
        if(f0 instanceof Yb.a) {
            String s = ((Yb.a)f0).getData().getLoginId();
            if(N.startsWith$default(s, "#", false, 2, null)) {
                s = N.replace$default(s, "#", "", false, 4, null);
            }
            settingFragment0.o().viewSettingLoginInfo.setValue(s);
        }
        if(f0 instanceof b) {
            settingFragment0.o().viewSettingLoginInfo.setValue(Z0.SettingFragment_please_login);
        }
    }

    public static final void access$setVisibilitySettingItems(SettingFragment settingFragment0, boolean z) {
        ViewKt.setVisibleOrGone(settingFragment0.o().llSettingItems, z);
        ViewKt.setVisibleOrGone(settingFragment0.o().viewSettingMyCafeDefaultTab, z);
        ViewKt.setVisibleOrGone(settingFragment0.o().viewSettingMyFeedDefaultTab, z);
        ViewKt.setVisibleOrGone(settingFragment0.o().viewSettingStartPage, z);
        settingFragment0.o().viewSettingNightMode.setPosition((z ? BaseGeneralSettingItemView.ItemPosition.Inside : BaseGeneralSettingItemView.ItemPosition.Top));
        ViewKt.setVisibleOrGone(settingFragment0.o().viewSettingLogout, z);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.C;
    }

    public final void m(CafeBaseFragment cafeBaseFragment0, String s) {
        androidx.fragment.app.O o0 = this.getActivity();
        if(o0 instanceof SettingActivity) {
            ((SettingActivity)o0).addNewFragment(cafeBaseFragment0, s);
        }
    }

    public static Language n() {
        String s = b0.INSTANCE.getApplicationLocales();
        if(A.areEqual("", s)) {
            return Language.DEFAULT;
        }
        return A.areEqual("ko", s) ? Language.KOREAN : Language.ENGLISH;
    }

    public final g1 o() {
        return (g1)this.q.getValue(this, SettingFragment.D[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        String s = this.getString(Z0.home);
        A.checkNotNullExpressionValue(s, "getString(...)");
        String s1 = this.getString(Z0.my_cafe);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        String s2 = this.getString(Z0.table);
        A.checkNotNullExpressionValue(s2, "getString(...)");
        String s3 = this.getString(Z0.popular_posts);
        A.checkNotNullExpressionValue(s3, "getString(...)");
        String s4 = this.getString(Z0.my_feed);
        A.checkNotNullExpressionValue(s4, "getString(...)");
        String s5 = this.getString(Z0.notifications);
        A.checkNotNullExpressionValue(s5, "getString(...)");
        this.x = new String[]{s, s1, s2, s3, s4, s5};
        String s6 = this.getString(Z0.cafe);
        A.checkNotNullExpressionValue(s6, "getString(...)");
        String s7 = this.getString(Z0.board);
        A.checkNotNullExpressionValue(s7, "getString(...)");
        String s8 = this.getString(Z0.following);
        A.checkNotNullExpressionValue(s8, "getString(...)");
        this.y = new String[]{s6, s7, s8};
        String s9 = this.getString(Z0.subscription);
        A.checkNotNullExpressionValue(s9, "getString(...)");
        String s10 = this.getString(Z0.bookmark);
        A.checkNotNullExpressionValue(s10, "getString(...)");
        this.z = new String[]{s9, s10};
        String s11 = this.getString(Z0.system_display_mode);
        A.checkNotNullExpressionValue(s11, "getString(...)");
        String s12 = this.getString(Z0.light_mode);
        A.checkNotNullExpressionValue(s12, "getString(...)");
        String s13 = this.getString(Z0.dark_mode);
        A.checkNotNullExpressionValue(s13, "getString(...)");
        this.A = new String[]{s11, s12, s13};
        this.B = new Language[]{Language.DEFAULT, Language.KOREAN, Language.ENGLISH};
        this.s = Y.getInstance();
        this.t = new F0(this);
        this.u = new D0(this);
        this.v = new E0(this);
        this.w = new C0(this);
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        g1 g10 = g1.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(g10, "inflate(...)");
        this.q.setValue(this, SettingFragment.D[0], g10);
        View view0 = this.o().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        int v = SettingManager.getNightMode();
        GeneralSettingValueItemView generalSettingValueItemView0 = this.o().viewSettingNightMode;
        String[] arr_s = this.A;
        if(arr_s == null) {
            A.throwUninitializedPropertyAccessException("nightModeList");
            arr_s = null;
        }
        generalSettingValueItemView0.setValue(arr_s[v]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        int v4;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        g1 g10 = this.o();
        d d0 = new d(this, 11);
        g10.cafeLayout.setOnClickNavigationBarMenuListener(d0);
        g1 g11 = this.o();
        A.checkNotNullExpressionValue(g11.viewSettingNotiSelfTest, "viewSettingNotiSelfTest");
        A0 a00 = new A0(this, 0);
        ViewKt.onClick$default(g11.viewSettingNotiSelfTest, 0L, 0, false, false, false, a00, 0x1F, null);
        g1 g12 = this.o();
        A.checkNotNullExpressionValue(g12.viewSettingLoginInfo, "viewSettingLoginInfo");
        A0 a01 = new A0(this, 1);
        ViewKt.onClick$default(g12.viewSettingLoginInfo, 0L, 0, false, false, false, a01, 0x1F, null);
        g1 g13 = this.o();
        A.checkNotNullExpressionValue(g13.viewSettingWrite, "viewSettingWrite");
        A0 a02 = new A0(this, 2);
        ViewKt.onClick$default(g13.viewSettingWrite, 0L, 0, false, false, false, a02, 0x1F, null);
        g1 g14 = this.o();
        A.checkNotNullExpressionValue(g14.viewSettingNoti, "viewSettingNoti");
        A0 a03 = new A0(this, 3);
        ViewKt.onClick$default(g14.viewSettingNoti, 0L, 0, false, false, false, a03, 0x1F, null);
        g1 g15 = this.o();
        A.checkNotNullExpressionValue(g15.viewSettingLab, "viewSettingLab");
        A0 a04 = new A0(this, 4);
        ViewKt.onClick$default(g15.viewSettingLab, 0L, 0, false, false, false, a04, 0x1F, null);
        g1 g16 = this.o();
        A.checkNotNullExpressionValue(g16.viewSettingStartPage, "viewSettingStartPage");
        A0 a05 = new A0(this, 5);
        ViewKt.onClick$default(g16.viewSettingStartPage, 0L, 0, false, false, false, a05, 0x1F, null);
        g1 g17 = this.o();
        A.checkNotNullExpressionValue(g17.viewSettingRead, "viewSettingRead");
        A0 a06 = new A0(this, 6);
        ViewKt.onClick$default(g17.viewSettingRead, 0L, 0, false, false, false, a06, 0x1F, null);
        g1 g18 = this.o();
        A.checkNotNullExpressionValue(g18.viewSettingMyCafeDefaultTab, "viewSettingMyCafeDefaultTab");
        A0 a07 = new A0(this, 7);
        ViewKt.onClick$default(g18.viewSettingMyCafeDefaultTab, 0L, 0, false, false, false, a07, 0x1F, null);
        g1 g19 = this.o();
        A.checkNotNullExpressionValue(g19.viewSettingMyFeedDefaultTab, "viewSettingMyFeedDefaultTab");
        A0 a08 = new A0(this, 8);
        ViewKt.onClick$default(g19.viewSettingMyFeedDefaultTab, 0L, 0, false, false, false, a08, 0x1F, null);
        g1 g110 = this.o();
        A.checkNotNullExpressionValue(g110.viewSettingChatBlock, "viewSettingChatBlock");
        A0 a09 = new A0(this, 9);
        ViewKt.onClick$default(g110.viewSettingChatBlock, 0L, 0, false, false, false, a09, 0x1F, null);
        g1 g111 = this.o();
        A.checkNotNullExpressionValue(g111.viewSettingAppDetail, "viewSettingAppDetail");
        A0 a010 = new A0(this, 10);
        ViewKt.onClick$default(g111.viewSettingAppDetail, 0L, 0, false, false, false, a010, 0x1F, null);
        g1 g112 = this.o();
        A.checkNotNullExpressionValue(g112.viewSettingAppInfo, "viewSettingAppInfo");
        A0 a011 = new A0(this, 11);
        ViewKt.onClick$default(g112.viewSettingAppInfo, 0L, 0, false, false, false, a011, 0x1F, null);
        g1 g113 = this.o();
        A.checkNotNullExpressionValue(g113.viewSettingDeleteCache, "viewSettingDeleteCache");
        A0 a012 = new A0(this, 12);
        ViewKt.onClick$default(g113.viewSettingDeleteCache, 0L, 0, false, false, false, a012, 0x1F, null);
        g1 g114 = this.o();
        A.checkNotNullExpressionValue(g114.viewSettingNightMode, "viewSettingNightMode");
        A0 a013 = new A0(this, 13);
        ViewKt.onClick$default(g114.viewSettingNightMode, 0L, 0, false, false, false, a013, 0x1F, null);
        g1 g115 = this.o();
        A.checkNotNullExpressionValue(g115.viewSettingBoard, "viewSettingBoard");
        A0 a014 = new A0(this, 14);
        ViewKt.onClick$default(g115.viewSettingBoard, 0L, 0, false, false, false, a014, 0x1F, null);
        g1 g116 = this.o();
        A.checkNotNullExpressionValue(g116.viewSettingPrivate, "viewSettingPrivate");
        A0 a015 = new A0(this, 15);
        ViewKt.onClick$default(g116.viewSettingPrivate, 0L, 0, false, false, false, a015, 0x1F, null);
        g1 g117 = this.o();
        A.checkNotNullExpressionValue(g117.viewSettingDisplayLanguage, "viewSettingDisplayLanguage");
        A0 a016 = new A0(this, 16);
        ViewKt.onClick$default(g117.viewSettingDisplayLanguage, 0L, 0, false, false, false, a016, 0x1F, null);
        g1 g118 = this.o();
        A.checkNotNullExpressionValue(g118.viewSettingLogout, "viewSettingLogout");
        A0 a017 = new A0(this, 17);
        ViewKt.onClick$default(g118.viewSettingLogout, 0L, 0, false, false, false, a017, 0x1F, null);
        int v = SettingManager.INSTANCE.getMainStartTab().ordinal();
        int v1 = SettingManager.INSTANCE.getMyCafeDefaultTab().ordinal();
        int v2 = SettingManager.getMyFeedDefaultTab();
        GeneralSettingValueItemView generalSettingValueItemView0 = this.o().viewSettingStartPage;
        String[] arr_s = this.x;
        if(arr_s == null) {
            A.throwUninitializedPropertyAccessException("mainStartTabList");
            arr_s = null;
        }
        generalSettingValueItemView0.setValue(arr_s[v]);
        GeneralSettingValueItemView generalSettingValueItemView1 = this.o().viewSettingMyCafeDefaultTab;
        String[] arr_s1 = this.y;
        if(arr_s1 == null) {
            A.throwUninitializedPropertyAccessException("myCafeDefaultTabList");
            arr_s1 = null;
        }
        generalSettingValueItemView1.setValue(arr_s1[v1]);
        GeneralSettingValueItemView generalSettingValueItemView2 = this.o().viewSettingMyFeedDefaultTab;
        String[] arr_s2 = this.z;
        if(arr_s2 == null) {
            A.throwUninitializedPropertyAccessException("myFeedDefaultTabList");
            arr_s2 = null;
        }
        generalSettingValueItemView2.setValue(arr_s2[v2]);
        int v3 = SettingManager.getNightMode();
        GeneralSettingValueItemView generalSettingValueItemView3 = this.o().viewSettingNightMode;
        String[] arr_s3 = this.A;
        if(arr_s3 == null) {
            A.throwUninitializedPropertyAccessException("nightModeList");
            arr_s3 = null;
        }
        generalSettingValueItemView3.setValue(arr_s3[v3]);
        Language settingFragment$Language0 = SettingFragment.n();
        g1 g119 = this.o();
        String s = this.getString(settingFragment$Language0.getStrResId());
        A.checkNotNullExpressionValue(s, "getString(...)");
        g119.viewSettingDisplayLanguage.setValue(s);
        if(!SettingManager.isLockScreenSetting()) {
            v4 = Z0.SettingFragment_unuse_lock;
        }
        else if(SettingManager.isLockScreenUseFingerPrint()) {
            v4 = Z0.SettingFragment_use_fingerprint;
        }
        else {
            v4 = Z0.SettingFragment_use_password;
        }
        this.o().viewSettingPrivate.setValue(v4);
        FlowKt.launchWithLifecycle$default(this.p().getLoginStateFlow(), this, null, new SettingFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getVersionStateFlow(), this, null, new SettingFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getUiEvent(), this, null, new SettingFragment.observeViewModel.3(this, null), 2, null);
        this.p().getInitInfo();
    }

    public final SettingViewModel p() {
        return (SettingViewModel)this.r.getValue(this, SettingFragment.D[1]);
    }

    public final void q(DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s, int v, String s) {
        androidx.fragment.app.O o0 = this.getActivity();
        if(o0 != null) {
            new m(o0, 0, 2, null).setTitle(s).setAdapter(db.m.Companion.create(o0, arr_s, v), dialogInterface$OnClickListener0).show();
        }
    }
}


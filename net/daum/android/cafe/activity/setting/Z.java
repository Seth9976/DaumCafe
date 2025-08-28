package net.daum.android.cafe.activity.setting;

import Bb.m;
import Ib.e0;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.activity.result.f;
import db.o;
import j.p;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.G;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.dao.base.CafeServerType;
import net.daum.android.cafe.dao.base.TableServerType;
import net.daum.android.cafe.dao.base.a;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.external.retrofit.e;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.U;
import net.daum.android.cafe.util.setting.DevMode;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.setting.l;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.setting.general.GeneralSettingCheckBoxItemView;
import net.daum.android.cafe.widget.setting.general.GeneralSettingValueItemView;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\u001A\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u001E2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\b\u0010(\u001A\u00020&H\u0002J\u0010\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u0019H\u0002J\b\u0010,\u001A\u00020&H\u0002J\b\u0010-\u001A\u00020&H\u0002J\b\u0010.\u001A\u00020&H\u0002J\b\u0010/\u001A\u00020&H\u0002J\b\u00100\u001A\u00020&H\u0002J\b\u00101\u001A\u00020&H\u0002J7\u00102\u001A\u00020&2\f\u00103\u001A\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u00104\u001A\u0002052\b\b\u0001\u00106\u001A\u0002052\b\u00107\u001A\u0004\u0018\u00010\u0014H\u0002\u00A2\u0006\u0002\u00108J+\u00109\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030:2\f\u00103\u001A\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u00104\u001A\u000205H\u0002\u00A2\u0006\u0002\u0010;J\b\u0010<\u001A\u00020&H\u0002J\b\u0010=\u001A\u00020&H\u0002J\u0010\u0010>\u001A\u00020&2\u0006\u0010?\u001A\u000205H\u0002J\b\u0010@\u001A\u00020&H\u0002J\b\u0010A\u001A\u00020BH\u0002J\b\u0010C\u001A\u00020&H\u0002J\u0010\u0010D\u001A\u00020&2\u0006\u0010E\u001A\u00020*H\u0002J\b\u0010F\u001A\u00020&H\u0002J\b\u0010G\u001A\u00020&H\u0002J\u0018\u0010H\u001A\u00020&2\u0006\u0010I\u001A\u00020J2\u0006\u0010K\u001A\u00020\u0019H\u0002J\b\u0010L\u001A\u00020&H\u0002J\b\u0010M\u001A\u00020&H\u0002J\b\u0010N\u001A\u00020&H\u0002J+\u0010O\u001A\u00020&2\u0006\u0010P\u001A\u0002052\f\u0010Q\u001A\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010R\u001A\u00020SH\u0016\u00A2\u0006\u0002\u0010TJ\u0012\u0010U\u001A\u00020\u00192\b\u0010V\u001A\u0004\u0018\u00010WH\u0002J\b\u0010X\u001A\u00020&H\u0016R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001A\u00020\u00058BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0007\u0010\bR\u001E\u0010\t\u001A\u00020\n8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0014X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.\u00A2\u0006\u0004\n\u0002\u0010\u001AR\u0016\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.\u00A2\u0006\u0004\n\u0002\u0010\u001AR\u0016\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082.\u00A2\u0006\u0004\n\u0002\u0010\u001A\u00A8\u0006Z"}, d2 = {"Lnet/daum/android/cafe/activity/setting/LabSettingFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "_binding", "Lnet/daum/android/cafe/databinding/FragmentLabSettingBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentLabSettingBinding;", "fileUtil", "Lnet/daum/android/cafe/util/FileUtil;", "getFileUtil", "()Lnet/daum/android/cafe/util/FileUtil;", "setFileUtil", "(Lnet/daum/android/cafe/util/FileUtil;)V", "selectCustomFontResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "cafeApiUrlDialogChangeListener", "Landroid/content/DialogInterface$OnClickListener;", "tableApiUrlDialogChangeListener", "devModeDialogChangeListener", "cafeApiUrlList", "", "", "[Ljava/lang/String;", "tableApiUrlList", "devModeArray", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initOnClick", "isFontFile", "", "filename", "initUseHomeAnimationSetting", "initDebugModeSetting", "initCafeApiUrlSetting", "initTableApiUrlSetting", "initDevModeSetting", "initCustomFontSetting", "showSelectDialog", "items", "position", "", "resId", "onClickListener", "([Ljava/lang/String;IILandroid/content/DialogInterface$OnClickListener;)V", "getShareAdapter", "Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "([Ljava/lang/String;I)Lnet/daum/android/cafe/view/base/BaseArrayAdapter;", "onClickSelectCafeApiUrl", "onClickSelectTableApiUrl", "changeCafeApiUrl", "which", "showCustomApiUrlDialog", "crateInputField", "Landroid/widget/EditText;", "onClickSelectDevMode", "setHomeAnimation", "isChecked", "onManageUserData", "openHistoryFragment", "addNewFragment", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "setCustomizeFont", "startFontFileFromSDCard", "loadFileBrowser", "onRequestPermissionsResult", "requestCode", "permissions", "grantResults", "", "(I[Ljava/lang/String;[I)V", "copyToFontFolder", "uri", "Landroid/net/Uri;", "onDestroyView", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class z extends q {
    public static final int $stable = 0;
    public static final y Companion = null;
    public static final String TAG = null;
    public static final String WEB_KNOWN_FONT_FILE_NAME = "NanumBarunGothicLight.otf";
    public U fileUtil;
    public e0 m;
    public final f n;
    public w o;
    public v p;
    public v q;
    public String[] r;
    public String[] s;
    public String[] t;

    static {
        z.Companion = new y(null);
        z.$stable = 8;
        String s = z.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        z.TAG = s;
    }

    public z() {
        super();
        f f0 = this.registerForActivityResult(new p(), new u(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.n = f0;
    }

    public final U getFileUtil() {
        U u0 = this.fileUtil;
        if(u0 != null) {
            return u0;
        }
        A.throwUninitializedPropertyAccessException("fileUtil");
        return null;
    }

    public final void m(int v) {
        e0 e00 = this.m;
        A.checkNotNull(e00);
        GeneralSettingValueItemView generalSettingValueItemView0 = e00.viewSettingCafeApiUrl;
        String[] arr_s = this.r;
        if(arr_s == null) {
            A.throwUninitializedPropertyAccessException("cafeApiUrlList");
            arr_s = null;
        }
        generalSettingValueItemView0.setValue(arr_s[v]);
        CafeServerType cafeServerType0 = CafeServerType.Companion.get(v);
        b.INSTANCE.setCafeServer(cafeServerType0);
        e.INSTANCE.setBaseServerChanged(true);
        x0.showToast(this.getActivity(), this.getString(Z0.LabSettingFragment_cafe_api_url_toast, new Object[]{a.INSTANCE.getCafeUrl()}));
    }

    public final void n() {
        int v = CafeServerType.CUSTOM.ordinal();
        CafeServerType[] arr_cafeServerType = CafeServerType.values();
        ArrayList arrayList0 = new ArrayList(arr_cafeServerType.length);
        for(int v1 = 0; v1 < arr_cafeServerType.length; ++v1) {
            arrayList0.add(arr_cafeServerType[v1].name());
        }
        String[] arr_s = (String[])arrayList0.toArray(new String[0]);
        this.r = arr_s;
        String[] arr_s1 = null;
        if(arr_s == null) {
            A.throwUninitializedPropertyAccessException("cafeApiUrlList");
            arr_s = null;
        }
        String[] arr_s2 = this.r;
        if(arr_s2 == null) {
            A.throwUninitializedPropertyAccessException("cafeApiUrlList");
            arr_s2 = null;
        }
        b b0 = b.INSTANCE;
        arr_s[v] = G.trimIndent(("\n            " + arr_s2[v] + "\n            (" + b0.getCustomCafeServerPrefix() + ")\n            "));
        e0 e00 = this.m;
        A.checkNotNull(e00);
        GeneralSettingValueItemView generalSettingValueItemView0 = e00.viewSettingCafeApiUrl;
        String[] arr_s3 = this.r;
        if(arr_s3 == null) {
            A.throwUninitializedPropertyAccessException("cafeApiUrlList");
        }
        else {
            arr_s1 = arr_s3;
        }
        generalSettingValueItemView0.setValue(arr_s1[b0.getCafeServer().ordinal()]);
        this.o = new w(v, this);
    }

    public final void o() {
        if(this.getActivity() != null && this.requireActivity().isFinishing()) {
            return;
        }
        EditText editText0 = new EditText(this.getContext());
        editText0.setText(b.INSTANCE.getCustomCafeServerPrefix());
        editText0.setSingleLine();
        AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(this.getActivity());
        alertDialog$Builder0.setTitle("사용자 정의").setView(editText0).setMessage("입력하신 주소로 API를 요청합니다.\n서버의 도메인을 입력해주세요([ ] 부분만 입력하시면 됩니다)\nEX1) https://[api.m.cafe].daum.net/mcafe/api/ \nEX2) https://[cbt1-cafe-app-api.dev].daum.net/mcafe/api/ \n").setPositiveButton("저장", new m(18, editText0, this));
        alertDialog$Builder0.show();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        e0 e00 = e0.inflate(layoutInflater0);
        this.m = e00;
        A.checkNotNull(e00);
        View view0 = e00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        this.m = null;
        super.onDestroyView();
    }

    @Override  // androidx.fragment.app.J
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        if(v != RequestCode.SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE.getCode()) {
            return;
        }
        if(arr_v[0] == 0) {
            Intent intent0 = new Intent("android.intent.action.GET_CONTENT");
            intent0.setType("*/*");
            intent0.putExtra("android.intent.extra.LOCAL_ONLY", true);
            this.n.launch(intent0);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        e0 e00 = this.m;
        A.checkNotNull(e00);
        A.checkNotNullExpressionValue(e00.llDebugOnlyOptions, "llDebugOnlyOptions");
        int v = 8;
        int v1 = net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse() ? 0 : 8;
        e00.llDebugOnlyOptions.setVisibility(v1);
        if(net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse()) {
            this.n();
            TableServerType[] arr_tableServerType = TableServerType.values();
            ArrayList arrayList0 = new ArrayList(arr_tableServerType.length);
            for(int v2 = 0; v2 < arr_tableServerType.length; ++v2) {
                arrayList0.add(arr_tableServerType[v2].name());
            }
            this.s = (String[])arrayList0.toArray(new String[0]);
            e0 e01 = this.m;
            A.checkNotNull(e01);
            GeneralSettingValueItemView generalSettingValueItemView0 = e01.viewSettingTableApiUrl;
            String[] arr_s = this.s;
            String[] arr_s1 = null;
            if(arr_s == null) {
                A.throwUninitializedPropertyAccessException("tableApiUrlList");
                arr_s = null;
            }
            generalSettingValueItemView0.setValue(arr_s[b.INSTANCE.getTableServer().ordinal()]);
            this.p = new v(1, this);
            DevMode[] arr_devMode = DevMode.values();
            ArrayList arrayList1 = new ArrayList(arr_devMode.length);
            for(int v3 = 0; v3 < arr_devMode.length; ++v3) {
                arrayList1.add(arr_devMode[v3].name());
            }
            this.t = (String[])arrayList1.toArray(new String[0]);
            e0 e02 = this.m;
            A.checkNotNull(e02);
            GeneralSettingValueItemView generalSettingValueItemView1 = e02.viewSettingDevMode;
            String[] arr_s2 = this.t;
            if(arr_s2 == null) {
                A.throwUninitializedPropertyAccessException("devModeArray");
            }
            else {
                arr_s1 = arr_s2;
            }
            generalSettingValueItemView1.setValue(arr_s1[SettingManager.INSTANCE.getDevMode().ordinal()]);
            this.q = new v(0, this);
            e0 e03 = this.m;
            A.checkNotNull(e03);
            GeneralSettingCheckBoxItemView generalSettingCheckBoxItemView0 = e03.cbDummyData;
            A.checkNotNullExpressionValue(generalSettingCheckBoxItemView0, "cbDummyData");
            if(l.isDev()) {
                v = 0;
            }
            generalSettingCheckBoxItemView0.setVisibility(v);
            if(l.isDev()) {
                e0 e04 = this.m;
                A.checkNotNull(e04);
                boolean z = SettingManager.getUseMockServerDummyData();
                e04.cbDummyData.setChecked(z);
                net.daum.android.cafe.activity.setting.a a0 = new net.daum.android.cafe.activity.setting.a(4);
                e04.cbDummyData.setOnCheckChanged(a0);
            }
        }
        if(SettingManager.isUseCustomizeFont()) {
            e0 e05 = this.m;
            A.checkNotNull(e05);
            e05.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_used);
            e0 e06 = this.m;
            A.checkNotNull(e06);
            String s = String.format("%s : %s\n%s", Arrays.copyOf(new Object[]{this.getText(Z0.LabSettingFragment_use_customize_font_name), SettingManager.getCustomFontName(), this.getText(Z0.LabSettingFragment_use_customize_font_desc)}, 3));
            A.checkNotNullExpressionValue(s, "format(...)");
            e06.viewSettingCustomFont.setDescription(s);
        }
        else {
            e0 e07 = this.m;
            A.checkNotNull(e07);
            e07.viewSettingCustomFont.setValue(Z0.LabSettingFragment_use_customize_font_default);
            e0 e08 = this.m;
            A.checkNotNull(e08);
            e08.viewSettingCustomFont.setDescription(Z0.LabSettingFragment_use_customize_font_desc);
        }
        e0 e09 = this.m;
        A.checkNotNull(e09);
        boolean z1 = SettingManager.isUseHomeAnimation();
        e09.viewSettingLayoutUseHomeAnimation.setChecked(z1);
        e0 e010 = this.m;
        A.checkNotNull(e010);
        E e0 = new E(this, 2);
        e010.viewSettingLayoutUseHomeAnimation.setOnCheckChanged(e0);
        e0 e011 = this.m;
        A.checkNotNull(e011);
        x x0 = new x(0, this);
        e011.viewSettingManageUserData.setOnClickListener(x0);
        e0 e012 = this.m;
        A.checkNotNull(e012);
        x x1 = new x(1, this);
        e012.viewSettingCustomFont.setOnClickListener(x1);
        e0 e013 = this.m;
        A.checkNotNull(e013);
        x x2 = new x(2, this);
        e013.viewUseHistoryMore.setOnClickListener(x2);
        e0 e014 = this.m;
        A.checkNotNull(e014);
        boolean z2 = SettingManager.getUseHistory();
        e014.cbUseHistory.setChecked(z2);
        e0 e015 = this.m;
        A.checkNotNull(e015);
        net.daum.android.cafe.activity.setting.a a1 = new net.daum.android.cafe.activity.setting.a(5);
        e015.cbUseHistory.setOnCheckChanged(a1);
        e0 e016 = this.m;
        A.checkNotNull(e016);
        x x3 = new x(3, this);
        e016.viewSettingCafeApiUrl.setOnClickListener(x3);
        e0 e017 = this.m;
        A.checkNotNull(e017);
        x x4 = new x(4, this);
        e017.viewSettingTableApiUrl.setOnClickListener(x4);
        e0 e018 = this.m;
        A.checkNotNull(e018);
        x x5 = new x(5, this);
        e018.viewSettingDevMode.setOnClickListener(x5);
        e0 e019 = this.m;
        A.checkNotNull(e019);
        d d0 = new d(this, 3);
        e019.cafeLayout.setOnClickNavigationBarMenuListener(d0);
    }

    public final void p(int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0, String[] arr_s) {
        if(!C0.isEnableToShowDialog(this.getContext())) {
            return;
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        xd.m m0 = new xd.m(context0, 0, 2, null).setTitle(v1);
        db.m m1 = new db.m();
        m1.initialize(this.getActivity(), o.getBuilder());
        m1.setItem(arr_s);
        m1.setSelectedPosition(v);
        m0.setAdapter(m1, dialogInterface$OnClickListener0).show();
    }

    public final void setFileUtil(U u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.fileUtil = u0;
    }
}


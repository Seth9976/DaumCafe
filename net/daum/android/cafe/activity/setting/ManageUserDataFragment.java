package net.daum.android.cafe.activity.setting;

import G7.j;
import U7.p;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.F;
import androidx.lifecycle.G;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeRepositoryCleaner;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import y7.c;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001D2\u00020\u0001:\u0002\u001C\u001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001A\u00020\tH\u0002J&\u0010\n\u001A\u0004\u0018\u00010\u00072\u0006\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0011\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\u0013H\u0002J\u001A\u0010\u0014\u001A\u00020\t2\u0006\u0010\u0015\u001A\u00020\u00072\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001A\u00020\u0018J\u0006\u0010\u0019\u001A\u00020\u0000J\u0006\u0010\u001A\u001A\u00020\tJ\b\u0010\u001B\u001A\u00020\tH\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "cafeLayout", "Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "contentView", "Landroid/view/View;", "afterSetContentView", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initItem", "itemWrapper", "Landroid/widget/LinearLayout;", "onViewCreated", "view", "findViewById", "id", "", "build", "doAfterViews", "initListener", "Type", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ManageUserDataFragment extends CafeBaseFragment {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "Landroid/view/View$OnClickListener;", "", "title", "", "<init>", "(Ljava/lang/String;II)V", "getTitle", "()I", "Notification_Read_Data", "Notice_Link_Move_Data", "Tutorial_Shown_Data", "User_Data_All_Clear", "Local_AppHome_Data", "Server_AppHome_Data", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class Type extends Enum implements View.OnClickListener {
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.Local_AppHome_Data", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class Local_AppHome_Data extends Type {
            public Local_AppHome_Data(String s, int v) {
                super(s, v, Z0.manage_user_data_local_apphome, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                F f0 = ViewTreeLifecycleOwner.get(view0);
                if(f0 != null) {
                    LifecycleCoroutineScope lifecycleCoroutineScope0 = G.getLifecycleScope(f0);
                    if(lifecycleCoroutineScope0 != null) {
                        l.launch$default(lifecycleCoroutineScope0, null, null, new p(null) {
                            final View $v;
                            int label;

                            {
                                this.$v = view0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.activity.setting.ManageUserDataFragment.Type.Local_AppHome_Data.onClick.1(this.$v, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.activity.setting.ManageUserDataFragment.Type.Local_AppHome_Data.onClick.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        AppHomeRepositoryCleaner appHomeRepositoryCleaner0 = new AppHomeRepositoryCleaner();
                                        this.label = 1;
                                        if(appHomeRepositoryCleaner0.invoke(this) == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                x0.showToast(this.$v.getContext(), this.$v.getResources().getText(Z0.manage_user_data_local_apphome) + " 가 삭제되었습니다.");
                                return L.INSTANCE;
                            }
                        }, 3, null);
                    }
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.Notice_Link_Move_Data", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class Notice_Link_Move_Data extends Type {
            public Notice_Link_Move_Data(String s, int v) {
                super(s, v, Z0.manage_user_data_webview, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                DataStoreManager.removeStrings(new String[]{"closeEventToday", "closeEventToday"});
                x0.showToast(view0.getContext(), view0.getResources().getText(Z0.manage_user_data_webview) + " 가 삭제되었습니다.");
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.Notification_Read_Data", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class Notification_Read_Data extends Type {
            public Notification_Read_Data(String s, int v) {
                super(s, v, Z0.manage_user_data_top_noti_read, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                DataStoreManager.removeString("appLatestNoticeURL");
                Context context0 = view0.getContext();
                Resources resources0 = view0.getResources();
                x0.showToast(context0, (resources0 == null ? null : resources0.getText(Z0.manage_user_data_top_noti_read)) + " 가 삭제되었습니다.");
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.Server_AppHome_Data", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class Server_AppHome_Data extends Type {
            public Server_AppHome_Data(String s, int v) {
                super(s, v, Z0.manage_user_data_server_apphome, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                v.getCafeApi().deleteAppHome((z0.isTablet() ? "pad" : "phone")).subscribeOn(j.newThread()).observeOn(c.mainThread()).subscribe(new J(view0));
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.Tutorial_Shown_Data", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class Tutorial_Shown_Data extends Type {
            public Tutorial_Shown_Data(String s, int v) {
                super(s, v, Z0.manage_user_data_tutorial, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                x0.showToast(view0.getContext(), view0.getResources().getText(Z0.manage_user_data_tutorial) + " 가 삭제되었습니다.");
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/daum/android/cafe/activity/setting/ManageUserDataFragment.Type.User_Data_All_Clear", "Lnet/daum/android/cafe/activity/setting/ManageUserDataFragment$Type;", "onClick", "", "v", "Landroid/view/View;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        static final class User_Data_All_Clear extends Type {
            public User_Data_All_Clear(String s, int v) {
                super(s, v, Z0.manage_user_data_all_claer, null);
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                A.checkNotNullParameter(view0, "v");
                SettingManager.reset();
                x0.showToast(view0.getContext(), view0.getResources().getText(Z0.manage_user_data_all_claer) + " 가 삭제되었습니다.");
            }
        }

        private static final kotlin.enums.a $ENTRIES;
        private static final Type[] $VALUES;
        public static final enum Type Local_AppHome_Data;
        public static final enum Type Notice_Link_Move_Data;
        public static final enum Type Notification_Read_Data;
        public static final enum Type Server_AppHome_Data;
        public static final enum Type Tutorial_Shown_Data;
        public static final enum Type User_Data_All_Clear;
        private final int title;

        private static final Type[] $values() [...] // Inlined contents

        static {
            Type.Notification_Read_Data = new Notification_Read_Data("Notification_Read_Data", 0);
            Type.Notice_Link_Move_Data = new Notice_Link_Move_Data("Notice_Link_Move_Data", 1);
            Type.Tutorial_Shown_Data = new Tutorial_Shown_Data("Tutorial_Shown_Data", 2);
            Type.User_Data_All_Clear = new User_Data_All_Clear("User_Data_All_Clear", 3);
            Type.Local_AppHome_Data = new Local_AppHome_Data("Local_AppHome_Data", 4);
            Type.Server_AppHome_Data = new Server_AppHome_Data("Server_AppHome_Data", 5);
            Type[] arr_manageUserDataFragment$Type = {Type.Notification_Read_Data, Type.Notice_Link_Move_Data, Type.Tutorial_Shown_Data, Type.User_Data_All_Clear, Type.Local_AppHome_Data, Type.Server_AppHome_Data};
            Type.$VALUES = arr_manageUserDataFragment$Type;
            A.checkNotNullParameter(arr_manageUserDataFragment$Type, "entries");
            Type.$ENTRIES = new EnumEntriesList(arr_manageUserDataFragment$Type);
        }

        private Type(String s, int v, int v1) {
            super(s, v);
            this.title = v1;
        }

        public Type(String s, int v, int v1, s s1) {
            this(s, v, v1);
        }

        public static kotlin.enums.a getEntries() {
            return Type.$ENTRIES;
        }

        public final int getTitle() {
            return this.title;
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
            return (Type[])Type.$VALUES.clone();
        }
    }

    public static final int $stable;
    public static final I Companion;
    public CafeLayout h;
    public View i;
    public static final String j;

    static {
        ManageUserDataFragment.Companion = new I(null);
        ManageUserDataFragment.$stable = 8;
        String s = ManageUserDataFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        ManageUserDataFragment.j = s;
    }

    public ManageUserDataFragment() {
        super();
    }

    public static final String access$getTAG$cp() {
        return ManageUserDataFragment.j;
    }

    public final ManageUserDataFragment build() {
        return new ManageUserDataFragment();
    }

    public final void doAfterViews() {
        CafeLayout cafeLayout0 = this.h;
        A.checkNotNull(cafeLayout0);
        cafeLayout0.setOnClickNavigationBarMenuListener(new net.daum.android.cafe.activity.setting.d(this, 5));
    }

    public final View findViewById(int v) {
        View view0 = this.i;
        if(view0 == null) {
            return null;
        }
        A.checkNotNull(view0);
        return view0.findViewById(v);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.i = view0;
        if(view0 == null) {
            View view1 = layoutInflater0.inflate(V0.fragment_manage_user_data, viewGroup0, false);
            this.i = view1;
            View view2 = view1 == null ? null : view1.findViewById(T0.fragment_manage_user_data_content_wrapper);
            A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.LinearLayout");
            for(Object object0: Type.getEntries()) {
                View view3 = layoutInflater0.inflate(V0.fragment_manage_user_data_item, ((LinearLayout)view2), false);
                View view4 = view3.findViewById(T0.fragment_manage_user_data_delete_title);
                A.checkNotNull(view4, "null cannot be cast to non-null type android.widget.TextView");
                int v = Z0.management_title_delete;
                ((TextView)view4).setText(z.getTemplateMessage(this.getContext(), v, new String[]{this.getText(((Type)object0).getTitle()).toString()}));
                view3.findViewById(T0.fragment_manage_data_layout_delete).setOnClickListener(((Type)object0));
                ((LinearLayout)view2).addView(view3);
            }
        }
        return this.i;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.h = (CafeLayout)this.findViewById(T0.cafe_layout);
        this.doAfterViews();
    }
}


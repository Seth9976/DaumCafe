package net.daum.android.cafe.v5.presentation.screen.home.create;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import j.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.createcafe.CreateCafeActivity;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0010\u001A\u00020\u0011H\u0017¢\u0006\u0002\u0010\u0012J\u001A\u0010\u0013\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001A\u00020\u0011H\u0002J\u0006\u0010\u0019\u001A\u00020\u0011J\b\u0010\u001A\u001A\u00020\u0011H\u0002J\b\u0010\u001B\u001A\u00020\u001CH\u0002J\u0018\u0010\"\u001A\u00020\u00112\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001E\u0010\n\u001A\u00020\u000B8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u001C\u0010\u001D\u001A\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001F0\u001F0\u001EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001C\u0010!\u001A\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001F0\u001F0\u001EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/home/create/CreateGuideFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/home/create/CreateGuideViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/home/create/CreateGuideViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initUserStatusEventCollector", "createTable", "createCafe", "collectCheckCreateTableFeature", "Lkotlinx/coroutines/Job;", "onResultForCreateCafe", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onResultForCreateTable", "putExtraAndFinish", "result", "Landroidx/activity/result/ActivityResult;", "moveToTab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreateGuideFragment extends q {
    public static final int $stable = 0;
    public static final b Companion = null;
    public static final String EXTRA_MOVE_TO_TAB = "EXTRA_MOVE_TO_TAB";
    public final CreateGuideFragment.special..inlined.cafeViewModels.default.1 u;
    public y userStatusEventCollector;
    public final f v;
    public final f w;
    public static final z[] x;

    static {
        CreateGuideFragment.x = new z[]{com.google.common.base.z.t(CreateGuideFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/home/create/CreateGuideViewModel;", 0)};
        CreateGuideFragment.Companion = new b(null);
        CreateGuideFragment.$stable = 8;
    }

    public CreateGuideFragment() {
        super();
        O o0 = new O(this);
        this.u = new CreateGuideFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        f f0 = this.registerForActivityResult(new p(), new a(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.v = f0;
        f f1 = this.registerForActivityResult(new p(), new a(this, 1));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.w = f1;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC84F1717);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.a() {
                    {
                        super(0, object0, CreateGuideFragment.class, "finish", "finish()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        ((CreateGuideFragment)this.receiver).f();
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z1 = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.a() {
                    {
                        super(0, object0, CreateGuideFragment.class, "createCafe", "createCafe()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        CreateGuideFragment.access$createCafe(((CreateGuideFragment)this.receiver));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z2 = ((s)o1).changedInstance(this);
            Object object2 = ((s)o1).rememberedValue();
            if(z2 || object2 == o.Companion.getEmpty()) {
                object2 = new U7.a() {
                    {
                        super(0, object0, CreateGuideFragment.class, "createTable", "createTable()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        ((CreateGuideFragment)this.receiver).createTable();
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            l.CreateGuideScreen(((U7.a)object0), ((U7.a)object1), ((U7.a)object2), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 13));
        }
    }

    public static final void access$createCafe(CreateGuideFragment createGuideFragment0) {
        createGuideFragment0.getClass();
        Intent intent0 = new Intent(createGuideFragment0.requireContext(), CreateCafeActivity.class);
        createGuideFragment0.v.launch(intent0);
    }

    public static final f access$getOnResultForCreateTable$p(CreateGuideFragment createGuideFragment0) {
        return createGuideFragment0.w;
    }

    public final void createTable() {
        ((CreateGuideViewModel)this.u.getValue(this, CreateGuideFragment.x[0])).checkCreateTableAndRequestUserStatus();
    }

    public final y getUserStatusEventCollector() {
        y y0 = this.userStatusEventCollector;
        if(y0 != null) {
            return y0;
        }
        A.throwUninitializedPropertyAccessException("userStatusEventCollector");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        FlowKt.launchWithLifecycle$default(((CreateGuideViewModel)this.u.getValue(this, CreateGuideFragment.x[0])).getCheckCreateTableFeatureFlow().getReadyToCreateTableEvent(), this, null, new CreateGuideFragment.collectCheckCreateTableFeature.1.1(this, null), 2, null);
        this.getUserStatusEventCollector().setListener(new c(this));
    }

    public final void p(ActivityResult activityResult0, MainTab mainTab0) {
        if(activityResult0.getResultCode() == -1) {
            androidx.fragment.app.O o0 = this.getActivity();
            if(o0 != null) {
                Intent intent0 = new Intent();
                intent0.putExtra("EXTRA_MOVE_TO_TAB", mainTab0);
                o0.setResult(-1, intent0);
            }
            this.f();
        }
    }

    public final void setUserStatusEventCollector(y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.userStatusEventCollector = y0;
    }
}


package net.daum.android.cafe.activity;

import U7.l;
import U7.p;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.G;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.fragment.app.Q0;
import androidx.lifecycle.Lifecycle.State;
import com.kakao.tiara.data.Meta;
import com.kakao.tiara.data.Search;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.Y;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.M;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.i;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.W;

@Metadata(d1 = {"\u0000\u00C8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001F\u001A\u00020\u00132\u0006\u0010 \u001A\u00020!H\u0016J\u0012\u0010\"\u001A\u00020\u00132\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J&\u0010%\u001A\u0004\u0018\u00010&2\u0006\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\u001A\u0010+\u001A\u00020\u00132\u0006\u0010,\u001A\u00020&2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\u0012\u0010-\u001A\u00020\u00132\b\u0010#\u001A\u0004\u0018\u00010$H\u0017J\b\u0010.\u001A\u00020\u0013H\u0016J\b\u0010/\u001A\u00020\u0013H\u0016J\b\u00100\u001A\u00020\u0013H\u0016J\b\u00101\u001A\u00020\u0013H\u0016J\b\u00102\u001A\u00020\u0013H\u0016J\b\u00103\u001A\u00020\u0013H\u0016J\b\u00104\u001A\u00020\u0013H\u0002J\u0006\u00105\u001A\u00020\u0013J\u0010\u00106\u001A\u00020\u00132\u0006\u00107\u001A\u00020\u0019H\u0016J\b\u00108\u001A\u00020\u0013H\u0016J\u0010\u00109\u001A\u00020\u00132\u0006\u0010:\u001A\u00020$H\u0016J\"\u0010;\u001A\u00020\u00132\u0006\u0010<\u001A\u00020=2\u0006\u0010>\u001A\u00020=2\b\u0010?\u001A\u0004\u0018\u00010@H\u0017J\u0006\u0010A\u001A\u00020\u0013J\b\u0010B\u001A\u00020\u001CH\u0016J\b\u0010C\u001A\u00020\u0013H\u0004J\u0006\u0010D\u001A\u00020\u0013J\b\u0010E\u001A\u00020\u0013H\u0014J\b\u0010F\u001A\u00020\u0013H\u0004J\b\u0010G\u001A\u00020\u0013H\u0004J\u0012\u0010H\u001A\u0004\u0018\u00010\u00012\u0006\u0010I\u001A\u00020=H\u0004J@\u0010J\u001A\u00020\u00132\u0006\u0010K\u001A\u00020L2\n\b\u0002\u0010M\u001A\u0004\u0018\u00010N2\n\b\u0002\u0010O\u001A\u0004\u0018\u00010P2\u0016\b\u0002\u0010Q\u001A\u0010\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020S\u0018\u00010RH\u0004J \u0010T\u001A\u00020\u00132\n\b\u0002\u0010Q\u001A\u0004\u0018\u00010U2\n\b\u0002\u0010V\u001A\u0004\u0018\u00010WH\u0004J\"\u0010X\u001A\u00020\u00132\n\b\u0002\u0010Y\u001A\u0004\u0018\u00010Z2\u0006\u0010K\u001A\u00020L2\u0006\u0010Q\u001A\u00020UJ\u000E\u0010[\u001A\u00020\u00132\u0006\u0010Q\u001A\u00020UJ7\u0010\\\u001A\u00020]2\b\b\u0002\u0010^\u001A\u00020\u00192 \u0010_\u001A\u001C\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011j\u0002`\u0015\u00A2\u0006\u0002\u0010`J7\u0010a\u001A\u00020\u00132\b\b\u0002\u0010^\u001A\u00020\u00192 \u0010_\u001A\u001C\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011j\u0002`\u0015\u00A2\u0006\u0002\u0010bJ\u000E\u0010a\u001A\u00020\u00132\u0006\u0010_\u001A\u00020]J\n\u0010c\u001A\u00020\u0013*\u00020dR\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001A\u0004\u0018\u00010\bX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0016\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER.\u0010\u000F\u001A\"\u0012\u001E\u0012\u001C\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011j\u0002`\u00150\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u0019X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001C@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E\u00A8\u0006e"}, d2 = {"Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Landroidx/fragment/app/Fragment;", "Lnet/daum/android/cafe/activity/OnClickCheckable;", "<init>", "()V", "attachedActivity", "Landroidx/fragment/app/FragmentActivity;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "runnableFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "Lnet/daum/android/cafe/extension/CafeSuspendAction;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mLastClickTime", "", "usageStartTimeMillis", "value", "", "isFirstOnResume", "()Z", "onAttach", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onDestroyView", "startScreen", "finishScreen", "usageView", "duration", "onDetach", "onSaveInstanceState", "outState", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "remove", "isBlockedOnClick", "setAlreadyOnResume", "forcePageView", "onActivityBackPressed", "onForceBackPressed", "finish", "getFragmentByTagInPagerAdapter", "position", "clickCode", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "search", "Lcom/kakao/tiara/data/Search;", "clickInfo", "Lnet/daum/android/cafe/external/tiara/TiaraClickInfo;", "customProps", "", "", "pageView", "Lnet/daum/android/cafe/external/tiara/CustomProps;", "pageMeta", "Lcom/kakao/tiara/data/Meta;", "clickUserAction", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "viewImpUserAction", "runnableSafely", "Ljava/lang/Runnable;", "delayMillis", "action", "(JLkotlin/jvm/functions/Function1;)Ljava/lang/Runnable;", "runSafely", "(JLkotlin/jvm/functions/Function1;)V", "addToDispose", "Lio/reactivex/disposables/Disposable;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class CafeBaseFragment extends J implements f {
    public static final int $stable = 8;
    public O b;
    public final kotlinx.coroutines.flow.O c;
    public final a d;
    public long e;
    public long f;
    public boolean g;

    public CafeBaseFragment() {
        super();
        this.c = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        this.d = new a();
        this.g = true;
    }

    public final void addToDispose(b b0) {
        A.checkNotNullParameter(b0, "<this>");
        this.d.add(b0);
    }

    public static void clickCode$default(CafeBaseFragment cafeBaseFragment0, Layer layer0, Search search0, i i0, Map map0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickCode");
        }
        if((v & 2) != 0) {
            search0 = null;
        }
        if((v & 4) != 0) {
            i0 = null;
        }
        if((v & 8) != 0) {
            map0 = null;
        }
        cafeBaseFragment0.getClass();
        A.checkNotNullParameter(layer0, "layer");
        TiaraSectionKt.clickCode(cafeBaseFragment0.i(), layer0, search0, i0, map0);
    }

    public final void clickUserAction(Page page0, Layer layer0, c c0) {
        A.checkNotNullParameter(layer0, "layer");
        A.checkNotNullParameter(c0, "customProps");
        s.clickUserAction(this.i(), page0, layer0, c0);
    }

    public static void clickUserAction$default(CafeBaseFragment cafeBaseFragment0, Page page0, Layer layer0, c c0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickUserAction");
        }
        if((v & 1) != 0) {
            page0 = null;
        }
        cafeBaseFragment0.clickUserAction(page0, layer0, c0);
    }

    public final void f() {
        O o0 = this.getActivity();
        if(o0 != null) {
            o0.finish();
        }
    }

    public final void finishScreen() {
        if(this.f > 0L) {
            this.usageView(System.currentTimeMillis() - this.f);
            this.f = 0L;
        }
    }

    public final void forcePageView() {
        n n0 = this.i();
        if(n0 != null) {
            t.pageView(n0.getSection(), n0.getPage());
        }
    }

    public final J g(int v) {
        return this.getChildFragmentManager().findFragmentByTag("f" + v);
    }

    public G h() {
        return null;
    }

    public n i() {
        return null;
    }

    @Override  // net.daum.android.cafe.activity.f
    public boolean isBlockedOnClick() {
        if(SystemClock.uptimeMillis() - this.e <= 600L) {
            return true;
        }
        this.e = SystemClock.uptimeMillis();
        return false;
    }

    public final boolean isFirstOnResume() {
        return this.g;
    }

    public void j() {
        O o0 = this.getActivity();
        if(o0 != null) {
            OnBackPressedDispatcher onBackPressedDispatcher0 = o0.getOnBackPressedDispatcher();
            if(onBackPressedDispatcher0 != null) {
                onBackPressedDispatcher0.onBackPressed();
            }
        }
    }

    public final void k() {
        G g0 = this.h();
        if(g0 != null) {
            O o0 = this.getActivity();
            if(o0 != null) {
                OnBackPressedDispatcher onBackPressedDispatcher0 = o0.getOnBackPressedDispatcher();
                if(onBackPressedDispatcher0 != null) {
                    M.onForceBackPressed(onBackPressedDispatcher0, g0);
                }
            }
        }
    }

    @Override  // androidx.fragment.app.J
    @kotlin.f
    public void onActivityCreated(Bundle bundle0) {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onActivityCreated");
        super.onActivityCreated(bundle0);
    }

    @Override  // androidx.fragment.app.J
    @kotlin.f
    public void onActivityResult(int v, int v1, Intent intent0) {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onActivityResult " + v + ", " + v1);
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        this.b = (O)context0;
        bc.a.INSTANCE.printLifeCycleLog(((O)context0), this, "onAttach");
    }

    @Override  // androidx.fragment.app.J
    public void onCreate(Bundle bundle0) {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onCreate");
        super.onCreate(bundle0);
        G g0 = this.h();
        if(g0 != null) {
            this.requireActivity().getOnBackPressedDispatcher().addCallback(this, g0);
        }
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onCreateView");
        return super.onCreateView(layoutInflater0, viewGroup0, bundle0);
    }

    @Override  // androidx.fragment.app.J
    public void onDestroy() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onDestroy");
        super.onDestroy();
    }

    @Override  // androidx.fragment.app.J
    public void onDestroyView() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onDestroyView");
        this.finishScreen();
        this.d.dispose();
        this.g = false;
        super.onDestroyView();
    }

    @Override  // androidx.fragment.app.J
    public void onDetach() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onDetach");
        super.onDetach();
    }

    @Override  // androidx.fragment.app.J
    public void onPause() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onPause");
        super.onPause();
    }

    @Override  // androidx.fragment.app.J
    public void onResume() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onResume");
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        W.INSTANCE.screenView(s);
        super.onResume();
        n n0 = this.i();
        if(n0 != null && n0.isEnabledPV() && this.g) {
            t.pageView(n0.getSection(), n0.getPage());
            this.g = false;
        }
    }

    @Override  // androidx.fragment.app.J
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onSaveInstanceState");
        super.onSaveInstanceState(bundle0);
    }

    @Override  // androidx.fragment.app.J
    public void onStart() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onStart");
        super.onStart();
    }

    @Override  // androidx.fragment.app.J
    public void onStop() {
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onStop");
        super.onStop();
    }

    @Override  // androidx.fragment.app.J
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        bc.a.INSTANCE.printLifeCycleLog(this.b, this, "onViewCreated");
        this.g = true;
        this.f = System.currentTimeMillis();
        net.daum.android.cafe.activity.CafeBaseFragment.onViewCreated.1 cafeBaseFragment$onViewCreated$10 = new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.CafeBaseFragment.onViewCreated.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(l l0, d d0) {
                return ((net.daum.android.cafe.activity.CafeBaseFragment.onViewCreated.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((l)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                l l0 = (l)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 1;
                        return l0.invoke(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        FlowKt.launchWithLifecycle(this.c, this, Lifecycle.State.CREATED, cafeBaseFragment$onViewCreated$10);
        super.onViewCreated(view0, bundle0);
    }

    public static void pageView$default(CafeBaseFragment cafeBaseFragment0, c c0, Meta meta0, int v, Object object0) {
        Map map0 = null;
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pageView");
        }
        if((v & 1) != 0) {
            c0 = null;
        }
        if((v & 2) != 0) {
            meta0 = null;
        }
        n n0 = cafeBaseFragment0.i();
        if(n0 != null) {
            if(c0 != null) {
                map0 = c0.toMap();
            }
            TiaraSectionKt.pageView(n0, map0, meta0);
        }
    }

    public final void remove() {
        if(this.isAdded()) {
            try {
                O o0 = this.b;
                if(o0 != null) {
                    A0 a00 = o0.getSupportFragmentManager();
                    if(a00 != null) {
                        Q0 q00 = a00.beginTransaction();
                        if(q00 != null) {
                            Q0 q01 = q00.remove(this);
                            if(q01 != null) {
                                q01.commitAllowingStateLoss();
                            }
                        }
                    }
                }
            }
            catch(Exception unused_ex) {
            }
        }
    }

    public final void runSafely(long v, l l0) {
        A.checkNotNullParameter(l0, "action");
        this.runnableSafely(v, l0).run();
    }

    public final void runSafely(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "action");
        this.runnableSafely(0L, new l(null) {
            final Runnable $action;
            int label;

            {
                this.$action = runnable0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.activity.CafeBaseFragment.runSafely.1(this.$action, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.activity.CafeBaseFragment.runSafely.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                this.$action.run();
                return L.INSTANCE;
            }
        }).run();
    }

    public static void runSafely$default(CafeBaseFragment cafeBaseFragment0, long v, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runSafely");
        }
        if((v1 & 1) != 0) {
            v = 0L;
        }
        cafeBaseFragment0.runSafely(v, l0);
    }

    public final Runnable runnableSafely(long v, l l0) {
        A.checkNotNullParameter(l0, "action");
        return new net.daum.android.cafe.activity.b(this, v, l0);

        @O7.d(c = "net.daum.android.cafe.activity.CafeBaseFragment$runnableSafely$1$1", f = "CafeBaseFragment.kt", i = {}, l = {0xEC, 0xEE}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.CafeBaseFragment.runnableSafely.1.1 extends SuspendLambda implements p {
            final l $action;
            final long $delayMillis;
            int label;

            public net.daum.android.cafe.activity.CafeBaseFragment.runnableSafely.1.1(long v, CafeBaseFragment cafeBaseFragment0, l l0, d d0) {
                this.$delayMillis = v;
                CafeBaseFragment.this = cafeBaseFragment0;
                this.$action = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.CafeBaseFragment.runnableSafely.1.1(this.$delayMillis, CafeBaseFragment.this, this.$action, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.CafeBaseFragment.runnableSafely.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1;
                try {
                    object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            goto label_5;
                        }
                        case 1: {
                            goto label_11;
                        }
                        case 2: {
                            goto label_3;
                        }
                    }
                }
                catch(Exception exception0) {
                    bc.a.e(exception0);
                    return L.INSTANCE;
                }
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                try {
                label_3:
                    r.throwOnFailure(object0);
                }
                catch(Exception exception0) {
                    bc.a.e(exception0);
                }
                return L.INSTANCE;
            label_5:
                r.throwOnFailure(object0);
                try {
                    long v = this.$delayMillis;
                    if(v > 0L) {
                        this.label = 1;
                        if(DelayKt.delay(v, this) == object1) {
                            return object1;
                        label_11:
                            r.throwOnFailure(object0);
                        }
                    }
                    this.label = 2;
                    if(CafeBaseFragment.this.c.emit(this.$action, this) == object1) {
                        return object1;
                    }
                }
                catch(Exception exception0) {
                    bc.a.e(exception0);
                }
                return L.INSTANCE;
            }
        }

    }

    public static Runnable runnableSafely$default(CafeBaseFragment cafeBaseFragment0, long v, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runnableSafely");
        }
        if((v1 & 1) != 0) {
            v = 0L;
        }
        return cafeBaseFragment0.runnableSafely(v, l0);
    }

    public void usageView(long v) {
        n n0 = this.i();
        if(n0 != null && n0.isEnabledUsage()) {
            t.usageView$default(n0.getSection(), n0.getPage(), v, null, 8, null);
        }
    }

    public final void viewImpUserAction(c c0) {
        A.checkNotNullParameter(c0, "customProps");
        s.viewImpUserAction(this.i(), c0);
    }
}


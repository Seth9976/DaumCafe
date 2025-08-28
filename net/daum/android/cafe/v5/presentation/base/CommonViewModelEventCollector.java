package net.daum.android.cafe.v5.presentation.base;

import Kd.d;
import U7.a;
import U7.p;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.compose.animation.j0;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.U;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.activity.webbrowser.i;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.model.MessageResData;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.OcafeError.NoSpaceLeftError;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Normal;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditActivity;
import xd.m;

public final class CommonViewModelEventCollector {
    public static final int $stable = 8;
    public final ComponentActivity a;
    public final a b;
    public final l c;

    public CommonViewModelEventCollector(ComponentActivity componentActivity0, a a0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        A.checkNotNullParameter(a0, "lifecycleOwnerSupplier");
        super();
        this.a = componentActivity0;
        this.b = a0;
        this.c = n.lazy(new k(this, 2));
    }

    public static N0 a(U u0, F f0, p p0) {
        return FlowKt.launchWithLifecycle(u0, f0.getLifecycle(), Lifecycle.State.CREATED, p0);
    }

    public static final void access$openBrowser(CommonViewModelEventCollector commonViewModelEventCollector0, String s) {
        new i(commonViewModelEventCollector0.a).type(WebBrowserType.Default).url(s).start();
    }

    public static final void access$showAlertMessage(CommonViewModelEventCollector commonViewModelEventCollector0, E e0, U7.l l0) {
        Pair pair0;
        commonViewModelEventCollector0.getClass();
        OcafeError ocafeError0 = e0.getError();
        ComponentActivity componentActivity0 = commonViewModelEventCollector0.a;
        if(ocafeError0 instanceof Api) {
            pair0 = new Pair(((Api)ocafeError0).displayMessage(componentActivity0), "");
        }
        else {
            if(!(ocafeError0 instanceof Normal) && !(ocafeError0 instanceof NoSpaceLeftError)) {
                throw new NoWhenBranchMatchedException();
            }
            String s = ocafeError0.displayMessage(componentActivity0);
            MessageResData messageResData0 = ocafeError0.getTitle();
            Pair pair1 = messageResData0 == null ? null : new Pair(componentActivity0.getString(messageResData0.getMessageId(), new Object[]{messageResData0.getParams()}), s);
            pair0 = pair1 == null ? new Pair(s, "") : pair1;
        }
        String s1 = (String)pair0.component1();
        String s2 = (String)pair0.component2();
        if(net.daum.android.cafe.util.setting.l.isDev() && e0.getError().hasCause() && e0.getError().getCause() != null) {
            s2 = j0.p(s2, "\n", Log.getStackTraceString(e0.getError().getCause()));
        }
        m m0 = new m(componentActivity0, 0, 2, null).setTitle(s1).setMessage(s2).setCancelable(e0.getCancellable()).setPositiveButton(e0.getResOkText(), new Bb.m(22, l0, e0));
        J j0 = e0.getOnCancel();
        if(j0 != null) {
            m0.setNegativeButton(e0.getResCancelText(), new Bb.m(23, l0, j0));
        }
        m0.show();
    }

    public static final void access$showLoading(CommonViewModelEventCollector commonViewModelEventCollector0, boolean z) {
        if(!z) {
            ((d)commonViewModelEventCollector0.c.getValue()).dismiss();
        }
        else if(!((d)commonViewModelEventCollector0.c.getValue()).isShowing()) {
            ((d)commonViewModelEventCollector0.c.getValue()).setCancelable(false);
            ((d)commonViewModelEventCollector0.c.getValue()).show();
        }
    }

    public static final void access$showToast(CommonViewModelEventCollector commonViewModelEventCollector0, String s) {
        commonViewModelEventCollector0.getClass();
        x0.showToast(MainApplication.Companion.getInstance(), s);
    }

    public final F b() {
        return (F)this.b.invoke();
    }

    @SuppressLint({"BuildListAdds"})
    public final List collect(Q q0) {
        A.checkNotNullParameter(q0, "viewModelEvent");
        List list0 = f0.createListBuilder();
        list0.add(CommonViewModelEventCollector.a(q0.getShowAlertMessageEvent(), this.b(), new p(q0, null) {
            final Q $viewModelEvent;
            Object L$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                this.$viewModelEvent = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.1(CommonViewModelEventCollector.this, this.$viewModelEvent, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((E)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(E e0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.1)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                E e0 = (E)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                S s0 = new S(this.$viewModelEvent, 0);
                CommonViewModelEventCollector.access$showAlertMessage(CommonViewModelEventCollector.this, e0, s0);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(Q q0, J j0) {
                if(A.areEqual(j0, G.INSTANCE)) {
                    q0.postBackPressEvent();
                    return L.INSTANCE;
                }
                if(A.areEqual(j0, H.INSTANCE)) {
                    q0.postFinishActivityEvent();
                    return L.INSTANCE;
                }
                if(j0 instanceof net.daum.android.cafe.v5.presentation.base.F) {
                    ((net.daum.android.cafe.v5.presentation.base.F)j0).getCafeAction().invoke();
                }
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getShowLoadingDialog(), this.b(), new p(null) {
            boolean Z$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.2(CommonViewModelEventCollector.this, d0);
                d1.Z$0 = ((Boolean)object0).booleanValue();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.2)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CommonViewModelEventCollector.access$showLoading(CommonViewModelEventCollector.this, z);
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getShowToastMessageIdEvent(), this.b(), new p(null) {
            int I$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.3(CommonViewModelEventCollector.this, d0);
                d1.I$0 = ((Number)object0).intValue();
                return d1;
            }

            public final Object invoke(int v, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.3)this.create(v, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v = this.I$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                String s = CommonViewModelEventCollector.this.getActivity().getString(v);
                A.checkNotNullExpressionValue(s, "getString(...)");
                CommonViewModelEventCollector.access$showToast(CommonViewModelEventCollector.this, s);
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getShowToastWithCodeEvent(), this.b(), new p(null) {
            Object L$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.4(CommonViewModelEventCollector.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeError)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OcafeError ocafeError0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.4)this.create(ocafeError0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeError ocafeError0 = (OcafeError)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                String s = ocafeError0.displayMessage(CommonViewModelEventCollector.this.getActivity());
                CommonViewModelEventCollector.access$showToast(CommonViewModelEventCollector.this, s);
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getShowToastMessageEvent(), this.b(), new p(null) {
            Object L$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.5(CommonViewModelEventCollector.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(String s, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.5)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(s.length() > 0) {
                    CommonViewModelEventCollector.access$showToast(CommonViewModelEventCollector.this, s);
                }
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getOpenBrowserEvent(), this.b(), new p(null) {
            Object L$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.6(CommonViewModelEventCollector.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(String s, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.6)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CommonViewModelEventCollector.access$openBrowser(CommonViewModelEventCollector.this, s);
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getFinishActivityEvent(), this.b(), new p(null) {
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.7(CommonViewModelEventCollector.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.7)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CommonViewModelEventCollector.this.getActivity().finish();
                return L.INSTANCE;
            }
        }));
        list0.add(CommonViewModelEventCollector.a(q0.getOnBackPressEvent(), this.b(), new p(null) {
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.8(CommonViewModelEventCollector.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.8)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                CommonViewModelEventCollector.this.getActivity().getOnBackPressedDispatcher().onBackPressed();
                return L.INSTANCE;
            }
        }));
        list0.add(FlowKt.launchWithLifecycle$default(q0.getGoToEditProfileEvent(), this.b().getLifecycle(), null, new p(null) {
            Object L$0;
            int label;

            {
                CommonViewModelEventCollector.this = commonViewModelEventCollector0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.9(CommonViewModelEventCollector.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeProfile)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(OcafeProfile ocafeProfile0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.base.CommonViewModelEventCollector.collect.1.9)this.create(ocafeProfile0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeProfile ocafeProfile0 = (OcafeProfile)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Intent intent0 = OcafeProfileCreateOrEditActivity.Companion.newIntentForEdit(CommonViewModelEventCollector.this.getActivity(), ocafeProfile0);
                CommonViewModelEventCollector.this.getActivity().startActivity(intent0);
                return L.INSTANCE;
            }
        }, 2, null));
        return f0.build(list0);
    }

    public final ComponentActivity getActivity() {
        return this.a;
    }

    public final a getLifecycleOwnerSupplier() {
        return this.b;
    }
}


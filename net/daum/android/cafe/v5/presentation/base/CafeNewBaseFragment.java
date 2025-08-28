package net.daum.android.cafe.v5.presentation.base;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.O;
import androidx.lifecycle.G;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.n0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.y;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\b\'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000E\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\rJ\b\u0010\u0019\u001A\u00020\u0017H\u0016J\b\u0010\u001A\u001A\u00020\u0017H\u0016J+\u0010\u001B\u001A\u0002H\u001C\"\b\b\u0000\u0010\u001C*\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001F2\f\u0010 \u001A\b\u0012\u0004\u0012\u0002H\u001C0!¢\u0006\u0002\u0010\"J+\u0010#\u001A\u0002H\u001C\"\b\b\u0000\u0010\u001C*\u00020$2\u0006\u0010\u001E\u001A\u00020\u001F2\f\u0010 \u001A\b\u0012\u0004\u0012\u0002H\u001C0!¢\u0006\u0002\u0010%J\u000E\u0010&\u001A\u00020\u00172\u0006\u0010\'\u001A\u00020(J\b\u0010)\u001A\u00020\u0017H\u0002R\u001A\u0010\u0005\u001A\u00020\u0006X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000F0\fX\u0082\u000E¢\u0006\u0002\n\u0000R\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0012\u0010\u0013¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeViewModelReceiver;", "<init>", "()V", "statusBarType", "Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "getStatusBarType", "()Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "setStatusBarType", "(Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;)V", "addedEvents", "", "Lnet/daum/android/cafe/v5/presentation/base/CommonViewModelEvent;", "collectJob", "Lkotlinx/coroutines/Job;", "eventCollector", "Lnet/daum/android/cafe/v5/presentation/base/CommonViewModelEventCollector;", "getEventCollector", "()Lnet/daum/android/cafe/v5/presentation/base/CommonViewModelEventCollector;", "eventCollector$delegate", "Lkotlin/Lazy;", "registerEvent", "", "viewModelEvent", "onStart", "onStop", "requireParcelable", "T", "Landroid/os/Parcelable;", "name", "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "requireSerializable", "Ljava/io/Serializable;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;", "setTranslucentStatusBar", "useLightModeIcons", "", "setDefaultStatusBar", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CafeNewBaseFragment extends CafeBaseFragment implements M {
    public static final int $stable = 8;
    public StatusBarType h;
    public final ArrayList i;
    public final ArrayList j;
    public final l k;

    public CafeNewBaseFragment() {
        super();
        this.h = StatusBarType.DEFAULT;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = n.lazy(new p(this, 0));
    }

    public static final CommonViewModelEventCollector access$getEventCollector(CafeNewBaseFragment cafeNewBaseFragment0) {
        return (CommonViewModelEventCollector)cafeNewBaseFragment0.k.getValue();
    }

    public StatusBarType getStatusBarType() {
        return this.h;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onStart() {
        super.onStart();
        switch(q.$EnumSwitchMapping$0[this.getStatusBarType().ordinal()]) {
            case 1: {
                this.setTranslucentStatusBar(true);
                break;
            }
            case 2: {
                this.setTranslucentStatusBar(false);
                break;
            }
            case 3: {
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        if(!this.i.isEmpty()) {
            kotlinx.coroutines.l.launch$default(G.getLifecycleScope(this), null, null, new U7.p(null) {
                int label;

                {
                    CafeNewBaseFragment.this = cafeNewBaseFragment0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment.onStart.1(CafeNewBaseFragment.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment.onStart.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    List list0 = CafeNewBaseFragment.this.j;
                    CafeNewBaseFragment cafeNewBaseFragment0 = CafeNewBaseFragment.this;
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object1: CafeNewBaseFragment.this.i) {
                        n0.addAll(arrayList0, CafeNewBaseFragment.access$getEventCollector(cafeNewBaseFragment0).collect(((Q)object1)));
                    }
                    list0.addAll(arrayList0);
                    return L.INSTANCE;
                }
            }, 3, null);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onStop() {
        switch(q.$EnumSwitchMapping$0[this.getStatusBarType().ordinal()]) {
            case 1: 
            case 2: {
                O o0 = this.getActivity();
                if(o0 != null) {
                    net.daum.android.cafe.v5.presentation.base.l.setDefaultStatusBar(o0);
                }
            }
        }
        ArrayList arrayList0 = this.j;
        for(Object object0: arrayList0) {
            L0.cancel$default(((N0)object0), null, 1, null);
        }
        arrayList0.clear();
        super.onStop();
    }

    public final void registerEvent(Q q0) {
        A.checkNotNullParameter(q0, "viewModelEvent");
        ArrayList arrayList0 = this.i;
        if(arrayList0.contains(q0)) {
            return;
        }
        arrayList0.add(q0);
    }

    public final Parcelable requireParcelable(String s, Class class0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Bundle bundle0 = this.requireArguments();
        A.checkNotNullExpressionValue(bundle0, "requireArguments(...)");
        return y.requireParcelableCompat(bundle0, s, class0);
    }

    public final Serializable requireSerializable(String s, Class class0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(class0, "clazz");
        Bundle bundle0 = this.requireArguments();
        A.checkNotNullExpressionValue(bundle0, "requireArguments(...)");
        return y.requireSerializableCompat(bundle0, s, class0);
    }

    public void setStatusBarType(StatusBarType statusBarType0) {
        A.checkNotNullParameter(statusBarType0, "<set-?>");
        this.h = statusBarType0;
    }

    public final void setTranslucentStatusBar(boolean z) {
        O o0 = this.getActivity();
        if(o0 != null) {
            net.daum.android.cafe.v5.presentation.base.l.setTranslucentStatusBar(o0, z);
        }
    }
}


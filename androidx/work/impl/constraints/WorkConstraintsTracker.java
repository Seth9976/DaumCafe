package androidx.work.impl.constraints;

import U1.o;
import U7.l;
import androidx.work.impl.constraints.controllers.ConstraintController;
import androidx.work.impl.constraints.controllers.a;
import androidx.work.impl.constraints.controllers.b;
import androidx.work.impl.constraints.controllers.d;
import androidx.work.impl.constraints.controllers.f;
import androidx.work.impl.constraints.controllers.h;
import androidx.work.impl.constraints.controllers.i;
import androidx.work.impl.constraints.controllers.j;
import androidx.work.impl.model.K;
import androidx.work.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class WorkConstraintsTracker {
    public final List a;

    public WorkConstraintsTracker(o o0) {
        A.checkNotNullParameter(o0, "trackers");
        this(h0.listOf(new ConstraintController[]{new a(o0.getBatteryChargingTracker()), new b(o0.getBatteryNotLowTracker()), new j(o0.getStorageNotLowTracker()), new d(o0.getNetworkStateTracker()), new i(o0.getNetworkStateTracker()), new h(o0.getNetworkStateTracker()), new f(o0.getNetworkStateTracker())}));
    }

    public WorkConstraintsTracker(List list0) {
        A.checkNotNullParameter(list0, "controllers");
        super();
        this.a = list0;
    }

    public final boolean areAllConstraintsMet(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.a) {
            if(((ConstraintController)object0).isConstrained(k0)) {
                arrayList0.add(object0);
            }
        }
        if(!arrayList0.isEmpty()) {
            z.get().debug(WorkConstraintsTrackerKt.access$getTAG$p(), "Work " + k0.id + " constrained by " + s0.joinToString$default(arrayList0, null, null, null, 0, null, androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1.INSTANCE, 0x1F, null));
        }
        return arrayList0.isEmpty();

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\n\u0010\u0002\u001A\u0006\u0012\u0002\b\u00030\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/work/impl/constraints/controllers/ConstraintController;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1 extends Lambda implements l {
            public static final androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1 INSTANCE;

            static {
                androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1.INSTANCE = new androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1();
            }

            public androidx.work.impl.constraints.WorkConstraintsTracker.areAllConstraintsMet.1() {
                super(1);
            }

            public final CharSequence invoke(ConstraintController constraintController0) {
                A.checkNotNullParameter(constraintController0, "it");
                CharSequence charSequence0 = constraintController0.getClass().getSimpleName();
                A.checkNotNullExpressionValue(charSequence0, "it.javaClass.simpleName");
                return charSequence0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ConstraintController)object0));
            }
        }

    }

    public final kotlinx.coroutines.flow.h track(K k0) {
        A.checkNotNullParameter(k0, "spec");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.a) {
            if(((ConstraintController)object0).hasConstraint(k0)) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(((ConstraintController)object1).track());
        }
        return kotlinx.coroutines.flow.j.distinctUntilChanged(new WorkConstraintsTracker.track..inlined.combine.1(((kotlinx.coroutines.flow.h[])s0.toList(arrayList1).toArray(new kotlinx.coroutines.flow.h[0]))));
    }
}


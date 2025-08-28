package I5;

import L5.r;
import L5.v;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import p6.g;
import p6.h;
import p6.i;

public final class e implements i {
    public final v a;

    public e(v v0) {
        A.checkNotNullParameter(v0, "userMetadata");
        super();
        this.a = v0;
    }

    @Override  // p6.i
    public void onRolloutsStateChanged(h h0) {
        A.checkNotNullParameter(h0, "rolloutsState");
        Set set0 = h0.getRolloutAssignments();
        A.checkNotNullExpressionValue(set0, "rolloutsState.rolloutAssignments");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(set0, 10));
        for(Object object0: set0) {
            arrayList0.add(r.create(((g)object0).getRolloutId(), ((g)object0).getParameterKey(), ((g)object0).getParameterValue(), ((g)object0).getVariantId(), ((g)object0).getTemplateVersion()));
        }
        this.a.updateRolloutsState(arrayList0);
        I5.g.getLogger().d("Updated Crashlytics Rollout State");
    }
}


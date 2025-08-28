package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.d;

public class r extends m {
    public final ArrayList h;

    public r(kotlin.coroutines.m m0) {
        super(m0);
        this.h = new ArrayList();
    }

    @Override  // kotlinx.coroutines.selects.m
    public Object doSelect(d d0) {
        ArrayList arrayList0;
        try {
            arrayList0 = this.h;
            Collections.shuffle(arrayList0);
            for(Object object0: arrayList0) {
                m.register$default(this, ((l)object0), false, 1, null);
            }
        }
        catch(Throwable throwable0) {
            arrayList0.clear();
            throw throwable0;
        }
        arrayList0.clear();
        return super.doSelect(d0);
    }

    @Override  // kotlinx.coroutines.selects.m
    public void invoke(e e0, U7.l l0) {
        l l1 = new l(this, ((f)e0).getClauseObject(), ((f)e0).getRegFunc(), ((f)e0).getProcessResFunc(), p.getPARAM_CLAUSE_0(), l0, ((f)e0).getOnCancellationConstructor());
        this.h.add(l1);
    }

    @Override  // kotlinx.coroutines.selects.m
    public void invoke(g g0, U7.p p0) {
        l l0 = new l(this, ((h)g0).getClauseObject(), ((h)g0).getRegFunc(), ((h)g0).getProcessResFunc(), null, p0, ((h)g0).getOnCancellationConstructor());
        this.h.add(l0);
    }

    @Override  // kotlinx.coroutines.selects.m
    public void invoke(i i0, Object object0, U7.p p0) {
        l l0 = new l(this, ((j)i0).getClauseObject(), ((j)i0).getRegFunc(), ((j)i0).getProcessResFunc(), object0, p0, ((j)i0).getOnCancellationConstructor());
        this.h.add(l0);
    }
}


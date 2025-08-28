package Q9;

import Y9.b;
import Y9.c;
import Y9.d;
import androidx.recyclerview.widget.K;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class s extends K {
    public static final int $stable = 8;

    public s() {
        super();
    }

    public boolean areContentsTheSame(d d0, d d1) {
        A.checkNotNullParameter(d0, "oldItem");
        A.checkNotNullParameter(d1, "newItem");
        return A.areEqual(d0, d1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((d)object0), ((d)object1));
    }

    public boolean areItemsTheSame(d d0, d d1) {
        A.checkNotNullParameter(d0, "oldItem");
        A.checkNotNullParameter(d1, "newItem");
        if(d0 instanceof b) {
            return d1 instanceof b && ((b)d0).getComment().seq == ((b)d1).getComment().seq;
        }
        if(!A.areEqual(d0, c.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return d1 instanceof c;
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((d)object0), ((d)object1));
    }
}


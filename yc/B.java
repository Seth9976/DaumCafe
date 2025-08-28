package Yc;

import androidx.recyclerview.widget.K;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableRecommendName;

public final class b extends K {
    public static final int $stable = 8;

    public b() {
        super();
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areContentsTheSame(Object object0, Object object1) {
        return this.areContentsTheSame(((OtableRecommendName)object0), ((OtableRecommendName)object1));
    }

    public boolean areContentsTheSame(OtableRecommendName otableRecommendName0, OtableRecommendName otableRecommendName1) {
        A.checkNotNullParameter(otableRecommendName0, "oldItem");
        A.checkNotNullParameter(otableRecommendName1, "newItem");
        return A.areEqual(otableRecommendName0, otableRecommendName1);
    }

    @Override  // androidx.recyclerview.widget.K
    public boolean areItemsTheSame(Object object0, Object object1) {
        return this.areItemsTheSame(((OtableRecommendName)object0), ((OtableRecommendName)object1));
    }

    public boolean areItemsTheSame(OtableRecommendName otableRecommendName0, OtableRecommendName otableRecommendName1) {
        A.checkNotNullParameter(otableRecommendName0, "oldItem");
        A.checkNotNullParameter(otableRecommendName1, "newItem");
        return A.areEqual(otableRecommendName0.getName(), otableRecommendName1.getName()) && otableRecommendName0.getTableType() == otableRecommendName1.getTableType() && otableRecommendName0.isDuplicateTable() == otableRecommendName1.isDuplicateTable();
    }
}


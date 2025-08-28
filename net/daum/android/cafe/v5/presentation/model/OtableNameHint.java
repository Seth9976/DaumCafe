package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableNameHintModel;
import net.daum.android.cafe.v5.domain.model.OtableRecommendNameModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableNameHint;", "", "duplicateTable", "Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;", "recommendTables", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;Ljava/util/List;)V", "getDuplicateTable", "()Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;", "setDuplicateTable", "(Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;)V", "getRecommendTables", "()Ljava/util/List;", "getDuplicateTableList", "excludeName", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableNameHint {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u0006\u0010\b\u001A\u00020\u0003¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableNameHint$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableNameHintModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableNameHint;", "<init>", "()V", "from", "model", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OtableNameHint empty() {
            return new OtableNameHint(null, h0.emptyList());
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableNameHintModel)a0));
        }

        public OtableNameHint from(OtableNameHintModel otableNameHintModel0) {
            OtableRecommendName otableRecommendName0;
            A.checkNotNullParameter(otableNameHintModel0, "model");
            OtableRecommendNameModel otableRecommendNameModel0 = otableNameHintModel0.getDuplicateTable();
            if(otableRecommendNameModel0 == null) {
                otableRecommendName0 = null;
            }
            else {
                otableRecommendName0 = OtableRecommendName.Companion.from(otableRecommendNameModel0);
                otableRecommendName0.setDuplicateTable(true);
            }
            Iterable iterable0 = otableNameHintModel0.getRecommendTables();
            net.daum.android.cafe.v5.presentation.model.OtableRecommendName.Companion otableRecommendName$Companion0 = OtableRecommendName.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(otableRecommendName$Companion0.from(((OtableRecommendNameModel)object0)));
            }
            OtableRecommendName otableRecommendName1 = (OtableRecommendName)s0.firstOrNull(arrayList0);
            if(otableRecommendName1 != null) {
                otableRecommendName1.setFirstOfRecommendTables(true);
            }
            return new OtableNameHint(otableRecommendName0, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private OtableRecommendName duplicateTable;
    private final List recommendTables;

    static {
        OtableNameHint.Companion = new Companion(null);
        OtableNameHint.$stable = 8;
    }

    public OtableNameHint(OtableRecommendName otableRecommendName0, List list0) {
        A.checkNotNullParameter(list0, "recommendTables");
        super();
        this.duplicateTable = otableRecommendName0;
        this.recommendTables = list0;
    }

    public final OtableRecommendName getDuplicateTable() {
        return this.duplicateTable;
    }

    public final List getDuplicateTableList(String s) {
        List list0;
        OtableRecommendName otableRecommendName0 = this.duplicateTable;
        if(otableRecommendName0 != null) {
            if(A.areEqual(otableRecommendName0.getName(), s)) {
                list0 = h0.emptyList();
                return list0 == null ? h0.emptyList() : list0;
            }
            list0 = f0.listOf(otableRecommendName0);
            return list0 == null ? h0.emptyList() : list0;
        }
        return h0.emptyList();
    }

    public final List getRecommendTables() {
        return this.recommendTables;
    }

    public final void setDuplicateTable(OtableRecommendName otableRecommendName0) {
        this.duplicateTable = otableRecommendName0;
    }
}


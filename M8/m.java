package m8;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;

public final class m {
    public m(s s0) {
        super();
    }

    public final n create(ProtoBuf.VersionRequirementTable protoBuf$VersionRequirementTable0) {
        A.checkNotNullParameter(protoBuf$VersionRequirementTable0, "table");
        if(protoBuf$VersionRequirementTable0.getRequirementCount() == 0) {
            return this.getEMPTY();
        }
        List list0 = protoBuf$VersionRequirementTable0.getRequirementList();
        A.checkNotNullExpressionValue(list0, "table.requirementList");
        return new n(list0, null);
    }

    public final n getEMPTY() {
        return n.access$getEMPTY$cp();
    }
}


package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.s;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;

public final class f implements s {
    public static final int $stable = 8;
    public final WriteSelectTableItem a;

    public f() {
        this(null, 1, null);
    }

    public f(WriteSelectTableItem writeSelectTableItem0) {
        A.checkNotNullParameter(writeSelectTableItem0, "selectTargetTable");
        super();
        this.a = writeSelectTableItem0;
    }

    public f(WriteSelectTableItem writeSelectTableItem0, int v, kotlin.jvm.internal.s s0) {
        if((v & 1) != 0) {
            writeSelectTableItem0 = WriteSelectTableItem.Companion.empty();
        }
        this(writeSelectTableItem0);
    }

    public final WriteSelectTableItem component1() {
        return this.a;
    }

    public final f copy(WriteSelectTableItem writeSelectTableItem0) {
        A.checkNotNullParameter(writeSelectTableItem0, "selectTargetTable");
        return new f(writeSelectTableItem0);
    }

    public static f copy$default(f f0, WriteSelectTableItem writeSelectTableItem0, int v, Object object0) {
        if((v & 1) != 0) {
            writeSelectTableItem0 = f0.a;
        }
        return f0.copy(writeSelectTableItem0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final WriteSelectTableItem getSelectTargetTable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeWriteSelectTableUiState(selectTargetTable=" + this.a + ")";
    }
}


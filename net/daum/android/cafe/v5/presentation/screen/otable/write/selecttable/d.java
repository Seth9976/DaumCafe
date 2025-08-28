package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.x;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

public final class d implements e {
    public static final int $stable = 8;
    public final WriteSelectTableInfo a;
    public final WriteSelectTableListType b;
    public final x c;
    public final String d;

    public d(WriteSelectTableInfo writeSelectTableInfo0, WriteSelectTableListType writeSelectTableListType0, x x0, String s) {
        A.checkNotNullParameter(writeSelectTableInfo0, "table");
        A.checkNotNullParameter(s, "selectTableActionPositionName");
        super();
        this.a = writeSelectTableInfo0;
        this.b = writeSelectTableListType0;
        this.c = x0;
        this.d = s;
    }

    public final String getSelectTableActionPositionName() {
        return this.d;
    }

    public final WriteSelectTableInfo getTable() {
        return this.a;
    }

    public final x getToSomePlaceInfo() {
        return this.c;
    }

    public final WriteSelectTableListType getWriteSelectTableListType() {
        return this.b;
    }
}


package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableItemInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tables", "", "Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableInfoModel;", "type", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTables", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteSelectTableItemInfoModel implements a {
    public static final int $stable = 8;
    private final List tables;
    private final String type;

    public WriteSelectTableItemInfoModel(List list0, String s) {
        A.checkNotNullParameter(list0, "tables");
        A.checkNotNullParameter(s, "type");
        super();
        this.tables = list0;
        this.type = s;
    }

    public final List component1() {
        return this.tables;
    }

    public final String component2() {
        return this.type;
    }

    public final WriteSelectTableItemInfoModel copy(List list0, String s) {
        A.checkNotNullParameter(list0, "tables");
        A.checkNotNullParameter(s, "type");
        return new WriteSelectTableItemInfoModel(list0, s);
    }

    public static WriteSelectTableItemInfoModel copy$default(WriteSelectTableItemInfoModel writeSelectTableItemInfoModel0, List list0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = writeSelectTableItemInfoModel0.tables;
        }
        if((v & 2) != 0) {
            s = writeSelectTableItemInfoModel0.type;
        }
        return writeSelectTableItemInfoModel0.copy(list0, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WriteSelectTableItemInfoModel)) {
            return false;
        }
        return A.areEqual(this.tables, ((WriteSelectTableItemInfoModel)object0).tables) ? A.areEqual(this.type, ((WriteSelectTableItemInfoModel)object0).type) : false;
    }

    public final List getTables() {
        return this.tables;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() + this.tables.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "WriteSelectTableItemInfoModel(tables=" + this.tables + ", type=" + this.type + ")";
    }
}


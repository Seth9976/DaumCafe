package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.WriteSelectTableInfoModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*BC\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\b\u0002\u0010\f\u001A\u00020\u000B\u0012\b\b\u0002\u0010\r\u001A\u00020\u000B¢\u0006\u0004\b\u000E\u0010\u000FJ\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001E\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001F\u001A\u00020\tHÆ\u0003J\t\u0010 \u001A\u00020\u000BHÆ\u0003J\t\u0010!\u001A\u00020\u000BHÆ\u0003J\t\u0010\"\u001A\u00020\u000BHÆ\u0003JO\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u000BHÆ\u0001J\u0013\u0010$\u001A\u00020%2\b\u0010&\u001A\u0004\u0018\u00010\'HÖ\u0003J\t\u0010(\u001A\u00020\u000BHÖ\u0001J\t\u0010)\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001A\u00020\u000BX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0014\u0010\r\u001A\u00020\u000BX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0019¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;", "Lnet/daum/android/cafe/v5/presentation/model/KeywordMatchInfo;", "tableId", "", "name", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "type", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "guestCount", "", "matchStartIndex", "keywordLength", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;III)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getGuestCount", "()I", "getMatchStartIndex", "getKeywordLength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteSelectTableInfo implements KeywordMatchInfo {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableInfoModel;", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((WriteSelectTableInfoModel)a0));
        }

        public WriteSelectTableInfo from(WriteSelectTableInfoModel writeSelectTableInfoModel0) {
            A.checkNotNullParameter(writeSelectTableInfoModel0, "model");
            return new WriteSelectTableInfo(writeSelectTableInfoModel0.getTableId(), writeSelectTableInfoModel0.getName(), new OcafeImage(writeSelectTableInfoModel0.getImageUrl()), TableType.Companion.from(writeSelectTableInfoModel0.getTableType()), writeSelectTableInfoModel0.getGuestCount(), 0, 0, 0x60, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int guestCount;
    private final OcafeImage image;
    private final int keywordLength;
    private final int matchStartIndex;
    private final String name;
    private final long tableId;
    private final TableType type;

    static {
        WriteSelectTableInfo.Companion = new Companion(null);
        WriteSelectTableInfo.$stable = 8;
    }

    public WriteSelectTableInfo(long v, String s, OcafeImage ocafeImage0, TableType tableType0, int v1, int v2, int v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        super();
        this.tableId = v;
        this.name = s;
        this.image = ocafeImage0;
        this.type = tableType0;
        this.guestCount = v1;
        this.matchStartIndex = v2;
        this.keywordLength = v3;
    }

    public WriteSelectTableInfo(long v, String s, OcafeImage ocafeImage0, TableType tableType0, int v1, int v2, int v3, int v4, s s1) {
        this(v, s, ocafeImage0, tableType0, v1, ((v4 & 0x20) == 0 ? v2 : 0), ((v4 & 0x40) == 0 ? v3 : 0));
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final OcafeImage component3() {
        return this.image;
    }

    public final TableType component4() {
        return this.type;
    }

    public final int component5() {
        return this.guestCount;
    }

    public final int component6() {
        return this.matchStartIndex;
    }

    public final int component7() {
        return this.keywordLength;
    }

    public final WriteSelectTableInfo copy(long v, String s, OcafeImage ocafeImage0, TableType tableType0, int v1, int v2, int v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        return new WriteSelectTableInfo(v, s, ocafeImage0, tableType0, v1, v2, v3);
    }

    public static WriteSelectTableInfo copy$default(WriteSelectTableInfo writeSelectTableInfo0, long v, String s, OcafeImage ocafeImage0, TableType tableType0, int v1, int v2, int v3, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : writeSelectTableInfo0.tableId;
        String s1 = (v4 & 2) == 0 ? s : writeSelectTableInfo0.name;
        OcafeImage ocafeImage1 = (v4 & 4) == 0 ? ocafeImage0 : writeSelectTableInfo0.image;
        TableType tableType1 = (v4 & 8) == 0 ? tableType0 : writeSelectTableInfo0.type;
        int v6 = (v4 & 16) == 0 ? v1 : writeSelectTableInfo0.guestCount;
        int v7 = (v4 & 0x20) == 0 ? v2 : writeSelectTableInfo0.matchStartIndex;
        return (v4 & 0x40) == 0 ? writeSelectTableInfo0.copy(v5, s1, ocafeImage1, tableType1, v6, v7, v3) : writeSelectTableInfo0.copy(v5, s1, ocafeImage1, tableType1, v6, v7, writeSelectTableInfo0.keywordLength);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WriteSelectTableInfo)) {
            return false;
        }
        if(this.tableId != ((WriteSelectTableInfo)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((WriteSelectTableInfo)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.image, ((WriteSelectTableInfo)object0).image)) {
            return false;
        }
        if(this.type != ((WriteSelectTableInfo)object0).type) {
            return false;
        }
        if(this.guestCount != ((WriteSelectTableInfo)object0).guestCount) {
            return false;
        }
        return this.matchStartIndex == ((WriteSelectTableInfo)object0).matchStartIndex ? this.keywordLength == ((WriteSelectTableInfo)object0).keywordLength : false;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public int getKeywordLength() {
        return this.keywordLength;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public int getMatchStartIndex() {
        return this.matchStartIndex;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public String getName() {
        return this.name;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.keywordLength + j0.c(this.matchStartIndex, j0.c(this.guestCount, (this.type.hashCode() + z.d(this.image, j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F)) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("WriteSelectTableInfo(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", matchStartIndex=");
        stringBuilder0.append(this.matchStartIndex);
        stringBuilder0.append(", keywordLength=");
        stringBuilder0.append(this.keywordLength);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}


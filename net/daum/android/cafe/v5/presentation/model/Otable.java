package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.JoinConditionModel;
import net.daum.android.cafe.v5.domain.model.OtableModel;
import net.daum.android.cafe.v5.presentation.base.V;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0001VB\u008D\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0011\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u0018\u0012\u0006\u0010\u001A\u001A\u00020\u001B\u0012\u0006\u0010\u001C\u001A\u00020\u0018\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0006\u0010>\u001A\u00020?J\t\u0010@\u001A\u00020\u0003H\u00C6\u0003J\t\u0010A\u001A\u00020\u0005H\u00C6\u0003J\t\u0010B\u001A\u00020\u0005H\u00C6\u0003J\t\u0010C\u001A\u00020\bH\u00C6\u0003J\t\u0010D\u001A\u00020\nH\u00C6\u0003J\u000B\u0010E\u001A\u0004\u0018\u00010\fH\u00C6\u0003J\u000B\u0010F\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003J\t\u0010G\u001A\u00020\u0003H\u00C6\u0003J\t\u0010H\u001A\u00020\u0011H\u00C6\u0003J\t\u0010I\u001A\u00020\u0011H\u00C6\u0003J\t\u0010J\u001A\u00020\u0014H\u00C6\u0003J\t\u0010K\u001A\u00020\u0016H\u00C6\u0003J\t\u0010L\u001A\u00020\u0018H\u00C6\u0003J\t\u0010M\u001A\u00020\u0018H\u00C6\u0003J\t\u0010N\u001A\u00020\u001BH\u00C6\u0003J\t\u0010O\u001A\u00020\u0018H\u00C6\u0003J\u00AD\u0001\u0010P\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00112\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00162\b\b\u0002\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010\u0019\u001A\u00020\u00182\b\b\u0002\u0010\u001A\u001A\u00020\u001B2\b\b\u0002\u0010\u001C\u001A\u00020\u0018H\u00C6\u0001J\u0013\u0010Q\u001A\u00020\u00182\b\u0010R\u001A\u0004\u0018\u00010SH\u00D6\u0003J\t\u0010T\u001A\u00020\u0011H\u00D6\u0001J\t\u0010U\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u001A\u0010\u0006\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010\"\"\u0004\b$\u0010%R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010 R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0011\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00102R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107R\u0011\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00109R\u0011\u0010\u0019\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00109R\u0011\u0010\u001A\u001A\u00020\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010<R\u0011\u0010\u001C\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u00109\u00A8\u0006W"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Otable;", "Lnet/daum/android/cafe/v5/presentation/base/OtableNameDelegator;", "tableId", "", "name", "", "description", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "tableOptionType", "Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "joinCondition", "Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;", "totalPostCount", "favoriteCount", "", "guestCount", "creator", "Lnet/daum/android/cafe/v5/presentation/model/OtableCreator;", "createdAt", "Ljava/time/OffsetDateTime;", "closeable", "", "modifiable", "restrictionStatus", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "defaultImage", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;JIILnet/daum/android/cafe/v5/presentation/model/OtableCreator;Ljava/time/OffsetDateTime;ZZLnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;Z)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "setDescription", "(Ljava/lang/String;)V", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "setImage", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;)V", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableOptionType", "()Lnet/daum/android/cafe/v5/presentation/model/TableOptionType;", "getJoinCondition", "()Lnet/daum/android/cafe/v5/presentation/model/JoinCondition;", "getTotalPostCount", "getFavoriteCount", "()I", "getGuestCount", "getCreator", "()Lnet/daum/android/cafe/v5/presentation/model/OtableCreator;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getCloseable", "()Z", "getModifiable", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "getDefaultImage", "toOtableSimplified", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Otable extends V {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/Otable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableModel;", "Lnet/daum/android/cafe/v5/presentation/model/Otable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableModel)a0));
        }

        public Otable from(OtableModel otableModel0) {
            A.checkNotNullParameter(otableModel0, "model");
            long v = otableModel0.getTableId();
            String s = otableModel0.getName();
            String s1 = otableModel0.getDescription();
            OcafeImage ocafeImage0 = new OcafeImage(otableModel0.getImageUrl());
            TableType tableType0 = TableType.Companion.from(otableModel0.getTableType());
            TableOptionType tableOptionType0 = TableOptionType.Companion.from(otableModel0.getTableOptionType());
            JoinConditionModel joinConditionModel0 = otableModel0.getJoinCondition();
            return joinConditionModel0 == null ? new Otable(v, s, s1, ocafeImage0, tableType0, tableOptionType0, null, otableModel0.getTotalPostCount(), otableModel0.getFavoriteCount(), otableModel0.getGuestCount(), OtableCreator.Companion.from(otableModel0.getCreator()), otableModel0.getCreatedAt(), otableModel0.getCloseable(), otableModel0.getModifiable(), TableRestrictionStatus.Companion.from(otableModel0.getRestrictionStatus()), otableModel0.getDefaultImage()) : new Otable(v, s, s1, ocafeImage0, tableType0, tableOptionType0, JoinCondition.Companion.from(joinConditionModel0), otableModel0.getTotalPostCount(), otableModel0.getFavoriteCount(), otableModel0.getGuestCount(), OtableCreator.Companion.from(otableModel0.getCreator()), otableModel0.getCreatedAt(), otableModel0.getCloseable(), otableModel0.getModifiable(), TableRestrictionStatus.Companion.from(otableModel0.getRestrictionStatus()), otableModel0.getDefaultImage());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean closeable;
    private final OffsetDateTime createdAt;
    private final OtableCreator creator;
    private final boolean defaultImage;
    private String description;
    private final int favoriteCount;
    private final int guestCount;
    private OcafeImage image;
    private final JoinCondition joinCondition;
    private final boolean modifiable;
    private final String name;
    private final TableRestrictionStatus restrictionStatus;
    private final long tableId;
    private final TableOptionType tableOptionType;
    private final TableType tableType;
    private final long totalPostCount;

    static {
        Otable.Companion = new Companion(null);
        Otable.$stable = 8;
    }

    public Otable(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, JoinCondition joinCondition0, long v1, int v2, int v3, OtableCreator otableCreator0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatus tableRestrictionStatus0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(otableCreator0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        super(s, tableRestrictionStatus0);
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.image = ocafeImage0;
        this.tableType = tableType0;
        this.tableOptionType = tableOptionType0;
        this.joinCondition = joinCondition0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.guestCount = v3;
        this.creator = otableCreator0;
        this.createdAt = offsetDateTime0;
        this.closeable = z;
        this.modifiable = z1;
        this.restrictionStatus = tableRestrictionStatus0;
        this.defaultImage = z2;
    }

    public Otable(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, JoinCondition joinCondition0, long v1, int v2, int v3, OtableCreator otableCreator0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatus tableRestrictionStatus0, boolean z2, int v4, s s2) {
        this(v, s, s1, ocafeImage0, tableType0, ((v4 & 0x20) == 0 ? tableOptionType0 : null), joinCondition0, v1, v2, v3, otableCreator0, offsetDateTime0, z, z1, tableRestrictionStatus0, z2);
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.guestCount;
    }

    public final OtableCreator component11() {
        return this.creator;
    }

    public final OffsetDateTime component12() {
        return this.createdAt;
    }

    public final boolean component13() {
        return this.closeable;
    }

    public final boolean component14() {
        return this.modifiable;
    }

    public final TableRestrictionStatus component15() {
        return this.restrictionStatus;
    }

    public final boolean component16() {
        return this.defaultImage;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final OcafeImage component4() {
        return this.image;
    }

    public final TableType component5() {
        return this.tableType;
    }

    public final TableOptionType component6() {
        return this.tableOptionType;
    }

    public final JoinCondition component7() {
        return this.joinCondition;
    }

    public final long component8() {
        return this.totalPostCount;
    }

    public final int component9() {
        return this.favoriteCount;
    }

    public final Otable copy(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, JoinCondition joinCondition0, long v1, int v2, int v3, OtableCreator otableCreator0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatus tableRestrictionStatus0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(otableCreator0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        return new Otable(v, s, s1, ocafeImage0, tableType0, tableOptionType0, joinCondition0, v1, v2, v3, otableCreator0, offsetDateTime0, z, z1, tableRestrictionStatus0, z2);
    }

    public static Otable copy$default(Otable otable0, long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, TableOptionType tableOptionType0, JoinCondition joinCondition0, long v1, int v2, int v3, OtableCreator otableCreator0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatus tableRestrictionStatus0, boolean z2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otable0.tableId;
        String s2 = (v4 & 2) == 0 ? s : otable0.name;
        String s3 = (v4 & 4) == 0 ? s1 : otable0.description;
        OcafeImage ocafeImage1 = (v4 & 8) == 0 ? ocafeImage0 : otable0.image;
        TableType tableType1 = (v4 & 16) == 0 ? tableType0 : otable0.tableType;
        TableOptionType tableOptionType1 = (v4 & 0x20) == 0 ? tableOptionType0 : otable0.tableOptionType;
        JoinCondition joinCondition1 = (v4 & 0x40) == 0 ? joinCondition0 : otable0.joinCondition;
        long v6 = (v4 & 0x80) == 0 ? v1 : otable0.totalPostCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otable0.favoriteCount;
        int v8 = (v4 & 0x200) == 0 ? v3 : otable0.guestCount;
        OtableCreator otableCreator1 = (v4 & 0x400) == 0 ? otableCreator0 : otable0.creator;
        OffsetDateTime offsetDateTime1 = (v4 & 0x800) == 0 ? offsetDateTime0 : otable0.createdAt;
        boolean z3 = (v4 & 0x1000) == 0 ? z : otable0.closeable;
        boolean z4 = (v4 & 0x2000) == 0 ? z1 : otable0.modifiable;
        TableRestrictionStatus tableRestrictionStatus1 = (v4 & 0x4000) == 0 ? tableRestrictionStatus0 : otable0.restrictionStatus;
        return (v4 & 0x8000) == 0 ? otable0.copy(v5, s2, s3, ocafeImage1, tableType1, tableOptionType1, joinCondition1, v6, v7, v8, otableCreator1, offsetDateTime1, z3, z4, tableRestrictionStatus1, z2) : otable0.copy(v5, s2, s3, ocafeImage1, tableType1, tableOptionType1, joinCondition1, v6, v7, v8, otableCreator1, offsetDateTime1, z3, z4, tableRestrictionStatus1, otable0.defaultImage);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Otable)) {
            return false;
        }
        if(this.tableId != ((Otable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((Otable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((Otable)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.image, ((Otable)object0).image)) {
            return false;
        }
        if(this.tableType != ((Otable)object0).tableType) {
            return false;
        }
        if(this.tableOptionType != ((Otable)object0).tableOptionType) {
            return false;
        }
        if(!A.areEqual(this.joinCondition, ((Otable)object0).joinCondition)) {
            return false;
        }
        if(this.totalPostCount != ((Otable)object0).totalPostCount) {
            return false;
        }
        if(this.favoriteCount != ((Otable)object0).favoriteCount) {
            return false;
        }
        if(this.guestCount != ((Otable)object0).guestCount) {
            return false;
        }
        if(!A.areEqual(this.creator, ((Otable)object0).creator)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((Otable)object0).createdAt)) {
            return false;
        }
        if(this.closeable != ((Otable)object0).closeable) {
            return false;
        }
        if(this.modifiable != ((Otable)object0).modifiable) {
            return false;
        }
        return A.areEqual(this.restrictionStatus, ((Otable)object0).restrictionStatus) ? this.defaultImage == ((Otable)object0).defaultImage : false;
    }

    public final boolean getCloseable() {
        return this.closeable;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final OtableCreator getCreator() {
        return this.creator;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final JoinCondition getJoinCondition() {
        return this.joinCondition;
    }

    public final boolean getModifiable() {
        return this.modifiable;
    }

    public final String getName() {
        return this.name;
    }

    public final TableRestrictionStatus getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableOptionType getTableOptionType() {
        return this.tableOptionType;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        int v = z.d(this.image, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F);
        int v1 = this.tableType.hashCode();
        int v2 = 0;
        int v3 = this.tableOptionType == null ? 0 : this.tableOptionType.hashCode();
        JoinCondition joinCondition0 = this.joinCondition;
        if(joinCondition0 != null) {
            v2 = joinCondition0.hashCode();
        }
        return Boolean.hashCode(this.defaultImage) + (this.restrictionStatus.hashCode() + j0.f(j0.f(z.c(this.createdAt, (this.creator.hashCode() + j0.c(this.guestCount, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((((v1 + v) * 0x1F + v3) * 0x1F + v2) * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F)) * 0x1F, 0x1F), 0x1F, this.closeable), 0x1F, this.modifiable)) * 0x1F;
    }

    public final void setDescription(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.description = s;
    }

    public final void setImage(OcafeImage ocafeImage0) {
        A.checkNotNullParameter(ocafeImage0, "<set-?>");
        this.image = ocafeImage0;
    }

    public final OtableSimplified toOtableSimplified() {
        return new OtableSimplified(this.tableId, this.name, this.description, this.image, this.tableType, this.tableOptionType, this.restrictionStatus, this.defaultImage, this.guestCount, this.favoriteCount, this.totalPostCount, null, 0x800, null);
    }

    @Override
    public String toString() {
        String s = this.description;
        OcafeImage ocafeImage0 = this.image;
        StringBuilder stringBuilder0 = z.n("Otable(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", description=");
        stringBuilder0.append(s);
        stringBuilder0.append(", image=");
        stringBuilder0.append(ocafeImage0);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", joinCondition=");
        stringBuilder0.append(this.joinCondition);
        stringBuilder0.append(", totalPostCount=");
        stringBuilder0.append(this.totalPostCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", creator=");
        stringBuilder0.append(this.creator);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", closeable=");
        stringBuilder0.append(this.closeable);
        stringBuilder0.append(", modifiable=");
        stringBuilder0.append(this.modifiable);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}


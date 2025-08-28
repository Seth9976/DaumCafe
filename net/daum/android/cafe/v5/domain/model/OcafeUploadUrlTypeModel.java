package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "TableProfile", "UserProfile", "TableAttach", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$TableAttach;", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$TableProfile;", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$UserProfile;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeUploadUrlTypeModel implements a {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$TableAttach;", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel;", "tableId", "", "<init>", "(J)V", "getTableId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableAttach extends OcafeUploadUrlTypeModel {
        public static final int $stable;
        private final long tableId;

        public TableAttach(long v) {
            super(null);
            this.tableId = v;
        }

        public final long component1() {
            return this.tableId;
        }

        public final TableAttach copy(long v) {
            return new TableAttach(v);
        }

        public static TableAttach copy$default(TableAttach ocafeUploadUrlTypeModel$TableAttach0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = ocafeUploadUrlTypeModel$TableAttach0.tableId;
            }
            return ocafeUploadUrlTypeModel$TableAttach0.copy(v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof TableAttach ? this.tableId == ((TableAttach)object0).tableId : false;
        }

        public final long getTableId() {
            return this.tableId;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(this.tableId);
        }

        @Override
        public String toString() {
            return androidx.compose.ui.contentcapture.a.j(this.tableId, "TableAttach(tableId=", ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$TableProfile;", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableProfile extends OcafeUploadUrlTypeModel {
        public static final int $stable;
        public static final TableProfile INSTANCE;

        static {
            TableProfile.INSTANCE = new TableProfile();
        }

        private TableProfile() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof TableProfile;
        }

        @Override
        public int hashCode() {
            return 0x32772EC6;
        }

        @Override
        public String toString() {
            return "TableProfile";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel$UserProfile;", "Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlTypeModel;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UserProfile extends OcafeUploadUrlTypeModel {
        public static final int $stable;
        public static final UserProfile INSTANCE;

        static {
            UserProfile.INSTANCE = new UserProfile();
        }

        private UserProfile() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UserProfile;
        }

        @Override
        public int hashCode() {
            return 0xF3BF9933;
        }

        @Override
        public String toString() {
            return "UserProfile";
        }
    }

    public static final int $stable;

    private OcafeUploadUrlTypeModel() {
        super();
    }

    public OcafeUploadUrlTypeModel(s s0) {
        this();
    }
}


package net.daum.android.cafe.model.history;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "", "Cafe", "Table", "Companion", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Cafe;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Table;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface ReadUnreadCheckable {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Cafe;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "grpId", "", "fldId", "dataId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getFldId", "getDataId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Cafe implements ReadUnreadCheckable {
        public static final int $stable;
        private final String dataId;
        private final String fldId;
        private final String grpId;

        public Cafe(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "dataId");
            super();
            this.grpId = s;
            this.fldId = s1;
            this.dataId = s2;
        }

        public final String getDataId() {
            return this.dataId;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getGrpId() {
            return this.grpId;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u00072\u0006\u0010\t\u001A\u00020\u0007J\u0016\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u0007¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Companion;", "", "<init>", "()V", "createCafeParam", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Cafe;", "grpId", "", "fldId", "dataId", "createTableParam", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Table;", "tableId", "", "postId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        static final Companion $$INSTANCE;

        static {
            Companion.$$INSTANCE = new Companion();
        }

        private Companion() {
            super();
        }

        public final Cafe createCafeParam(String s, String s1, String s2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "dataId");
            return new Cafe(s, s1, s2);
        }

        public final Table createTableParam(long v, String s) {
            A.checkNotNullParameter(s, "postId");
            return new Table(v, s);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/history/ReadUnreadCheckable$Table;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "tableId", "", "postId", "", "<init>", "(JLjava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Table implements ReadUnreadCheckable {
        public static final int $stable;
        private final String postId;
        private final long tableId;

        public Table(long v, String s) {
            A.checkNotNullParameter(s, "postId");
            super();
            this.tableId = v;
            this.postId = s;
        }

        public final String getPostId() {
            return this.postId;
        }

        public final long getTableId() {
            return this.tableId;
        }
    }

    public static final Companion Companion;

    static {
        ReadUnreadCheckable.Companion = Companion.$$INSTANCE;
    }
}


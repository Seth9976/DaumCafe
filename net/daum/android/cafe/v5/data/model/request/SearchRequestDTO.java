package net.daum.android.cafe.v5.data.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\f\r\u000E\u000F\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO;", "", "query", "", "page", "", "<init>", "(Ljava/lang/String;I)V", "getQuery", "()Ljava/lang/String;", "getPage", "()I", "Names", "Posts", "PostsInTable", "Comments", "CommentsInTable", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Comments;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Names;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Posts;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchRequestDTO {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Comments;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO;", "query", "", "page", "", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;)V", "getSortType", "()Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static class Comments extends SearchRequestDTO {
        public static final int $stable;
        private final SearchCommentSortTypeDTO sortType;

        public Comments(String s, int v, SearchCommentSortTypeDTO searchCommentSortTypeDTO0) {
            A.checkNotNullParameter(s, "query");
            A.checkNotNullParameter(searchCommentSortTypeDTO0, "sortType");
            super(s, v, null);
            this.sortType = searchCommentSortTypeDTO0;
        }

        public final SearchCommentSortTypeDTO getSortType() {
            return this.sortType;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BR\u001A\u0010\b\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$CommentsInTable;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Comments;", "query", "", "page", "", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;", "tableId", "", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;J)V", "getTableId", "()J", "setTableId", "(J)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CommentsInTable extends Comments {
        public static final int $stable = 8;
        private long tableId;

        public CommentsInTable(String s, int v, SearchCommentSortTypeDTO searchCommentSortTypeDTO0, long v1) {
            A.checkNotNullParameter(s, "query");
            A.checkNotNullParameter(searchCommentSortTypeDTO0, "sortType");
            super(s, v, searchCommentSortTypeDTO0);
            this.tableId = v1;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final void setTableId(long v) {
            this.tableId = v;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Names;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO;", "query", "", "page", "", "searchRange", "Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchNameSortTypeDTO;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchNameSortTypeDTO;)V", "getSearchRange", "()Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "getSortType", "()Lnet/daum/android/cafe/v5/data/model/request/SearchNameSortTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Names extends SearchRequestDTO {
        public static final int $stable;
        private final SearchTargetDTO searchRange;
        private final SearchNameSortTypeDTO sortType;

        public Names(String s, int v, SearchTargetDTO searchTargetDTO0, SearchNameSortTypeDTO searchNameSortTypeDTO0) {
            A.checkNotNullParameter(s, "query");
            A.checkNotNullParameter(searchTargetDTO0, "searchRange");
            A.checkNotNullParameter(searchNameSortTypeDTO0, "sortType");
            super(s, v, null);
            this.searchRange = searchTargetDTO0;
            this.sortType = searchNameSortTypeDTO0;
        }

        public final SearchTargetDTO getSearchRange() {
            return this.searchRange;
        }

        public final SearchNameSortTypeDTO getSortType() {
            return this.sortType;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Posts;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO;", "query", "", "page", "", "searchRange", "Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "resultType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;)V", "getSearchRange", "()Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "getSortType", "()Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "getResultType", "()Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static class Posts extends SearchRequestDTO {
        public static final int $stable;
        private final SearchPostResultTypeDTO resultType;
        private final SearchTargetDTO searchRange;
        private final SearchPostSortTypeDTO sortType;

        public Posts(String s, int v, SearchTargetDTO searchTargetDTO0, SearchPostSortTypeDTO searchPostSortTypeDTO0, SearchPostResultTypeDTO searchPostResultTypeDTO0) {
            A.checkNotNullParameter(s, "query");
            A.checkNotNullParameter(searchTargetDTO0, "searchRange");
            A.checkNotNullParameter(searchPostSortTypeDTO0, "sortType");
            A.checkNotNullParameter(searchPostResultTypeDTO0, "resultType");
            super(s, v, null);
            this.searchRange = searchTargetDTO0;
            this.sortType = searchPostSortTypeDTO0;
            this.resultType = searchPostResultTypeDTO0;
        }

        public final SearchPostResultTypeDTO getResultType() {
            return this.resultType;
        }

        public final SearchTargetDTO getSearchRange() {
            return this.searchRange;
        }

        public final SearchPostSortTypeDTO getSortType() {
            return this.sortType;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rR\u001A\u0010\n\u001A\u00020\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$PostsInTable;", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Posts;", "query", "", "page", "", "sortType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "resultType", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;", "tableId", "", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;Lnet/daum/android/cafe/v5/data/model/request/SearchPostResultTypeDTO;J)V", "getTableId", "()J", "setTableId", "(J)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class PostsInTable extends Posts {
        public static final int $stable = 8;
        private long tableId;

        public PostsInTable(String s, int v, SearchPostSortTypeDTO searchPostSortTypeDTO0, SearchPostResultTypeDTO searchPostResultTypeDTO0, long v1) {
            A.checkNotNullParameter(s, "query");
            A.checkNotNullParameter(searchPostSortTypeDTO0, "sortType");
            A.checkNotNullParameter(searchPostResultTypeDTO0, "resultType");
            super(s, v, SearchTargetDTO.TABLE, searchPostSortTypeDTO0, searchPostResultTypeDTO0);
            this.tableId = v1;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final void setTableId(long v) {
            this.tableId = v;
        }
    }

    public static final int $stable;
    private final int page;
    private final String query;

    private SearchRequestDTO(String s, int v) {
        super();
        this.query = s;
        this.page = v;
    }

    public SearchRequestDTO(String s, int v, s s1) {
        this(s, v);
    }

    public final int getPage() {
        return this.page;
    }

    public final String getQuery() {
        return this.query;
    }
}


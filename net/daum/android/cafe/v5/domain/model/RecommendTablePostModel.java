package net.daum.android.cafe.v5.domain.model;

import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RecommendTablePostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "title", "contentSummary", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "createdAt", "Ljava/time/OffsetDateTime;", "writerNickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;Ljava/time/OffsetDateTime;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getContentSummary", "()Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getWriterNickname", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecommendTablePostModel implements a {
    public static final int $stable = 8;
    private final ContentSummaryModel contentSummary;
    private final OffsetDateTime createdAt;
    private final String postId;
    private final long tableId;
    private final String title;
    private final String writerNickname;

    public RecommendTablePostModel(long v, String s, String s1, ContentSummaryModel contentSummaryModel0, OffsetDateTime offsetDateTime0, String s2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s2, "writerNickname");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.contentSummary = contentSummaryModel0;
        this.createdAt = offsetDateTime0;
        this.writerNickname = s2;
    }

    public final ContentSummaryModel getContentSummary() {
        return this.contentSummary;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterNickname() {
        return this.writerNickname;
    }
}


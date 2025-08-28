package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "places", "", "Lnet/daum/android/cafe/v5/domain/model/WriteSelectTableItemInfoModel;", "title", "", "parsedContent", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPlaces", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getParsedContent", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteSelectTableModel implements a {
    public static final int $stable = 8;
    private final String parsedContent;
    private final List places;
    private final String title;

    public WriteSelectTableModel(List list0, String s, String s1) {
        A.checkNotNullParameter(list0, "places");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "parsedContent");
        super();
        this.places = list0;
        this.title = s;
        this.parsedContent = s1;
    }

    public final String getParsedContent() {
        return this.parsedContent;
    }

    public final List getPlaces() {
        return this.places;
    }

    public final String getTitle() {
        return this.title;
    }
}


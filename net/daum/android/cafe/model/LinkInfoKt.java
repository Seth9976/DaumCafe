package net.daum.android.cafe.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002\u001A\f\u0010\u0003\u001A\u00020\u0001*\u00020\u0002H\u0002\u001A\f\u0010\u0004\u001A\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0005"}, d2 = {"isOpenGraphType", "", "Lnet/daum/android/cafe/model/LinkInfo;", "isNotVideoType", "isHiddenVideoType", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class LinkInfoKt {
    private static final boolean isHiddenVideoType(LinkInfo linkInfo0) {
        return linkInfo0.getImageUrl().length() == 0 && linkInfo0.getVideoUrl().length() > 0;
    }

    private static final boolean isNotVideoType(LinkInfo linkInfo0) {
        return linkInfo0.getVideoUrl().length() == 0;
    }

    public static final boolean isOpenGraphType(LinkInfo linkInfo0) {
        A.checkNotNullParameter(linkInfo0, "<this>");
        return LinkInfoKt.isNotVideoType(linkInfo0) || LinkInfoKt.isHiddenVideoType(linkInfo0);
    }
}


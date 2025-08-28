package com.kakao.kandinsky.mosaic;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0005\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0003\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0004\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0005\u001A\u00020\u0001*\u00020\u0002\u001A\n\u0010\u0006\u001A\u00020\u0001*\u00020\u0001¨\u0006\u0007"}, d2 = {"getDeleteTrackerLayer", "", "Lcom/kakao/kandinsky/mosaic/ViewType;", "getDragTrackerLayer", "getMainTrackerLayer", "getSlideTrackerLayer", "getTypeTrackerLayer", "mosaic_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ViewTypeTrackerKt {
    public static final String getDeleteTrackerLayer(ViewType viewType0) {
        A.checkNotNullParameter(viewType0, "<this>");
        String s = viewType0.name().toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "toLowerCase(...)");
        return "delete" + s;
    }

    public static final String getDragTrackerLayer(ViewType viewType0) {
        A.checkNotNullParameter(viewType0, "<this>");
        String s = viewType0.name().toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "toLowerCase(...)");
        return s + "-resize";
    }

    public static final String getMainTrackerLayer(ViewType viewType0) {
        A.checkNotNullParameter(viewType0, "<this>");
        return viewType0 == ViewType.Mosaic ? "mosaic-tab" : "blur-tab";
    }

    public static final String getSlideTrackerLayer(ViewType viewType0) {
        A.checkNotNullParameter(viewType0, "<this>");
        String s = viewType0.name().toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "toLowerCase(...)");
        return s + "-degree";
    }

    public static final String getTypeTrackerLayer(String s) {
        A.checkNotNullParameter(s, "<this>");
        return A.areEqual(s, "Circle") ? "circle" : "square";
    }
}


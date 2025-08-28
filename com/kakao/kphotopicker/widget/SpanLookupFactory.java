package com.kakao.kphotopicker.widget;

import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006J\u0006\u0010\u0007\u001A\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/kakao/kphotopicker/widget/SpanLookupFactory;", "", "()V", "gridLayoutSpanLookup", "Lcom/kakao/kphotopicker/widget/SpanLookup;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "singleSpan", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SpanLookupFactory {
    public static final SpanLookupFactory INSTANCE;

    static {
        SpanLookupFactory.INSTANCE = new SpanLookupFactory();
    }

    private SpanLookupFactory() {
        super();
    }

    public final SpanLookup gridLayoutSpanLookup(GridLayoutManager gridLayoutManager0) {
        A.checkNotNullParameter(gridLayoutManager0, "layoutManager");
        return new SpanLookup() {
            final GridLayoutManager $layoutManager;

            {
                this.$layoutManager = gridLayoutManager0;
                super();
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanCount() {
                return this.$layoutManager.getSpanCount();
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanIndex(int v) {
                return this.$layoutManager.getSpanSizeLookup().getSpanIndex(v, this.getSpanCount());
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanSize(int v) {
                return this.$layoutManager.getSpanSizeLookup().getSpanSize(v);
            }
        };
    }

    public final SpanLookup singleSpan() {
        return new com.kakao.kphotopicker.widget.SpanLookupFactory.singleSpan.1();

        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0003H\u0016J\u0010\u0010\b\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0003H\u0016R\u0014\u0010\u0002\u001A\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"com/kakao/kphotopicker/widget/SpanLookupFactory$singleSpan$1", "Lcom/kakao/kphotopicker/widget/SpanLookup;", "spanCount", "", "getSpanCount", "()I", "getSpanIndex", "itemPosition", "getSpanSize", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public final class com.kakao.kphotopicker.widget.SpanLookupFactory.singleSpan.1 implements SpanLookup {
            public com.kakao.kphotopicker.widget.SpanLookupFactory.singleSpan.1() {
                super();
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanCount() {
                return 1;
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanIndex(int v) {
                return 0;
            }

            @Override  // com.kakao.kphotopicker.widget.SpanLookup
            public int getSpanSize(int v) {
                return 1;
            }
        }

    }
}


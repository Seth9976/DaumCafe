package com.kakao.kandinsky.core.filter.filter;

import M7.e;
import android.content.res.AssetManager;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.FilterAdjustment;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0002J\u0014\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\r\u001A\u00020\u000ER\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/FilterFactory;", "", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "assetManager", "Landroid/content/res/AssetManager;", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Landroid/content/res/AssetManager;)V", "createFilter", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "filterAdjustment", "Lcom/kakao/kandinsky/core/kdphoto/FilterAdjustment;", "createFilterList", "", "filter", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilterFactory {
    private final AssetManager assetManager;
    private final GLResourcesProvider glResourcesProvider;

    public FilterFactory(GLResourcesProvider gLResourcesProvider0, AssetManager assetManager0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(assetManager0, "assetManager");
        super();
        this.glResourcesProvider = gLResourcesProvider0;
        this.assetManager = assetManager0;
    }

    private final BaseFilter createFilter(FilterAdjustment filterAdjustment0) {
        return A.areEqual(filterAdjustment0.getModule(), "lookup512") ? new Lookup512Filter(this.glResourcesProvider, this.assetManager, filterAdjustment0.getParams()) : new PassFilter(this.glResourcesProvider);
    }

    public final List createFilterList(Filter filter0) {
        A.checkNotNullParameter(filter0, "filter");
        Iterable iterable0 = s0.sortedWith(filter0.getAdjustments(), new com.kakao.kandinsky.core.filter.filter.FilterFactory.createFilterList..inlined.sortedBy.1());
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(this.createFilter(((FilterAdjustment)object0)));
        }
        return list0;

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000E\u0010\u0003\u001A\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "M7/c", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class com.kakao.kandinsky.core.filter.filter.FilterFactory.createFilterList..inlined.sortedBy.1 implements Comparator {
            public com.kakao.kandinsky.core.filter.filter.FilterFactory.createFilterList..inlined.sortedBy.1() {
                super();
            }

            @Override
            public final int compare(Object object0, Object object1) {
                return e.compareValues(((FilterAdjustment)object0).getAdjustmentId(), ((FilterAdjustment)object1).getAdjustmentId());
            }
        }

    }
}


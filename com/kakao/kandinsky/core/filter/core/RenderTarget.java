package com.kakao.kandinsky.core.filter.core;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001A\u00020\u00068&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\u000B\u001A\u00020\u00068&X¦\u0004¢\u0006\u0006\u001A\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Lcom/kakao/kandinsky/core/filter/core/RenderTarget;", "", "Lkotlin/L;", "bind", "()V", "unBind", "", "getWidth", "()I", "width", "getHeight", "height", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface RenderTarget {
    void bind();

    int getHeight();

    int getWidth();

    void unBind();
}


package com.kakao.kandinsky.core.filter.filter;

import android.graphics.Bitmap;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.GLTools;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001D\u0010\r\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u0010\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001A\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R%\u0010\u0019\u001A\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000F0\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/FilterChain;", "", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "filterList", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Ljava/util/List;)V", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture", "", "intensity", "execute", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;F)Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "Landroid/graphics/Bitmap;", "capture", "()Landroid/graphics/Bitmap;", "Lkotlin/L;", "delete", "()V", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "Ljava/util/List;", "", "", "stepCaptureList", "Ljava/util/Map;", "getStepCaptureList", "()Ljava/util/Map;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FilterChain {
    private final List filterList;
    private final GLResourcesProvider glResourcesProvider;
    private final Map stepCaptureList;

    public FilterChain(GLResourcesProvider gLResourcesProvider0, List list0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(list0, "filterList");
        super();
        this.glResourcesProvider = gLResourcesProvider0;
        this.filterList = list0;
        this.stepCaptureList = new LinkedHashMap();
    }

    public final Bitmap capture() {
        BaseFilter baseFilter0 = (BaseFilter)s0.lastOrNull(this.filterList);
        return baseFilter0 == null ? null : baseFilter0.capture();
    }

    public final void delete() {
        for(Object object0: this.filterList) {
            ((BaseFilter)object0).release();
        }
        GLTools.checkGLError$default(GLTools.INSTANCE, "chain release", false, 2, null);
    }

    public final GLTexture execute(GLTexture gLTexture0, float f) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        int v = 0;
        GLTexture gLTexture1 = gLTexture0;
        for(Object object0: this.filterList) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            GLTexture gLTexture2 = ((BaseFilter)object0).execute(gLTexture1, f);
            if(!A.areEqual(gLTexture1, gLTexture0)) {
                this.glResourcesProvider.releaseTexture(gLTexture1);
            }
            GLTools.INSTANCE.checkGLError("filter(" + ((BaseFilter)object0) + ") execute", true);
            gLTexture1 = gLTexture2;
            ++v;
        }
        return gLTexture1;
    }

    public final Map getStepCaptureList() {
        return this.stepCaptureList;
    }
}


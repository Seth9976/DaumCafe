package com.kakao.kandinsky.core.filter.filter;

import android.graphics.Bitmap;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.GLTools;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000B\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\u000E\u0010\u000FJ\r\u0010\u0011\u001A\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/MosaicChain;", "", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "", "Lcom/kakao/kandinsky/core/filter/filter/MosaicFilter;", "mosaicList", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Ljava/util/List;)V", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture", "execute", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "Landroid/graphics/Bitmap;", "capture", "()Landroid/graphics/Bitmap;", "Lkotlin/L;", "delete", "()V", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "Ljava/util/List;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicChain {
    private final GLResourcesProvider glResourcesProvider;
    private final List mosaicList;

    public MosaicChain(GLResourcesProvider gLResourcesProvider0, List list0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(list0, "mosaicList");
        super();
        this.glResourcesProvider = gLResourcesProvider0;
        this.mosaicList = list0;
    }

    public final Bitmap capture() {
        MosaicFilter mosaicFilter0 = (MosaicFilter)s0.lastOrNull(this.mosaicList);
        return mosaicFilter0 == null ? null : mosaicFilter0.capture();
    }

    public final void delete() {
        for(Object object0: this.mosaicList) {
            ((MosaicFilter)object0).release();
        }
        GLTools.checkGLError$default(GLTools.INSTANCE, "mosaic chain release", false, 2, null);
    }

    public final GLTexture execute(GLTexture gLTexture0) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        GLTexture gLTexture1 = gLTexture0;
        for(Object object0: this.mosaicList) {
            GLTexture gLTexture2 = BaseFilter.execute$default(((MosaicFilter)object0), gLTexture1, 0.0f, 2, null);
            if(!A.areEqual(gLTexture1, gLTexture0)) {
                this.glResourcesProvider.releaseTexture(gLTexture1);
            }
            GLTools.INSTANCE.checkGLError("mosaic(" + ((MosaicFilter)object0) + ") execute", true);
            gLTexture1 = gLTexture2;
        }
        return gLTexture1;
    }
}


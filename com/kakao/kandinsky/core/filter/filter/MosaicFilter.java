package com.kakao.kandinsky.core.filter.filter;

import android.util.Size;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.shader.MosaicShader;
import com.kakao.kandinsky.core.filter.shader.TextureShader;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\t\u001A\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/MosaicFilter;", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "position", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "originBitmapSize", "Landroid/util/Size;", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/kdphoto/Mosaic;Landroid/util/Size;)V", "shader", "Lcom/kakao/kandinsky/core/filter/shader/MosaicShader;", "getShader", "()Lcom/kakao/kandinsky/core/filter/shader/MosaicShader;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicFilter extends BaseFilter {
    private final MosaicShader shader;

    public MosaicFilter(GLResourcesProvider gLResourcesProvider0, Mosaic mosaic0, Size size0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(mosaic0, "position");
        A.checkNotNullParameter(size0, "originBitmapSize");
        super(gLResourcesProvider0);
        this.shader = new MosaicShader(gLResourcesProvider0, mosaic0, size0);
    }

    public MosaicShader getShader() {
        return this.shader;
    }

    @Override  // com.kakao.kandinsky.core.filter.filter.BaseFilter
    public TextureShader getShader() {
        return this.getShader();
    }
}


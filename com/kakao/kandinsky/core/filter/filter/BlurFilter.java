package com.kakao.kandinsky.core.filter.filter;

import android.util.Size;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.shader.BlurShader;
import com.kakao.kandinsky.core.filter.shader.TextureShader;
import com.kakao.kandinsky.core.kdphoto.Blur;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0002\u0010\nR\u0014\u0010\u000B\u001A\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/BlurFilter;", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "blur", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "originBitmapSize", "Landroid/util/Size;", "index", "", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/kdphoto/Blur;Landroid/util/Size;I)V", "shader", "Lcom/kakao/kandinsky/core/filter/shader/BlurShader;", "getShader", "()Lcom/kakao/kandinsky/core/filter/shader/BlurShader;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BlurFilter extends BaseFilter {
    private final BlurShader shader;

    public BlurFilter(GLResourcesProvider gLResourcesProvider0, Blur blur0, Size size0, int v) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(blur0, "blur");
        A.checkNotNullParameter(size0, "originBitmapSize");
        super(gLResourcesProvider0);
        this.shader = new BlurShader(gLResourcesProvider0, blur0, size0, v);
    }

    public BlurShader getShader() {
        return this.shader;
    }

    @Override  // com.kakao.kandinsky.core.filter.filter.BaseFilter
    public TextureShader getShader() {
        return this.getShader();
    }
}


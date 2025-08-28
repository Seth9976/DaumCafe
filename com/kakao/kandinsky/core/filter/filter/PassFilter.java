package com.kakao.kandinsky.core.filter.filter;

import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.shader.TexturePassShader;
import com.kakao.kandinsky.core.filter.shader.TextureShader;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/PassFilter;", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;)V", "shader", "Lcom/kakao/kandinsky/core/filter/shader/TexturePassShader;", "getShader", "()Lcom/kakao/kandinsky/core/filter/shader/TexturePassShader;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PassFilter extends BaseFilter {
    private final TexturePassShader shader;

    public PassFilter(GLResourcesProvider gLResourcesProvider0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        super(gLResourcesProvider0);
        this.shader = new TexturePassShader(gLResourcesProvider0, false, 2, null);
    }

    public TexturePassShader getShader() {
        return this.shader;
    }

    @Override  // com.kakao.kandinsky.core.filter.filter.BaseFilter
    public TextureShader getShader() {
        return this.getShader();
    }
}


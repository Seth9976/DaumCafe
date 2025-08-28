package com.kakao.kandinsky.core.filter.shader;

import android.opengl.GLES20;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.TextureMesh;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\fH\u0014¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0014\u001A\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001A\u00020\n8&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/TwoTextureShader;", "Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;", "mesh", "", "fs", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;Ljava/lang/String;)V", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture", "", "intensity", "Lkotlin/L;", "bind", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;F)V", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;", "", "inputTex2Location", "I", "getInputTexture2", "()Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture2", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class TwoTextureShader extends TextureShader {
    private final GLResourcesProvider glResourcesProvider;
    private final int inputTex2Location;
    private final TextureMesh mesh;

    public TwoTextureShader(GLResourcesProvider gLResourcesProvider0, TextureMesh textureMesh0, String s) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(textureMesh0, "mesh");
        A.checkNotNullParameter(s, "fs");
        super(gLResourcesProvider0, textureMesh0, s, null, 8, null);
        this.glResourcesProvider = gLResourcesProvider0;
        this.mesh = textureMesh0;
        this.inputTex2Location = this.getProgram().uniformLocation("inputTexture2");
    }

    @Override  // com.kakao.kandinsky.core.filter.shader.TextureShader
    public void bind(GLTexture gLTexture0, float f) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        super.bind(gLTexture0, f);
        GLES20.glActiveTexture(0x84C1);
        GLES20.glBindTexture(this.getInputTexture2().getTarget(), this.getInputTexture2().getId());
        GLES20.glUniform1i(this.inputTex2Location, 1);
    }

    public abstract GLTexture getInputTexture2();
}


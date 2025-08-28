package com.kakao.kandinsky.core.filter.io;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.shader.TexturePassShader;
import com.kakao.kandinsky.core.filter.shader.TextureShader;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\n\u001A\u00020\t2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\u000E\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u000E\u0010\u000FJ\r\u0010\u0010\u001A\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001A\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001A\u00020\u00068\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001A"}, d2 = {"Lcom/kakao/kandinsky/core/filter/io/SurfaceOutput;", "", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;)V", "Landroid/util/Size;", "inputSize", "outputSize", "Lkotlin/L;", "updateMatrix", "(Landroid/util/Size;Landroid/util/Size;)V", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "input", "execute", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)V", "delete", "()V", "Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "shader", "Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "Landroid/util/Size;", "getOutputSize", "()Landroid/util/Size;", "setOutputSize", "(Landroid/util/Size;)V", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SurfaceOutput {
    private Size outputSize;
    private final TextureShader shader;

    public SurfaceOutput(GLResourcesProvider gLResourcesProvider0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        super();
        this.shader = new TexturePassShader(gLResourcesProvider0, false, 2, null);
        this.outputSize = new Size(0, 0);
    }

    public final void delete() {
        this.shader.release();
    }

    public final void execute(GLTexture gLTexture0) {
        A.checkNotNullParameter(gLTexture0, "input");
        if(this.outputSize.getWidth() <= 0 && this.outputSize.getHeight() <= 0) {
            throw new RuntimeException("invalid surfaceOutput.outputSize " + this.outputSize);
        }
        this.updateMatrix(gLTexture0.getSize(), this.outputSize);
        GLES20.glBindFramebuffer(0x8D40, 0);
        TextureShader.draw$default(this.shader, gLTexture0, this.outputSize, 0.0f, 4, null);
    }

    public final Size getOutputSize() {
        return this.outputSize;
    }

    public final void setOutputSize(Size size0) {
        A.checkNotNullParameter(size0, "<set-?>");
        this.outputSize = size0;
    }

    private final void updateMatrix(Size size0, Size size1) {
        float[] arr_f = new float[16];
        Matrix.setIdentityM(arr_f, 0);
        Matrix.scaleM(arr_f, 0, 1.0f, -1.0f, 1.0f);
        this.shader.setMvpMatrix(arr_f);
    }
}


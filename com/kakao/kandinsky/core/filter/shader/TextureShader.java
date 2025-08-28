package com.kakao.kandinsky.core.filter.shader;

import android.opengl.GLES20;
import android.util.Size;
import com.kakao.kandinsky.core.filter.gl.GLProgram;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.TextureMesh;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\b\b\u0010\u0018\u0000 12\u00020\u0001:\u00011B)\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\b\u001A\u00020\u0006\u00A2\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000BH\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0011J\'\u0010\u0017\u001A\u00020\r2\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u001F\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u0015H\u0014\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\r\u0010\u001B\u001A\u00020\r\u00A2\u0006\u0004\b\u001B\u0010\u0011R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010\u001CR\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010\u001DR\u001A\u0010\u001F\u001A\u00020\u001E8\u0004X\u0084\u0004\u00A2\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u0014\u0010$\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010\'\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\'\u0010%R\u0014\u0010(\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b(\u0010%R\u0014\u0010)\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b)\u0010%R\"\u0010+\u001A\u00020*8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.\"\u0004\b/\u00100\u00A8\u00062"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;", "mesh", "", "fs", "vs", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/util/Size;", "outputSize", "Lkotlin/L;", "updateViewPort", "(Landroid/util/Size;)V", "programBind", "()V", "programUnBind", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture", "", "intensity", "draw", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;Landroid/util/Size;F)V", "bind", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;F)V", "release", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "Lcom/kakao/kandinsky/core/filter/gl/TextureMesh;", "Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "program", "Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "getProgram", "()Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "", "positionLocation", "I", "texCoordLocation", "mvpMatrixLocation", "textureOriginLocation", "intensityLocation", "", "mvpMatrix", "[F", "getMvpMatrix", "()[F", "setMvpMatrix", "([F)V", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class TextureShader {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/TextureShader$Companion;", "", "()V", "IDENTITY_MATRIX", "", "NAME_NOT_FOUND", "", "VERTEX_SHADER_CODE", "", "getVERTEX_SHADER_CODE", "()Ljava/lang/String;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String getVERTEX_SHADER_CODE() {
            return TextureShader.VERTEX_SHADER_CODE;
        }
    }

    public static final Companion Companion = null;
    private static final float[] IDENTITY_MATRIX = null;
    private static final int NAME_NOT_FOUND = -1;
    private static final String VERTEX_SHADER_CODE;
    private final GLResourcesProvider glResourcesProvider;
    private final int intensityLocation;
    private final TextureMesh mesh;
    private float[] mvpMatrix;
    private final int mvpMatrixLocation;
    private final int positionLocation;
    private final GLProgram program;
    private final int texCoordLocation;
    private final int textureOriginLocation;

    static {
        TextureShader.Companion = new Companion(null);
        TextureShader.IDENTITY_MATRIX = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        TextureShader.VERTEX_SHADER_CODE = "attribute vec4 a_position;\nattribute vec2 a_texCoord;\nvarying vec2 v_texCoord;\nuniform mat4 u_mvpMatrix;\nvoid main() {\n    gl_Position = u_mvpMatrix * a_position; \n    v_texCoord = a_texCoord;\n}";
    }

    public TextureShader(GLResourcesProvider gLResourcesProvider0, TextureMesh textureMesh0, String s, String s1) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(textureMesh0, "mesh");
        A.checkNotNullParameter(s, "fs");
        A.checkNotNullParameter(s1, "vs");
        super();
        this.glResourcesProvider = gLResourcesProvider0;
        this.mesh = textureMesh0;
        GLProgram gLProgram0 = gLResourcesProvider0.getProgram(s1, s);
        this.program = gLProgram0;
        this.positionLocation = gLProgram0.attribLocation("a_position");
        this.texCoordLocation = gLProgram0.attribLocation("a_texCoord");
        this.mvpMatrixLocation = gLProgram0.uniformLocation("u_mvpMatrix");
        this.textureOriginLocation = gLProgram0.uniformLocation("texOrigin");
        this.intensityLocation = gLProgram0.uniformLocation("intensity");
        this.mvpMatrix = TextureShader.IDENTITY_MATRIX;
    }

    public TextureShader(GLResourcesProvider gLResourcesProvider0, TextureMesh textureMesh0, String s, String s1, int v, s s2) {
        if((v & 8) != 0) {
            s1 = TextureShader.VERTEX_SHADER_CODE;
        }
        this(gLResourcesProvider0, textureMesh0, s, s1);
    }

    public void bind(GLTexture gLTexture0, float f) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        int v = this.mvpMatrixLocation;
        if(v != -1) {
            GLES20.glUniformMatrix4fv(v, 1, false, this.mvpMatrix, 0);
        }
        if(this.textureOriginLocation != -1) {
            GLES20.glActiveTexture(0x84C0);
            GLES20.glBindTexture(gLTexture0.getTarget(), gLTexture0.getId());
            GLES20.glUniform1i(this.textureOriginLocation, 0);
        }
        int v1 = this.intensityLocation;
        if(v1 != -1) {
            GLES20.glUniform1f(v1, f);
        }
    }

    public final void draw(GLTexture gLTexture0, Size size0, float f) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        A.checkNotNullParameter(size0, "outputSize");
        this.updateViewPort(size0);
        this.programBind();
        this.bind(gLTexture0, f);
        this.mesh.draw(this.positionLocation, this.texCoordLocation);
        this.programUnBind();
    }

    public static void draw$default(TextureShader textureShader0, GLTexture gLTexture0, Size size0, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw");
        }
        if((v & 4) != 0) {
            f = 1.0f;
        }
        textureShader0.draw(gLTexture0, size0, f);
    }

    public final float[] getMvpMatrix() {
        return this.mvpMatrix;
    }

    public final GLProgram getProgram() {
        return this.program;
    }

    private final void programBind() {
        this.program.use();
    }

    private final void programUnBind() {
        GLES20.glUseProgram(0);
    }

    public final void release() {
        this.glResourcesProvider.evictProgram(this.program);
        this.mesh.release();
    }

    public final void setMvpMatrix(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "<set-?>");
        this.mvpMatrix = arr_f;
    }

    private final void updateViewPort(Size size0) {
        GLES20.glViewport(0, 0, size0.getWidth(), size0.getHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(0x4000);
    }
}


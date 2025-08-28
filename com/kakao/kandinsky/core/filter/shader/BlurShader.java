package com.kakao.kandinsky.core.filter.shader;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.Size;
import android.util.SizeF;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.TextureMesh;
import com.kakao.kandinsky.core.kdphoto.Blur.Type;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u001E2\u00020\u0001:\u0001\u001EB\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BJ\u001F\u0010\u000E\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\bH\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\r\u001A\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u0018\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001A\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001A\u0010\u0017R\u0014\u0010\u001B\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001B\u0010\u0017R\u0014\u0010\u001C\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001C\u0010\u0017R\u0014\u0010\u001D\u001A\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001D\u0010\u0017¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/BlurShader;", "Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "Landroid/util/Size;", "originBitmapSize", "", "index", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/kdphoto/Blur;Landroid/util/Size;I)V", "", "intensity", "calculateStrength", "(FI)F", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "inputTexture", "Lkotlin/L;", "bind", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;F)V", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "Landroid/util/Size;", "I", "positionLocation", "resolutionLocation", "pointerArrayLocation", "textureSizeRatioLocation", "typeIsCircleLocation", "strengthLocation", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BlurShader extends TextureShader {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/BlurShader$Companion;", "", "()V", "FRAGMENT_SHADER", "", "UNIFORM_POINTER_ARRAY", "UNIFORM_POSITION", "UNIFORM_RESOLUTION", "UNIFORM_STRENGTH", "UNIFORM_TEXTURE_SIZE_RATIO", "UNIFORM_TYPE_IS_CIRCLE", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String FRAGMENT_SHADER = null;
    private static final String UNIFORM_POINTER_ARRAY = "points";
    private static final String UNIFORM_POSITION = "position";
    private static final String UNIFORM_RESOLUTION = "resolution";
    private static final String UNIFORM_STRENGTH = "strength";
    private static final String UNIFORM_TEXTURE_SIZE_RATIO = "textureSizeRatio";
    private static final String UNIFORM_TYPE_IS_CIRCLE = "isCircle";
    private final Blur blur;
    private final int index;
    private final Size originBitmapSize;
    private final int pointerArrayLocation;
    private final int positionLocation;
    private final int resolutionLocation;
    private final int strengthLocation;
    private final int textureSizeRatioLocation;
    private final int typeIsCircleLocation;

    static {
        BlurShader.Companion = new Companion(null);
        BlurShader.FRAGMENT_SHADER = "precision highp float;\n\nconst int MAX_SIZE = 128;\n\nuniform sampler2D texOrigin;\nuniform vec2 points[4];\nuniform vec2 position;\nuniform vec2 resolution;\nuniform vec2 textureSizeRatio;\nuniform int isCircle;\n\nuniform float strength;\n    \nvarying vec2 v_texCoord;\n\nfloat sign(vec2 p1, vec2 p2, vec2 p3) {\n  return (p1.x - p3.x) * (p2.y - p3.y) - (p2.x - p3.x) * (p1.y - p3.y);\n}\n\nbool pointInTriangle(vec2 pt, vec2 v1, vec2 v2, vec2 v3){\n  bool b1 = sign(pt, v1, v2) < 0.0;\n  bool b2 = sign(pt, v2, v3) < 0.0;\n  bool b3 = sign(pt, v3, v1) < 0.0;\n\n  return ((b1 == b2) && (b2 == b3));\n}\n\nbool isInRectangle(vec2 offset){\n    return pointInTriangle(offset, points[0], points[1], points[2]) \n    || pointInTriangle(offset, points[0], points[2], points[3]);\n}\n\nbool isInCircle(vec2 offset){\n    float width = distance(points[0], points[1]);\n    float radius = width / 2.0;\n    \n    float threshold = 0.1;\n      \n    return distance(offset, position) <= radius + threshold;\n}\n\nvec4 kawase_blur(vec2 coord, vec2 uv, vec4 color) {\n    color += texture2D(texOrigin, coord + uv);\n    color += texture2D(texOrigin, coord - uv);\n    color += texture2D(texOrigin, coord + uv * vec2(1.0, -1.0));\n    color += texture2D(texOrigin, coord + uv * vec2(-1.0, 1.0));\n    return color;\n}\n\nvoid main() {\n    bool isInArea = false;\n\n    if(isCircle == 1) { \n        isInArea = isInCircle(gl_FragCoord.xy);\n    } else {\n        isInArea = isInRectangle(gl_FragCoord.xy); \n    }\n   \n    if (!isInArea) {\n        vec4 color = vec4(0.0);\n       \n        vec2 textureSizeRatio = textureSizeRatio;\n        vec2 textureSizeRatio05 = textureSizeRatio * 0.5;\n        vec2 uvOffset = textureSizeRatio * vec2(strength, strength) + textureSizeRatio05;\n            \n        gl_FragColor = kawase_blur(v_texCoord, uvOffset, color) * 0.25;\n    } else {\n        gl_FragColor = texture2D(texOrigin, v_texCoord);\n    }\n}";
    }

    public BlurShader(GLResourcesProvider gLResourcesProvider0, Blur blur0, Size size0, int v) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(blur0, "blur");
        A.checkNotNullParameter(size0, "originBitmapSize");
        super(gLResourcesProvider0, new TextureMesh(null, 1, null), BlurShader.FRAGMENT_SHADER, null, 8, null);
        this.blur = blur0;
        this.originBitmapSize = size0;
        this.index = v;
        this.positionLocation = this.getProgram().uniformLocation("position");
        this.resolutionLocation = this.getProgram().uniformLocation("resolution");
        this.pointerArrayLocation = this.getProgram().uniformLocation("points");
        this.textureSizeRatioLocation = this.getProgram().uniformLocation("textureSizeRatio");
        this.typeIsCircleLocation = this.getProgram().uniformLocation("isCircle");
        this.strengthLocation = this.getProgram().uniformLocation("strength");
    }

    @Override  // com.kakao.kandinsky.core.filter.shader.TextureShader
    public void bind(GLTexture gLTexture0, float f) {
        A.checkNotNullParameter(gLTexture0, "inputTexture");
        super.bind(gLTexture0, f);
        RectF rectF0 = this.blur.getAndroidRect();
        SizeF sizeF0 = this.blur.getAndroidTextureSizeRatio();
        Matrix matrix0 = new Matrix();
        float f1 = 1.0f / ((float)this.originBitmapSize.getHeight());
        matrix0.postScale(1.0f / ((float)this.originBitmapSize.getWidth()), f1);
        float[] arr_f = new float[8];
        int v = 0;
        arr_f[0] = rectF0.top;
        arr_f[1] = rectF0.left;
        arr_f[2] = rectF0.top;
        arr_f[3] = rectF0.right;
        arr_f[4] = rectF0.bottom;
        arr_f[5] = rectF0.right;
        arr_f[6] = rectF0.bottom;
        arr_f[7] = rectF0.left;
        Size size0 = gLTexture0.getSize();
        Matrix matrix1 = new Matrix();
        matrix1.postConcat(MatrixValues.toMatrix-impl(this.blur.getMatrixValues-pp_Gbr8()));
        matrix1.postConcat(matrix0);
        matrix1.postScale(((float)size0.getWidth()), ((float)size0.getHeight()));
        matrix1.mapPoints(arr_f);
        matrix1.mapRect(rectF0);
        GLES20.glUniform2fv(this.pointerArrayLocation, 4, arr_f, 0);
        float f2 = rectF0.centerX();
        float f3 = rectF0.centerY();
        GLES20.glUniform2f(this.positionLocation, f2, f3);
        float f4 = (float)size0.getWidth();
        float f5 = (float)size0.getHeight();
        GLES20.glUniform2f(this.resolutionLocation, f4, f5);
        float f6 = sizeF0.getWidth();
        float f7 = sizeF0.getHeight();
        GLES20.glUniform2f(this.textureSizeRatioLocation, f6, f7);
        int v1 = this.typeIsCircleLocation;
        if(this.blur.getBlurType() == Type.Circle) {
            v = 1;
        }
        GLES20.glUniform1i(v1, v);
        GLES20.glUniform1f(this.strengthLocation, this.calculateStrength(this.blur.getIntensity(), this.index));
    }

    private final float calculateStrength(float f, int v) {
        return ((float)Math.round(((f * 100.0f - 1.0f) / 99.0f * 90.0f + 10.0f) * 100.0f)) / 100.0f / 100.0f * (((float)v) + 0.5f);
    }
}


package com.kakao.kandinsky.core.filter.shader;

import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.TextureMesh;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/LookupShader;", "Lcom/kakao/kandinsky/core/filter/shader/TwoTextureShader;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "inputTexture2", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)V", "getInputTexture2", "()Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LookupShader extends TwoTextureShader {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/LookupShader$Companion;", "", "()V", "FSH", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion;
    private static final String FSH;
    private final GLTexture inputTexture2;

    static {
        LookupShader.Companion = new Companion(null);
        LookupShader.FSH = "precision mediump float;\n\nuniform sampler2D texOrigin;\nuniform sampler2D inputTexture2;\nuniform float intensity;\n\nvarying vec2 v_texCoord;\n\nvoid main() {\n    vec4 color = texture2D(texOrigin, v_texCoord);\n    highp float blueColor = color.b * 63.0;\n    highp vec2 quad1;\n    quad1.y = floor(floor(blueColor) / 8.0);\n    quad1.x = floor(blueColor) - (quad1.y * 8.0);\n\n    highp vec2 quad2;\n    quad2.y = floor(ceil(blueColor) / 8.0);\n    quad2.x = ceil(blueColor) - (quad2.y * 8.0);\n\n    highp vec2 texPos1;\n    texPos1.x = (quad1.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * color.r);\n    texPos1.y = (quad1.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * color.g);\n\n    highp vec2 texPos2;\n    texPos2.x = (quad2.x * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * color.r);\n    texPos2.y = (quad2.y * 0.125) + 0.5/512.0 + ((0.125 - 1.0/512.0) * color.g);\n\n    lowp vec4 newColor1 = texture2D(inputTexture2, texPos1);\n    lowp vec4 newColor2 = texture2D(inputTexture2, texPos2);\n\n    lowp vec4 resultColor = mix(newColor1, newColor2, fract(blueColor));\n    gl_FragColor = mix(color, resultColor, intensity);\n}";
    }

    public LookupShader(GLResourcesProvider gLResourcesProvider0, GLTexture gLTexture0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(gLTexture0, "inputTexture2");
        super(gLResourcesProvider0, new TextureMesh(null, 1, null), LookupShader.FSH);
        this.inputTexture2 = gLTexture0;
    }

    @Override  // com.kakao.kandinsky.core.filter.shader.TwoTextureShader
    public GLTexture getInputTexture2() {
        return this.inputTexture2;
    }
}


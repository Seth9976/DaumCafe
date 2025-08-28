package com.kakao.kandinsky.core.filter.shader;

import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.TextureMesh;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/TexturePassShader;", "Lcom/kakao/kandinsky/core/filter/shader/TextureShader;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "useExternalTexture", "", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Z)V", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TexturePassShader extends TextureShader {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/TexturePassShader$Companion;", "", "()V", "FRAGMENT_SHADER", "", "FRAGMENT_SHADER_EXTERNAL", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion;
    private static final String FRAGMENT_SHADER;
    private static final String FRAGMENT_SHADER_EXTERNAL;

    static {
        TexturePassShader.Companion = new Companion(null);
        TexturePassShader.FRAGMENT_SHADER_EXTERNAL = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES texOrigin;\nvarying vec2 v_texCoord;\nvoid main() {\n    gl_FragColor = texture2D(texOrigin, v_texCoord);\n}";
        TexturePassShader.FRAGMENT_SHADER = "precision mediump float;\nuniform sampler2D texOrigin;\nvarying  vec2 v_texCoord;\nvoid main() {\n    gl_FragColor = texture2D(texOrigin, v_texCoord);\n}";
    }

    public TexturePassShader(GLResourcesProvider gLResourcesProvider0, boolean z) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        super(gLResourcesProvider0, new TextureMesh(null, 1, null), (z ? TexturePassShader.FRAGMENT_SHADER_EXTERNAL : TexturePassShader.FRAGMENT_SHADER), null, 8, null);
    }

    public TexturePassShader(GLResourcesProvider gLResourcesProvider0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(gLResourcesProvider0, z);
    }
}


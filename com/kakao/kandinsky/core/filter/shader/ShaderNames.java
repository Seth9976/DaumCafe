package com.kakao.kandinsky.core.filter.shader;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000E\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/kakao/kandinsky/core/filter/shader/ShaderNames;", "", "()V", "ATTRIB_POSITION", "", "ATTRIB_TEXCOORD", "TEXTURE_INPUT", "TEXTURE_INPUT2", "TEXTURE_INPUT3", "UNIFORM_FRAME", "UNIFORM_INTENSITY", "UNIFORM_MVP_MATRIX", "UNIFORM_TEXEL_HEIGHT", "UNIFORM_TEXEL_SIZE", "UNIFORM_TEXEL_WIDTH", "UNIFORM_TEX_MATRIX", "UNIFORM_TIME", "VARYING_TEX_COORD", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ShaderNames {
    public static final String ATTRIB_POSITION = "a_position";
    public static final String ATTRIB_TEXCOORD = "a_texCoord";
    public static final ShaderNames INSTANCE = null;
    public static final String TEXTURE_INPUT = "texOrigin";
    public static final String TEXTURE_INPUT2 = "inputTexture2";
    public static final String TEXTURE_INPUT3 = "inputTexture3";
    public static final String UNIFORM_FRAME = "u_frame";
    public static final String UNIFORM_INTENSITY = "intensity";
    public static final String UNIFORM_MVP_MATRIX = "u_mvpMatrix";
    public static final String UNIFORM_TEXEL_HEIGHT = "texelHeight";
    public static final String UNIFORM_TEXEL_SIZE = "u_texelSize";
    public static final String UNIFORM_TEXEL_WIDTH = "texelWidth";
    public static final String UNIFORM_TEX_MATRIX = "u_texMatrix";
    public static final String UNIFORM_TIME = "u_time";
    public static final String VARYING_TEX_COORD = "v_texCoord";

    static {
        ShaderNames.INSTANCE = new ShaderNames();
    }

    private ShaderNames() {
        super();
    }
}


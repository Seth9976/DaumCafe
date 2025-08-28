package com.kakao.kandinsky.core.filter.gl;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\b\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001D\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000E¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001A\u00020\u000B2\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001A\u00020\u000B2\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001A\u00020\u000B¢\u0006\u0004\b\u0019\u0010\u0003R\u0014\u0010\u001B\u001A\u00020\u001A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u001A\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00110\u001D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001E\u0010\u001F¨\u0006 "}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "", "<init>", "()V", "", "vs", "fs", "Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "getProgram", "(Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "program", "Lkotlin/L;", "evictProgram", "(Lcom/kakao/kandinsky/core/filter/gl/GLProgram;)V", "", "width", "height", "Lcom/kakao/kandinsky/core/filter/gl/GLBufferTexture;", "acquireTexture", "(II)Lcom/kakao/kandinsky/core/filter/gl/GLBufferTexture;", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "texture", "releaseTexture", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)V", "retainTexture", "release", "Lcom/kakao/kandinsky/core/filter/gl/ProgramCache;", "programCache", "Lcom/kakao/kandinsky/core/filter/gl/ProgramCache;", "Lcom/kakao/kandinsky/core/filter/gl/TexturePool;", "texturePool", "Lcom/kakao/kandinsky/core/filter/gl/TexturePool;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLResourcesProvider {
    private final ProgramCache programCache;
    private final TexturePool texturePool;

    public GLResourcesProvider() {
        super();
        this.programCache = new ProgramCache();
        this.texturePool = new TexturePool(com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/kakao/kandinsky/core/filter/gl/GLBufferTexture;", "width", "", "height", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1 extends Lambda implements p {
            public static final com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1 INSTANCE;

            static {
                com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1.INSTANCE = new com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1();
            }

            public com.kakao.kandinsky.core.filter.gl.GLResourcesProvider.texturePool.1() {
                super(2);
            }

            public final GLBufferTexture invoke(int v, int v1) {
                return new GLBufferTexture(v, v1, null, 0, 0, false, 60, null);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
            }
        }

    }

    public final GLBufferTexture acquireTexture(int v, int v1) {
        return (GLBufferTexture)this.texturePool.get(v, v1);
    }

    public final void evictProgram(GLProgram gLProgram0) {
        A.checkNotNullParameter(gLProgram0, "program");
        this.programCache.evict(gLProgram0);
    }

    public final GLProgram getProgram(String s, String s1) {
        A.checkNotNullParameter(s, "vs");
        A.checkNotNullParameter(s1, "fs");
        return this.programCache.getProgram(s, s1);
    }

    public final void release() {
        this.programCache.release();
        this.texturePool.clear();
    }

    public final void releaseTexture(GLTexture gLTexture0) {
        A.checkNotNullParameter(gLTexture0, "texture");
        if(gLTexture0 instanceof GLBufferTexture) {
            this.texturePool.release(gLTexture0);
            return;
        }
        gLTexture0.delete();
    }

    public final void retainTexture(GLTexture gLTexture0) {
        A.checkNotNullParameter(gLTexture0, "texture");
        if(gLTexture0 instanceof GLBufferTexture) {
            this.texturePool.retain(gLTexture0);
        }
    }
}


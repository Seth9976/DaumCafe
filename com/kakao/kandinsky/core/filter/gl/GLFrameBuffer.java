package com.kakao.kandinsky.core.filter.gl;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.kakao.kandinsky.core.filter.core.RenderTarget;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u0010\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001A\u00020\u000F2\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\r\u0010\u0014\u001A\u00020\u000F¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001A\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001A\u00020\u000F¢\u0006\u0004\b\u0016\u0010\u0011R\u0018\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0017\u0010\u0018\u001A\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001BR\u0014\u0010\n\u001A\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u001BR\u0014\u0010\u000B\u001A\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u001D\u0010\u001B¨\u0006\u001E"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/GLFrameBuffer;", "Lcom/kakao/kandinsky/core/filter/core/RenderTarget;", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "glTexture", "<init>", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)V", "Landroid/graphics/Bitmap;", "readPixelsAsBitmap", "()Landroid/graphics/Bitmap;", "", "width", "height", "Ljava/nio/ByteBuffer;", "readPixels", "(II)Ljava/nio/ByteBuffer;", "Lkotlin/L;", "bind", "()V", "unBind", "attachTexture", "detachTexture", "capture", "delete", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "id", "I", "getId", "()I", "getWidth", "getHeight", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GLFrameBuffer implements RenderTarget {
    private GLTexture glTexture;
    private final int id;

    public GLFrameBuffer() {
        this(null, 1, null);
    }

    public GLFrameBuffer(GLTexture gLTexture0) {
        super();
        this.glTexture = gLTexture0;
        int[] arr_v = new int[1];
        GLES20.glGenFramebuffers(1, arr_v, 0);
        this.id = b0.first(arr_v);
        GLTexture gLTexture1 = this.glTexture;
        if(gLTexture1 != null) {
            this.attachTexture(gLTexture1);
        }
    }

    public GLFrameBuffer(GLTexture gLTexture0, int v, s s0) {
        if((v & 1) != 0) {
            gLTexture0 = null;
        }
        this(gLTexture0);
    }

    public final void attachTexture(GLTexture gLTexture0) {
        A.checkNotNullParameter(gLTexture0, "glTexture");
        this.glTexture = gLTexture0;
        this.bind();
        GLES20.glFramebufferTexture2D(0x8D40, 0x8CE0, gLTexture0.getTarget(), gLTexture0.getId(), 0);
        GLTools.checkGLFramebufferError$default(GLTools.INSTANCE, "GLFramebuffer::attachTexture", false, 2, null);
        this.unBind();
    }

    @Override  // com.kakao.kandinsky.core.filter.core.RenderTarget
    public void bind() {
        GLES20.glBindFramebuffer(0x8D40, this.id);
        GLES20.glViewport(0, 0, this.getWidth(), this.getHeight());
    }

    public final Bitmap capture() {
        this.bind();
        return this.readPixelsAsBitmap();
    }

    public final void delete() {
        GLES20.glDeleteFramebuffers(1, new int[]{this.id}, 0);
    }

    public final void detachTexture() {
        GLTexture gLTexture0 = this.glTexture;
        if(gLTexture0 != null) {
            this.bind();
            GLES20.glFramebufferTexture2D(0x8D40, 0x8CE0, gLTexture0.getTarget(), 0, 0);
            GLTools.checkGLFramebufferError$default(GLTools.INSTANCE, "GLFramebuffer::detachTexture", false, 2, null);
            this.unBind();
        }
        this.glTexture = null;
    }

    @Override  // com.kakao.kandinsky.core.filter.core.RenderTarget
    public int getHeight() {
        return this.glTexture == null ? 0 : this.glTexture.getHeight();
    }

    public final int getId() {
        return this.id;
    }

    @Override  // com.kakao.kandinsky.core.filter.core.RenderTarget
    public int getWidth() {
        return this.glTexture == null ? 0 : this.glTexture.getWidth();
    }

    private final ByteBuffer readPixels(int v, int v1) {
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v * v1 * 4).order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, v, v1, 6408, 0x1401, byteBuffer0);
        byteBuffer0.rewind();
        A.checkNotNull(byteBuffer0);
        return byteBuffer0;
    }

    private final Bitmap readPixelsAsBitmap() {
        ByteBuffer byteBuffer0 = this.readPixels(this.getWidth(), this.getHeight());
        Bitmap bitmap0 = Bitmap.createBitmap(this.getWidth(), this.getHeight(), Bitmap.Config.ARGB_8888);
        A.checkNotNullExpressionValue(bitmap0, "createBitmap(...)");
        bitmap0.copyPixelsFromBuffer(byteBuffer0);
        return bitmap0;
    }

    @Override  // com.kakao.kandinsky.core.filter.core.RenderTarget
    public void unBind() {
        GLES20.glBindFramebuffer(0x8D40, 0);
    }
}


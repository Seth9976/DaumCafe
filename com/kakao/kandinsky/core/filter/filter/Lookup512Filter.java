package com.kakao.kandinsky.core.filter.filter;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import com.kakao.kandinsky.core.filter.extension.AssetExtensionKt;
import com.kakao.kandinsky.core.filter.gl.GLBitmapTexture;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.shader.LookupShader;
import com.kakao.kandinsky.core.filter.shader.TextureShader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0014\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001A\u00020\u000EX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/core/filter/filter/Lookup512Filter;", "Lcom/kakao/kandinsky/core/filter/filter/BaseFilter;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "assetManager", "Landroid/content/res/AssetManager;", "param", "", "", "(Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;Landroid/content/res/AssetManager;Ljava/util/Map;)V", "lookupBitmap", "Landroid/graphics/Bitmap;", "lookupBitmapPath", "shader", "Lcom/kakao/kandinsky/core/filter/shader/LookupShader;", "getShader", "()Lcom/kakao/kandinsky/core/filter/shader/LookupShader;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Lookup512Filter extends BaseFilter {
    private final Bitmap lookupBitmap;
    private final String lookupBitmapPath;
    private final LookupShader shader;

    public Lookup512Filter(GLResourcesProvider gLResourcesProvider0, AssetManager assetManager0, Map map0) {
        A.checkNotNullParameter(gLResourcesProvider0, "glResourcesProvider");
        A.checkNotNullParameter(assetManager0, "assetManager");
        super(gLResourcesProvider0);
        String s = map0 == null ? null : ((String)map0.get("lookup"));
        this.lookupBitmapPath = s;
        if(s == null) {
            throw new RuntimeException("fail load lookup bitmap path " + null);
        }
        Bitmap bitmap0 = AssetExtensionKt.loadBitmapFromAsset(assetManager0, s);
        this.lookupBitmap = bitmap0;
        if(bitmap0 == null) {
            throw new RuntimeException("fail load lookup bitmap " + s);
        }
        this.shader = new LookupShader(gLResourcesProvider0, new GLBitmapTexture(bitmap0));
    }

    public LookupShader getShader() {
        return this.shader;
    }

    @Override  // com.kakao.kandinsky.core.filter.filter.BaseFilter
    public TextureShader getShader() {
        return this.getShader();
    }
}


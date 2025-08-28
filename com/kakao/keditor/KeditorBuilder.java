package com.kakao.keditor;

import U7.a;
import android.content.Context;
import com.bumptech.glide.c;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.media.GlideSimpleImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0002\u00A2\u0006\u0004\b\b\u0010\tJ\u001B\u0010\r\u001A\u00020\u00002\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001B\u0010\u0011\u001A\u00020\u00102\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000F0\n\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001B\u0010\u0014\u001A\u00020\u00102\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00130\n\u00A2\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0015\u0010\u0003J%\u0010\u0018\u001A\u00020\u00102\u0016\u0010\f\u001A\u0012\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00160\n\u00A2\u0006\u0004\b\u0018\u0010\u0012J!\u0010\u001A\u001A\u00020\u00102\u0012\u0010\f\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00160\n\u00A2\u0006\u0004\b\u001A\u0010\u0012J\r\u0010\u001B\u001A\u00020\u0010\u00A2\u0006\u0004\b\u001B\u0010\u0003R\u0016\u0010\r\u001A\u00020\u000B8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b\r\u0010\u001CR\u0016\u0010\u0011\u001A\u00020\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0011\u0010\u001DR\u0018\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0014\u0010\u001ER\u0016\u0010\u001F\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R&\u0010!\u001A\u0012\u0012\u000E\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00160\n8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010#\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00160\n8\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b#\u0010\"\u00A8\u0006$"}, d2 = {"Lcom/kakao/keditor/KeditorBuilder;", "", "<init>", "()V", "", "hasGlide", "()Z", "Ljava/lang/Class;", "glideClass", "()Ljava/lang/Class;", "Lkotlin/Function0;", "Landroid/content/Context;", "block", "context", "(LU7/a;)Lcom/kakao/keditor/KeditorBuilder;", "", "Lkotlin/L;", "config", "(LU7/a;)V", "Lcom/kakao/keditor/delegate/ImageLoader;", "imageLoader", "debugMode", "", "Lcom/kakao/keditor/plugin/itemspec/RootItemSpec;", "itemSpecList", "Lcom/kakao/keditor/plugin/pluginspec/PluginSpec;", "pluginSpecs", "build", "Landroid/content/Context;", "Ljava/lang/String;", "Lcom/kakao/keditor/delegate/ImageLoader;", "isDebugMode", "Z", "itemSpecListFunction", "LU7/a;", "pluginSpecListFunction", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorBuilder {
    private String config;
    private Context context;
    private ImageLoader imageLoader;
    private boolean isDebugMode;
    private a itemSpecListFunction;
    private a pluginSpecListFunction;

    public KeditorBuilder() {
        super();
        this.config = "keditor/ke_config_internal.json";
    }

    public final void build() {
        a a3;
        a a1;
        Context context1;
        Keditor keditor0 = Keditor.INSTANCE;
        Context context0 = this.context;
        if(context0 == null) {
            A.throwUninitializedPropertyAccessException("context");
            context1 = null;
        }
        else {
            context1 = context0;
        }
        String s = this.config;
        ImageLoader imageLoader0 = this.imageLoader;
        a a0 = this.itemSpecListFunction;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("itemSpecListFunction");
            a1 = null;
        }
        else {
            a1 = a0;
        }
        a a2 = this.pluginSpecListFunction;
        if(a2 == null) {
            A.throwUninitializedPropertyAccessException("pluginSpecListFunction");
            a3 = null;
        }
        else {
            a3 = a2;
        }
        keditor0.initialize$keditor_release(context1, s, imageLoader0, a1, a3);
        if(this.imageLoader == null && this.hasGlide()) {
            keditor0.setImageLoader(GlideSimpleImageLoader.INSTANCE);
        }
        keditor0.setDebugMode$keditor_release(this.isDebugMode);
    }

    public final void config(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.config = (String)a0.invoke();
    }

    public final KeditorBuilder context(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.context = (Context)a0.invoke();
        return this;
    }

    public final void debugMode() {
        this.isDebugMode = true;
    }

    private final Class glideClass() {
        return c.class;
    }

    private final boolean hasGlide() {
        return this.glideClass() != null;
    }

    public final void imageLoader(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.imageLoader = (ImageLoader)a0.invoke();
    }

    public final void itemSpecList(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.itemSpecListFunction = a0;
    }

    public final void pluginSpecs(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.pluginSpecListFunction = a0;
    }
}


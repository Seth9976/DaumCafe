package com.davemorrissey.labs.subscaleview.decoder;

import android.graphics.Bitmap.Config;

public class CompatDecoderFactory implements DecoderFactory {
    private final Bitmap.Config bitmapConfig;
    private final Class clazz;

    public CompatDecoderFactory(Class class0) {
        this(class0, null);
    }

    public CompatDecoderFactory(Class class0, Bitmap.Config bitmap$Config0) {
        super();
        this.clazz = class0;
        this.bitmapConfig = bitmap$Config0;
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.DecoderFactory
    public Object make() {
        return this.bitmapConfig == null ? this.clazz.newInstance() : this.clazz.getConstructor(Bitmap.Config.class).newInstance(this.bitmapConfig);
    }
}


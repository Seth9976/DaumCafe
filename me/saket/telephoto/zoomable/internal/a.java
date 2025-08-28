package me.saket.telephoto.zoomable.internal;

import O.i;

public final class a implements q {
    public final DefaultTransformableState a;

    public a(DefaultTransformableState defaultTransformableState0) {
        super();
        this.a = defaultTransformableState0;
    }

    @Override  // me.saket.telephoto.zoomable.internal.q
    public void transformBy-0DeBYlg(float f, long v, float f1, long v1) {
        this.a.getOnTransformation().invoke(f, i.box-impl(v), f1, i.box-impl(v1));
    }
}


package com.kakao.keditor.plugin.pluginspec.imagegrid.layout;

public final class a implements Runnable {
    public final LayoutManager b;

    public a(LayoutManager autoTemplateLayout$LayoutManager0) {
        super();
        this.b = autoTemplateLayout$LayoutManager0;
    }

    @Override
    public final void run() {
        LayoutManager.initAllCells$lambda$2(this.b);
    }
}


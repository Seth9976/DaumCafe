package com.kakao.keditor.plugin.itemspec.table;

import android.graphics.drawable.Drawable;
import com.kakao.keditor.plugin.attrs.text.spans.KeImageSpan;
import com.kakao.keditor.plugin.databinding.KeItemTableCellBinding;

public final class a implements Runnable {
    public final TableItemSpec b;
    public final Drawable c;
    public final double d;
    public final KeItemTableCellBinding e;
    public final TableCellItem f;
    public final KeImageSpan g;
    public final KeImageSpan h;
    public final int i;
    public final int j;

    public a(TableItemSpec tableItemSpec0, Drawable drawable0, double f, KeItemTableCellBinding keItemTableCellBinding0, TableCellItem tableCellItem0, KeImageSpan keImageSpan0, KeImageSpan keImageSpan1, int v, int v1) {
        super();
        this.b = tableItemSpec0;
        this.c = drawable0;
        this.d = f;
        this.e = keItemTableCellBinding0;
        this.f = tableCellItem0;
        this.g = keImageSpan0;
        this.h = keImageSpan1;
        this.i = v;
        this.j = v1;
    }

    @Override
    public final void run() {
        com.kakao.keditor.plugin.itemspec.table.TableItemSpec.onItemBound.2.1.1.5.1.invoke$lambda$1$lambda$0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }
}


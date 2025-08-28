package com.kakao.keditor.plugin.itemspec.table;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0014¢\u0006\u0004\b\u000F\u0010\u0010R\"\u0010\u0011\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001A\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001A\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001A\u0010\u0012\u001A\u0004\b\u001B\u0010\u0014\"\u0004\b\u001C\u0010\u0016R\"\u0010\u001D\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001D\u0010\u0012\u001A\u0004\b\u001E\u0010\u0014\"\u0004\b\u001F\u0010\u0016R\"\u0010 \u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b \u0010\u0012\u001A\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\"\u0010#\u001A\u00020\t8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b#\u0010\u0012\u001A\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\"\u0010\'\u001A\u00020&8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010.\u001A\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/table/TableCellBackgroundView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/L;", "onDraw", "(Landroid/graphics/Canvas;)V", "colStartIdx", "I", "getColStartIdx", "()I", "setColStartIdx", "(I)V", "rowStartIdx", "getRowStartIdx", "setRowStartIdx", "colSpan", "getColSpan", "setColSpan", "rowSpan", "getRowSpan", "setRowSpan", "totalRow", "getTotalRow", "setTotalRow", "totalCol", "getTotalCol", "setTotalCol", "Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "style", "Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "getStyle", "()Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "setStyle", "(Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;)V", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TableCellBackgroundView extends FrameLayout {
    private int colSpan;
    private int colStartIdx;
    private final Paint paint;
    private int rowSpan;
    private int rowStartIdx;
    private TableStyle style;
    private int totalCol;
    private int totalRow;

    public TableCellBackgroundView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.colSpan = 1;
        this.rowSpan = 1;
        this.style = TableStyle.STYLE0;
        this.paint = new Paint();
    }

    public TableCellBackgroundView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0);
        this.colSpan = 1;
        this.rowSpan = 1;
        this.style = TableStyle.STYLE0;
        this.paint = new Paint();
    }

    public TableCellBackgroundView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0, v);
        this.colSpan = 1;
        this.rowSpan = 1;
        this.style = TableStyle.STYLE0;
        this.paint = new Paint();
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final int getColStartIdx() {
        return this.colStartIdx;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final int getRowStartIdx() {
        return this.rowStartIdx;
    }

    public final TableStyle getStyle() {
        return this.style;
    }

    public final int getTotalCol() {
        return this.totalCol;
    }

    public final int getTotalRow() {
        return this.totalRow;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        super.onDraw(canvas0);
        LineStyle tableStyle$LineStyle0 = this.style.getVerticalLineStyle(this.rowStartIdx, this.colStartIdx, this.totalRow, this.totalCol);
        LineStyle tableStyle$LineStyle1 = this.style.getVerticalLineStyle(this.rowStartIdx, this.colStartIdx + this.colSpan, this.totalRow, this.totalCol);
        LineStyle tableStyle$LineStyle2 = this.style.getHorizontalLineStyle(this.rowStartIdx, this.colStartIdx, this.totalRow, this.totalCol);
        LineStyle tableStyle$LineStyle3 = this.style.getHorizontalLineStyle(this.rowStartIdx + this.rowSpan, this.colStartIdx, this.totalRow, this.totalCol);
        Integer integer0 = this.style.getCellColorRes(this.rowStartIdx, this.colStartIdx, this.totalRow, this.totalCol);
        if(integer0 != null) {
            int v = h.getColor(this.getContext(), integer0.intValue());
            this.paint.setColor(v);
            this.paint.setStyle(Paint.Style.FILL);
            canvas0.drawPaint(this.paint);
        }
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        int v1 = this.colStartIdx + this.colSpan;
        int v2 = this.rowStartIdx + this.rowSpan;
        if(tableStyle$LineStyle0 != null) {
            int v3 = h.getColor(this.getContext(), tableStyle$LineStyle0.getColorRes());
            this.paint.setColor(v3);
            this.paint.setStrokeWidth(tableStyle$LineStyle0.getWidth());
            canvas0.drawLine(0.0f, 0.0f, 0.0f, ((float)this.getHeight()), this.paint);
        }
        if(v1 == this.totalCol && tableStyle$LineStyle1 != null) {
            int v4 = h.getColor(this.getContext(), tableStyle$LineStyle1.getColorRes());
            this.paint.setColor(v4);
            this.paint.setStrokeWidth(tableStyle$LineStyle1.getWidth());
            canvas0.drawLine(((float)this.getWidth()), 0.0f, ((float)this.getWidth()), ((float)this.getHeight()), this.paint);
        }
        if(tableStyle$LineStyle2 != null) {
            int v5 = h.getColor(this.getContext(), tableStyle$LineStyle2.getColorRes());
            this.paint.setColor(v5);
            this.paint.setStrokeWidth(tableStyle$LineStyle2.getWidth());
            canvas0.drawLine(0.0f, 0.0f, ((float)this.getWidth()), 0.0f, this.paint);
        }
        if(v2 == this.totalRow && tableStyle$LineStyle3 != null) {
            int v6 = h.getColor(this.getContext(), tableStyle$LineStyle3.getColorRes());
            this.paint.setColor(v6);
            this.paint.setStrokeWidth(tableStyle$LineStyle3.getWidth());
            canvas0.drawLine(0.0f, ((float)this.getHeight()), ((float)this.getWidth()), ((float)this.getHeight()), this.paint);
        }
    }

    public final void setColSpan(int v) {
        this.colSpan = v;
    }

    public final void setColStartIdx(int v) {
        this.colStartIdx = v;
    }

    public final void setRowSpan(int v) {
        this.rowSpan = v;
    }

    public final void setRowStartIdx(int v) {
        this.rowStartIdx = v;
    }

    public final void setStyle(TableStyle tableStyle0) {
        A.checkNotNullParameter(tableStyle0, "<set-?>");
        this.style = tableStyle0;
    }

    public final void setTotalCol(int v) {
        this.totalCol = v;
    }

    public final void setTotalRow(int v) {
        this.totalRow = v;
    }
}


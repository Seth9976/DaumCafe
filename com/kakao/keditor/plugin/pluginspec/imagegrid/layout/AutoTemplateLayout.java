package com.kakao.keditor.plugin.pluginspec.imagegrid.layout;

import B.e;
import Z7.B;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.DragEvent;
import android.view.View.DragShadowBuilder;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.t;
import y0.d;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001F\b\u0016\u0018\u0000 T2\u00020\u0001:\tUVWTXYZ[\\B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001A\u0004\u0018\u00010\u000B2\u0006\u0010\n\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001A\u0004\u0018\u00010\u00112\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0010\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u001D\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0014\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0018H\u0014\u00A2\u0006\u0004\b\u001B\u0010\u001CR\u0016\u0010\u001E\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001E\u0010\u001FRN\u0010#\u001A\u0014\u0012\u0006\b\u0001\u0012\u00020!\u0012\u0006\b\u0001\u0012\u00020\u000B\u0018\u00010 2\u0018\u0010\"\u001A\u0014\u0012\u0006\b\u0001\u0012\u00020!\u0012\u0006\b\u0001\u0012\u00020\u000B\u0018\u00010 8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b#\u0010$\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(R$\u0010)\u001A\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b)\u0010*\u001A\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00100\u001A\u00020/2\u0006\u0010\"\u001A\u00020/8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b0\u00101\u001A\u0004\b0\u00102\"\u0004\b3\u00104R*\u00105\u001A\u00020/2\u0006\u0010\"\u001A\u00020/8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b5\u00101\u001A\u0004\b5\u00102\"\u0004\b6\u00104R$\u00108\u001A\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b8\u00109\u001A\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010?\u001A\u0004\u0018\u00010>8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b?\u0010@\u001A\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001A\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bE\u0010F\u001A\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010K\u001A\u00020\u00062\u0006\u0010\"\u001A\u00020\u00068\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\bK\u0010L\u001A\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010Q\u001A\u00020\u00062\u0006\u0010\"\u001A\u00020\u00068\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\bQ\u0010L\u001A\u0004\bR\u0010N\"\u0004\bS\u0010P\u00A8\u0006]"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "getViewHolderAt", "(I)Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "", "x", "y", "Landroid/view/View;", "findCellAtPosition", "(FF)Landroid/view/View;", "count", "", "makeTemplate", "(I)Ljava/util/List;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/L;", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "layoutManager", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;", "", "value", "adapter", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;", "getAdapter", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;", "setAdapter", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;)V", "scrollableLayout", "Landroid/view/View;", "getScrollableLayout", "()Landroid/view/View;", "setScrollableLayout", "(Landroid/view/View;)V", "", "isAnimationEnabled", "Z", "()Z", "setAnimationEnabled", "(Z)V", "isDragAndDropEnabled", "setDragAndDropEnabled", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$OnCellDragListener;", "cellDragListener", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$OnCellDragListener;", "getCellDragListener", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$OnCellDragListener;", "setCellDragListener", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$OnCellDragListener;)V", "Landroid/graphics/drawable/Drawable;", "guideLineDrawable", "Landroid/graphics/drawable/Drawable;", "getGuideLineDrawable", "()Landroid/graphics/drawable/Drawable;", "setGuideLineDrawable", "(Landroid/graphics/drawable/Drawable;)V", "guideLineTint", "Ljava/lang/Integer;", "getGuideLineTint", "()Ljava/lang/Integer;", "setGuideLineTint", "(Ljava/lang/Integer;)V", "minSingleCellWidth", "I", "getMinSingleCellWidth", "()I", "setMinSingleCellWidth", "(I)V", "innerPadding", "getInnerPadding", "setInnerPadding", "Companion", "Adapter", "Cell", "CellSize", "DragState", "GuideLineInfo", "LayoutManager", "LayoutParams", "OnCellDragListener", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class AutoTemplateLayout extends ConstraintLayout {
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b!\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u000F\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tH&\u00A2\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u0011\u001A\u00020\u00102\u0006\u0010\r\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000EH&\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001D\u0010\u0015\u001A\u00020\u00102\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u000E0\u0013H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001A\u00020\u00102\u0006\u0010\u0006\u001A\u00020\u0005H\u0017\u00A2\u0006\u0004\b\u0019\u0010\bJ\u000F\u0010\u001A\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u001C\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001E\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001E\u0010\u001DJ\u0015\u0010\u001F\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u001F\u0010\u001DJ\u0015\u0010 \u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b \u0010\u001DJ\u001D\u0010\"\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020\u000E\u00A2\u0006\u0004\b\"\u0010#J\u001D\u0010$\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020\u000E\u00A2\u0006\u0004\b$\u0010#J\u001D\u0010%\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020\u000E\u00A2\u0006\u0004\b%\u0010#J\r\u0010&\u001A\u00020\u0010\u00A2\u0006\u0004\b&\u0010\u0018J\u001F\u0010)\u001A\u00020\u00102\u0006\u0010\'\u001A\u00020\u000E2\u0006\u0010(\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b)\u0010#J\u0013\u0010*\u001A\u00020\u000E*\u00028\u0000H$\u00A2\u0006\u0004\b*\u0010+J\u0013\u0010,\u001A\u00020\u000E*\u00028\u0000H$\u00A2\u0006\u0004\b,\u0010+R\"\u0010\u0006\u001A\u00020\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0006\u0010-\u001A\u0004\b.\u0010/\"\u0004\b0\u0010\bR\u001A\u00103\u001A\b\u0012\u0004\u0012\u00028\u00000\u00138&X\u00A6\u0004\u00A2\u0006\u0006\u001A\u0004\b1\u00102\u00A8\u00064"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;", "T", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "VH", "", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "layout", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "holder", "", "position", "Lkotlin/L;", "onBindViewHolder", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;I)V", "", "template", "onTemplateChanged", "(Ljava/util/List;)V", "onChildrenSizesChanged", "()V", "onAttachedToLayout", "createViewHolder", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "notifyItemInserted", "(I)V", "notifyItemRemoved", "notifyItemChanged", "notifyItemChangedWithSameSize", "count", "notifyItemRangeInserted", "(II)V", "notifyItemRangeRemoved", "notifyItemRangeChanged", "notifyDataSetChanged", "fromIndex", "toIndex", "onMoveCell", "getWidth", "(Ljava/lang/Object;)I", "getHeight", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "getLayout", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "setLayout", "getItems", "()Ljava/util/List;", "items", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Adapter {
        private AutoTemplateLayout layout;

        public Adapter(AutoTemplateLayout autoTemplateLayout0) {
            A.checkNotNullParameter(autoTemplateLayout0, "layout");
            super();
            this.layout = autoTemplateLayout0;
        }

        public final Cell createViewHolder() {
            Cell autoTemplateLayout$Cell0 = this.onCreateViewHolder(this.layout);
            if(this.layout.isDragAndDropEnabled()) {
                this.layout.layoutManager.enableDragAndDropForChild(autoTemplateLayout$Cell0.getView(), true);
            }
            return autoTemplateLayout$Cell0;
        }

        public abstract int getHeight(Object arg1);

        public abstract List getItems();

        public final AutoTemplateLayout getLayout() {
            return this.layout;
        }

        public abstract int getWidth(Object arg1);

        public final void notifyDataSetChanged() {
            LayoutManager autoTemplateLayout$LayoutManager0 = this.layout.layoutManager;
            Iterable iterable0 = this.getItems();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new CellSize(this.getWidth(object0), this.getHeight(object0)));
            }
            autoTemplateLayout$LayoutManager0.initAllCells(s0.toMutableList(arrayList0));
        }

        public final void notifyItemChanged(int v) {
            this.layout.layoutManager.updateCellAt(v, new CellSize(this.getWidth(this.getItems().get(v)), this.getHeight(this.getItems().get(v))));
        }

        public final void notifyItemChangedWithSameSize(int v) {
            this.layout.layoutManager.updateCellWithSameSizeAt(v);
        }

        public final void notifyItemInserted(int v) {
            this.layout.layoutManager.addCellAt(v, new CellSize(this.getWidth(this.getItems().get(v)), this.getHeight(this.getItems().get(v))));
        }

        public final void notifyItemRangeChanged(int v, int v1) {
            LayoutManager autoTemplateLayout$LayoutManager0 = this.layout.layoutManager;
            Iterable iterable0 = this.getItems().subList(v, v + v1);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new CellSize(this.getWidth(object0), this.getHeight(object0)));
            }
            autoTemplateLayout$LayoutManager0.updateCellsAt(v, v1, arrayList0);
        }

        public final void notifyItemRangeInserted(int v, int v1) {
            LayoutManager autoTemplateLayout$LayoutManager0 = this.layout.layoutManager;
            Iterable iterable0 = this.getItems().subList(v, v1 + v);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new CellSize(this.getWidth(object0), this.getHeight(object0)));
            }
            autoTemplateLayout$LayoutManager0.addCellsAt(v, arrayList0);
        }

        public final void notifyItemRangeRemoved(int v, int v1) {
            this.layout.layoutManager.removeCellsAt(v, v1);
        }

        public final void notifyItemRemoved(int v) {
            this.layout.layoutManager.removeCellAt(v);
        }

        public void onAttachedToLayout(AutoTemplateLayout autoTemplateLayout0) {
            A.checkNotNullParameter(autoTemplateLayout0, "layout");
            this.layout = autoTemplateLayout0;
            LayoutManager autoTemplateLayout$LayoutManager0 = autoTemplateLayout0.layoutManager;
            Iterable iterable0 = this.getItems();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new CellSize(this.getWidth(object0), this.getHeight(object0)));
            }
            autoTemplateLayout$LayoutManager0.initAllCells(s0.toMutableList(arrayList0));
        }

        public abstract void onBindViewHolder(Cell arg1, int arg2);

        public void onChildrenSizesChanged() {
        }

        public abstract Cell onCreateViewHolder(ViewGroup arg1);

        public void onMoveCell(int v, int v1) {
        }

        public void onTemplateChanged(List list0) {
            A.checkNotNullParameter(list0, "template");
        }

        public final void setLayout(AutoTemplateLayout autoTemplateLayout0) {
            A.checkNotNullParameter(autoTemplateLayout0, "<set-?>");
            this.layout = autoTemplateLayout0;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "getView", "()Landroid/view/View;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static class Cell {
        private final View view;

        public Cell(View view0) {
            A.checkNotNullParameter(view0, "view");
            super();
            this.view = view0;
            if(view0.getId() == -1) {
                view0.setId(View.generateViewId());
            }
            LayoutParams autoTemplateLayout$LayoutParams0 = new LayoutParams(0, 0);
            autoTemplateLayout$LayoutParams0.setCell(this);
            view0.setLayoutParams(autoTemplateLayout$LayoutParams0);
        }

        public final View getView() {
            return this.view;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0007\"\u0004\b\u000B\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$CellSize;", "", "cellWidth", "", "cellHeight", "(II)V", "getCellHeight", "()I", "setCellHeight", "(I)V", "getCellWidth", "setCellWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class CellSize {
        private int cellHeight;
        private int cellWidth;

        public CellSize(int v, int v1) {
            super();
            this.cellWidth = v;
            this.cellHeight = v1;
        }

        public final int component1() {
            return this.cellWidth;
        }

        public final int component2() {
            return this.cellHeight;
        }

        public final CellSize copy(int v, int v1) {
            return new CellSize(v, v1);
        }

        public static CellSize copy$default(CellSize autoTemplateLayout$CellSize0, int v, int v1, int v2, Object object0) {
            if((v2 & 1) != 0) {
                v = autoTemplateLayout$CellSize0.cellWidth;
            }
            if((v2 & 2) != 0) {
                v1 = autoTemplateLayout$CellSize0.cellHeight;
            }
            return autoTemplateLayout$CellSize0.copy(v, v1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CellSize)) {
                return false;
            }
            return this.cellWidth == ((CellSize)object0).cellWidth ? this.cellHeight == ((CellSize)object0).cellHeight : false;
        }

        public final int getCellHeight() {
            return this.cellHeight;
        }

        public final int getCellWidth() {
            return this.cellWidth;
        }

        @Override
        public int hashCode() {
            return this.cellHeight + this.cellWidth * 0x1F;
        }

        public final void setCellHeight(int v) {
            this.cellHeight = v;
        }

        public final void setCellWidth(int v) {
            this.cellWidth = v;
        }

        @Override
        public String toString() {
            return "CellSize(cellWidth=" + this.cellWidth + ", cellHeight=" + this.cellHeight + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\t\u001A\u00020\u0006*\u00020\u0006H\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Companion;", "", "()V", "AUTO_SCROLL_DELAY", "", "CELL_HOTSPOT_WIDTH_DP", "", "DEFAULT_GUIDELINE_WIDTH", "SCROLL_HOTSPOT_HEIGHT_DP", "dp2px", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final float dp2px(float f) {
            return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$DragState;", "", "(Ljava/lang/String;I)V", "IDLE", "START_DRAG", "ON_DRAG", "DROP_ON_LAYOUT", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class DragState extends Enum {
        private static final a $ENTRIES;
        private static final DragState[] $VALUES;
        public static final enum DragState DROP_ON_LAYOUT;
        public static final enum DragState IDLE;
        public static final enum DragState ON_DRAG;
        public static final enum DragState START_DRAG;

        private static final DragState[] $values() [...] // Inlined contents

        static {
            DragState.IDLE = new DragState("IDLE", 0);
            DragState.START_DRAG = new DragState("START_DRAG", 1);
            DragState.ON_DRAG = new DragState("ON_DRAG", 2);
            DragState.DROP_ON_LAYOUT = new DragState("DROP_ON_LAYOUT", 3);
            DragState[] arr_autoTemplateLayout$DragState = {DragState.IDLE, DragState.START_DRAG, DragState.ON_DRAG, DragState.DROP_ON_LAYOUT};
            DragState.$VALUES = arr_autoTemplateLayout$DragState;
            A.checkNotNullParameter(arr_autoTemplateLayout$DragState, "entries");
            DragState.$ENTRIES = new EnumEntriesList(arr_autoTemplateLayout$DragState);
        }

        private DragState(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return DragState.$ENTRIES;
        }

        public static DragState valueOf(String s) {
            return (DragState)Enum.valueOf(DragState.class, s);
        }

        public static DragState[] values() {
            return (DragState[])DragState.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000E¨\u0006\u0019"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;", "", "hoverIndex", "", "orientation", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo$Orientation;", "(ILcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo$Orientation;)V", "getHoverIndex", "()I", "setHoverIndex", "(I)V", "getOrientation", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo$Orientation;", "setOrientation", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo$Orientation;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Orientation", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class GuideLineInfo {
        // 部分失败：枚举糖化
        // 枚举按原样呈现，而不是糖化为Java 5枚举。
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo$Orientation;", "", "(Ljava/lang/String;I)V", "TO_LEFT", "TO_RIGHT", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Orientation extends Enum {
            private static final a $ENTRIES;
            private static final Orientation[] $VALUES;
            public static final enum Orientation TO_LEFT;
            public static final enum Orientation TO_RIGHT;

            private static final Orientation[] $values() [...] // Inlined contents

            static {
                Orientation.TO_LEFT = new Orientation("TO_LEFT", 0);
                Orientation.TO_RIGHT = new Orientation("TO_RIGHT", 1);
                Orientation[] arr_autoTemplateLayout$GuideLineInfo$Orientation = {Orientation.TO_LEFT, Orientation.TO_RIGHT};
                Orientation.$VALUES = arr_autoTemplateLayout$GuideLineInfo$Orientation;
                A.checkNotNullParameter(arr_autoTemplateLayout$GuideLineInfo$Orientation, "entries");
                Orientation.$ENTRIES = new EnumEntriesList(arr_autoTemplateLayout$GuideLineInfo$Orientation);
            }

            private Orientation(String s, int v) {
                super(s, v);
            }

            public static a getEntries() {
                return Orientation.$ENTRIES;
            }

            public static Orientation valueOf(String s) {
                return (Orientation)Enum.valueOf(Orientation.class, s);
            }

            public static Orientation[] values() {
                return (Orientation[])Orientation.$VALUES.clone();
            }
        }

        private int hoverIndex;
        private Orientation orientation;

        public GuideLineInfo(int v, Orientation autoTemplateLayout$GuideLineInfo$Orientation0) {
            A.checkNotNullParameter(autoTemplateLayout$GuideLineInfo$Orientation0, "orientation");
            super();
            this.hoverIndex = v;
            this.orientation = autoTemplateLayout$GuideLineInfo$Orientation0;
        }

        public final int component1() {
            return this.hoverIndex;
        }

        public final Orientation component2() {
            return this.orientation;
        }

        public final GuideLineInfo copy(int v, Orientation autoTemplateLayout$GuideLineInfo$Orientation0) {
            A.checkNotNullParameter(autoTemplateLayout$GuideLineInfo$Orientation0, "orientation");
            return new GuideLineInfo(v, autoTemplateLayout$GuideLineInfo$Orientation0);
        }

        public static GuideLineInfo copy$default(GuideLineInfo autoTemplateLayout$GuideLineInfo0, int v, Orientation autoTemplateLayout$GuideLineInfo$Orientation0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = autoTemplateLayout$GuideLineInfo0.hoverIndex;
            }
            if((v1 & 2) != 0) {
                autoTemplateLayout$GuideLineInfo$Orientation0 = autoTemplateLayout$GuideLineInfo0.orientation;
            }
            return autoTemplateLayout$GuideLineInfo0.copy(v, autoTemplateLayout$GuideLineInfo$Orientation0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof GuideLineInfo)) {
                return false;
            }
            return this.hoverIndex == ((GuideLineInfo)object0).hoverIndex ? this.orientation == ((GuideLineInfo)object0).orientation : false;
        }

        public final int getHoverIndex() {
            return this.hoverIndex;
        }

        public final Orientation getOrientation() {
            return this.orientation;
        }

        @Override
        public int hashCode() {
            return this.orientation.hashCode() + this.hoverIndex * 0x1F;
        }

        public final void setHoverIndex(int v) {
            this.hoverIndex = v;
        }

        public final void setOrientation(Orientation autoTemplateLayout$GuideLineInfo$Orientation0) {
            A.checkNotNullParameter(autoTemplateLayout$GuideLineInfo$Orientation0, "<set-?>");
            this.orientation = autoTemplateLayout$GuideLineInfo$Orientation0;
        }

        @Override
        public String toString() {
            return "GuideLineInfo(hoverIndex=" + this.hoverIndex + ", orientation=" + this.orientation + ")";
        }
    }

    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0002^_B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u001B\u0010\b\u001A\u00020\u00072\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u00A2\u0006\u0004\b\b\u0010\tJ\u001D\u0010\r\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\u0005\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0015\u0010\u000F\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u001D\u0010\u0011\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0011\u0010\u000EJ\u0015\u0010\u0012\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0015\u001A\u00020\u00072\u0006\u0010\u0013\u001A\u00020\n2\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u001D\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0017\u001A\u00020\n\u00A2\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001A\u001A\u00020\u00072\u0006\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0017\u001A\u00020\n2\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001D\u0010\u001E\u001A\u00020\u00072\u0006\u0010\u001C\u001A\u00020\n2\u0006\u0010\u001D\u001A\u00020\n\u00A2\u0006\u0004\b\u001E\u0010\u0019J\u001D\u0010 \u001A\u00020\u00072\u0006\u0010\u0013\u001A\u00020\n2\u0006\u0010\u001F\u001A\u00020\n\u00A2\u0006\u0004\b \u0010\u0019J\u0015\u0010!\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b!\u0010\u0010J\u0015\u0010$\u001A\u00020\u00072\u0006\u0010#\u001A\u00020\"\u00A2\u0006\u0004\b$\u0010%J\u001D\u0010(\u001A\u00020\u00072\u0006\u0010\'\u001A\u00020&2\u0006\u0010#\u001A\u00020\"\u00A2\u0006\u0004\b(\u0010)J\u0017\u0010,\u001A\u00020\u00072\b\u0010+\u001A\u0004\u0018\u00010*\u00A2\u0006\u0004\b,\u0010-J\u001D\u00101\u001A\u00020\u00072\u0006\u0010/\u001A\u00020.2\u0006\u00100\u001A\u00020.\u00A2\u0006\u0004\b1\u00102J\u001D\u00103\u001A\u00020\u00072\u0006\u0010/\u001A\u00020.2\u0006\u00100\u001A\u00020.\u00A2\u0006\u0004\b3\u00102J\r\u00104\u001A\u00020\u0007\u00A2\u0006\u0004\b4\u0010\u0003J\u0015\u00105\u001A\u00020\u00072\u0006\u0010#\u001A\u00020\"\u00A2\u0006\u0004\b5\u0010%J\u0015\u00106\u001A\u00020\"2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b6\u00107J\u0015\u00108\u001A\u00020\"2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b8\u00107J\u0015\u00109\u001A\u00020\"2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b9\u00107J\u0015\u0010:\u001A\u00020\"2\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b:\u00107J\u000F\u0010;\u001A\u00020\u0007H\u0002\u00A2\u0006\u0004\b;\u0010\u0003J\u001F\u0010>\u001A\u00020\u00072\u0006\u0010<\u001A\u00020\n2\u0006\u0010=\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b>\u0010\u0019J\u0017\u0010?\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b?\u0010@J\u001B\u0010C\u001A\u00020\"*\u00020A2\u0006\u0010B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bC\u0010DJ\u001B\u0010E\u001A\u00020\"*\u00020A2\u0006\u0010B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bE\u0010DJ-\u0010H\u001A\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010F*\b\u0012\u0004\u0012\u00028\u00000G2\u0006\u0010\u0017\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bH\u0010IR.\u0010L\u001A\u0004\u0018\u00010J2\b\u0010K\u001A\u0004\u0018\u00010J8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\bL\u0010M\u001A\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001C\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050G8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0006\u0010RR0\u0010S\u001A\b\u0012\u0004\u0012\u00020\n0\u00042\f\u0010K\u001A\b\u0012\u0004\u0012\u00020\n0\u00048\u0002@BX\u0082\u000E\u00A2\u0006\f\n\u0004\bS\u0010R\"\u0004\bT\u0010\tR\u0014\u0010V\u001A\u00020U8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001A\u00020X8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001A\u00020[8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\\\u0010]\u00A8\u0006`"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "", "<init>", "()V", "", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$CellSize;", "sizes", "Lkotlin/L;", "initAllCells", "(Ljava/util/List;)V", "", "index", "size", "addCellAt", "(ILcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$CellSize;)V", "removeCellAt", "(I)V", "updateCellAt", "updateCellWithSameSizeAt", "startIndex", "items", "addCellsAt", "(ILjava/util/List;)V", "count", "removeCellsAt", "(II)V", "updateCellsAt", "(IILjava/util/List;)V", "fromIndex", "toIndex", "moveCellTo", "endIndex", "updateChildCellsInRange", "updateCellPaddingAndMargins", "", "enable", "enableDragAndDrop", "(Z)V", "Landroid/view/View;", "view", "enableDragAndDropForChild", "(Landroid/view/View;Z)V", "Landroid/graphics/Canvas;", "canvas", "drawGuideLine", "(Landroid/graphics/Canvas;)V", "", "y", "threshold", "tryScrollUp", "(FF)V", "tryScrollDown", "stopScroll", "enableAnimation", "isAtStart", "(I)Z", "isAtEnd", "isAtTop", "isAtBottom", "createEmptyChildren", "startLine", "endLine", "updateLinesIn", "findLineWith", "(I)I", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;", "cellIndex", "isLeftTo", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;I)Z", "isRightTo", "T", "", "popAsList", "(Ljava/util/List;I)Ljava/util/List;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "value", "autoTemplateLayout", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "getAutoTemplateLayout", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "setAutoTemplateLayout", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;)V", "Ljava/util/List;", "template", "setTemplate", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$DragAndDropManager;", "dragAndDropManager", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$DragAndDropManager;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$Scroller;", "scroller", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$Scroller;", "Landroid/animation/LayoutTransition;", "animation", "Landroid/animation/LayoutTransition;", "DragAndDropManager", "Scroller", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class LayoutManager {
        @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000B\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\r\u001A\u0004\u0018\u00010\u00062\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\r\u0010\u000EJ\u001D\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0016\u001A\u00020\u00062\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001A\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\u0017\u0010 \u001A\u00020\u001F8\u0006¢\u0006\f\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#R\u0017\u0010$\u001A\u00020\u001F8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001A\u0004\b%\u0010#R.\u0010\'\u001A\u0004\u0018\u00010\u00042\b\u0010&\u001A\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000E¢\u0006\u0012\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010\bR\u0014\u0010-\u001A\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001A\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0013\u00105\u001A\u0004\u0018\u0001028F¢\u0006\u0006\u001A\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$DragAndDropManager;", "", "<init>", "()V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;", "previous", "Lkotlin/L;", "updateLayoutWithGuideLine", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;)V", "", "enable", "enableDragAndDrop", "(Z)V", "enableDragAndDropForChildren", "(Z)Lkotlin/L;", "Landroid/view/View;", "cell", "enableDragAndDropForChild", "(Landroid/view/View;Z)V", "enableDragAndDropForLayout", "Landroid/graphics/Canvas;", "canvas", "drawGuideLine", "(Landroid/graphics/Canvas;)V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "layoutManager", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "getLayoutManager", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;", "setLayoutManager", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager;)V", "", "scrollHotSpotHeight", "F", "getScrollHotSpotHeight", "()F", "cellHotSpotWidth", "getCellHotSpotWidth", "value", "guideLineInfo", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;", "getGuideLineInfo", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$GuideLineInfo;", "setGuideLineInfo", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "Landroid/graphics/Rect;", "guideLineArea", "Landroid/graphics/Rect;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "getAutoTemplateLayout", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "autoTemplateLayout", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        static final class DragAndDropManager {
            private final float cellHotSpotWidth;
            private final Rect guideLineArea;
            private GuideLineInfo guideLineInfo;
            private LayoutManager layoutManager;
            private final Paint paint;
            private final float scrollHotSpotHeight;

            public DragAndDropManager() {
                super();
                this.scrollHotSpotHeight = AutoTemplateLayout.Companion.dp2px(50.0f);
                this.cellHotSpotWidth = AutoTemplateLayout.Companion.dp2px(30.0f);
                this.paint = new Paint();
                this.guideLineArea = new Rect();
            }

            public final void drawGuideLine(Canvas canvas0) {
                int v3;
                View view0;
                AutoTemplateLayout autoTemplateLayout0 = this.getAutoTemplateLayout();
                if(autoTemplateLayout0 == null) {
                    return;
                }
                GuideLineInfo autoTemplateLayout$GuideLineInfo0 = this.guideLineInfo;
                if(autoTemplateLayout$GuideLineInfo0 != null) {
                    A.checkNotNull(autoTemplateLayout$GuideLineInfo0);
                    if(autoTemplateLayout$GuideLineInfo0.getHoverIndex() >= 0) {
                        AutoTemplateLayout autoTemplateLayout1 = this.getAutoTemplateLayout();
                        if(autoTemplateLayout1 == null) {
                            view0 = null;
                        }
                        else {
                            GuideLineInfo autoTemplateLayout$GuideLineInfo1 = this.guideLineInfo;
                            A.checkNotNull(autoTemplateLayout$GuideLineInfo1);
                            view0 = autoTemplateLayout1.getChildAt(autoTemplateLayout$GuideLineInfo1.getHoverIndex());
                        }
                        if(view0 == null) {
                            return;
                        }
                        GuideLineInfo autoTemplateLayout$GuideLineInfo2 = this.guideLineInfo;
                        A.checkNotNull(autoTemplateLayout$GuideLineInfo2);
                        int v = 0;
                        int v1 = autoTemplateLayout0.layoutManager.isAtBottom(autoTemplateLayout$GuideLineInfo2.getHoverIndex()) ? 0 : autoTemplateLayout0.getInnerPadding() / 2;
                        GuideLineInfo autoTemplateLayout$GuideLineInfo3 = this.guideLineInfo;
                        A.checkNotNull(autoTemplateLayout$GuideLineInfo3);
                        if(!autoTemplateLayout0.layoutManager.isAtTop(autoTemplateLayout$GuideLineInfo3.getHoverIndex())) {
                            v = autoTemplateLayout0.getInnerPadding() / 2;
                        }
                        int v2 = view0.getMeasuredHeight() - v - v1;
                        if(autoTemplateLayout0.getGuideLineDrawable() == null) {
                            v3 = 10;
                        }
                        else {
                            Drawable drawable0 = autoTemplateLayout0.getGuideLineDrawable();
                            A.checkNotNull(drawable0);
                            if(drawable0.getIntrinsicWidth() > 0) {
                                Drawable drawable1 = autoTemplateLayout0.getGuideLineDrawable();
                                A.checkNotNull(drawable1);
                                v3 = drawable1.getIntrinsicWidth();
                            }
                            else {
                                v3 = 10;
                            }
                        }
                        if((this.guideLineInfo == null ? null : this.guideLineInfo.getOrientation()) == Orientation.TO_LEFT) {
                            int v4 = ((int)view0.getX()) - v3;
                            int v5 = ((int)view0.getY()) + v;
                            int v6 = (int)view0.getX();
                            int v7 = ((int)view0.getY()) + v2 + v;
                            this.guideLineArea.set(v4, v5, v6, v7);
                        }
                        else {
                            int v8 = (int)view0.getX();
                            int v9 = view0.getMeasuredWidth();
                            int v10 = ((int)view0.getY()) + v;
                            int v11 = (int)view0.getX();
                            int v12 = view0.getMeasuredWidth();
                            int v13 = ((int)view0.getY()) + v2 + v;
                            this.guideLineArea.set(v9 + v8, v10, v12 + v11 + v3, v13);
                        }
                        if(autoTemplateLayout0.getGuideLineDrawable() == null) {
                            Integer integer1 = autoTemplateLayout0.getGuideLineTint();
                            this.paint.setColor((integer1 == null ? 0xFF000000 : ((int)integer1)));
                            if(canvas0 != null) {
                                canvas0.drawRect(this.guideLineArea, this.paint);
                            }
                        }
                        else {
                            Drawable drawable2 = autoTemplateLayout0.getGuideLineDrawable();
                            A.checkNotNull(drawable2);
                            Bitmap bitmap0 = d.toBitmap$default(drawable2, v3, v2, null, 4, null);
                            Integer integer0 = autoTemplateLayout0.getGuideLineTint();
                            if(integer0 != null) {
                                PorterDuffColorFilter porterDuffColorFilter0 = new PorterDuffColorFilter(integer0.intValue(), PorterDuff.Mode.SRC_IN);
                                this.paint.setColorFilter(porterDuffColorFilter0);
                            }
                            if(canvas0 != null) {
                                canvas0.drawBitmap(bitmap0, null, this.guideLineArea, this.paint);
                            }
                        }
                    }
                }
            }

            public final void enableDragAndDrop(boolean z) {
                this.enableDragAndDropForChildren(z);
                this.enableDragAndDropForLayout(z);
            }

            public final void enableDragAndDropForChild(View view0, boolean z) {
                A.checkNotNullParameter(view0, "cell");
                if(!z) {
                    view0.setOnLongClickListener(null);
                    return;
                }
                view0.setOnLongClickListener(new c(this, view0));
            }

            private static final boolean enableDragAndDropForChild$lambda$2(DragAndDropManager autoTemplateLayout$LayoutManager$DragAndDropManager0, View view0, View view1) {
                A.checkNotNullParameter(autoTemplateLayout$LayoutManager$DragAndDropManager0, "this$0");
                A.checkNotNullParameter(view0, "$cell");
                AutoTemplateLayout autoTemplateLayout0 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                if(autoTemplateLayout0 != null) {
                    View.DragShadowBuilder view$DragShadowBuilder0 = new View.DragShadowBuilder(view1);
                    OnCellDragListener autoTemplateLayout$OnCellDragListener0 = autoTemplateLayout0.getCellDragListener();
                    if(autoTemplateLayout$OnCellDragListener0 != null) {
                        autoTemplateLayout$OnCellDragListener0.onDragStateChanged(DragState.START_DRAG);
                    }
                    return autoTemplateLayout0.startDragAndDrop(null, view$DragShadowBuilder0, view0, 0);
                }
                return false;
            }

            public final L enableDragAndDropForChildren(boolean z) {
                AutoTemplateLayout autoTemplateLayout0 = this.getAutoTemplateLayout();
                if(autoTemplateLayout0 != null) {
                    t t0 = ViewGroupKt.getChildren(autoTemplateLayout0);
                    if(t0 != null) {
                        for(Object object0: t0) {
                            this.enableDragAndDropForChild(((View)object0), z);
                        }
                        return L.INSTANCE;
                    }
                }
                return null;
            }

            public final void enableDragAndDropForLayout(boolean z) {
                if(!z) {
                    AutoTemplateLayout autoTemplateLayout0 = this.getAutoTemplateLayout();
                    if(autoTemplateLayout0 != null) {
                        autoTemplateLayout0.setOnDragListener(null);
                    }
                    return;
                }
                AutoTemplateLayout autoTemplateLayout1 = this.getAutoTemplateLayout();
                if(autoTemplateLayout1 != null) {
                    autoTemplateLayout1.setOnDragListener(new b(this));
                }
            }

            private static final boolean enableDragAndDropForLayout$lambda$5(DragAndDropManager autoTemplateLayout$LayoutManager$DragAndDropManager0, View view0, DragEvent dragEvent0) {
                int v3;
                GuideLineInfo autoTemplateLayout$GuideLineInfo0 = null;
                A.checkNotNullParameter(autoTemplateLayout$LayoutManager$DragAndDropManager0, "this$0");
                int v = dragEvent0.getAction();
                if(v == 1) {
                    Object object2 = dragEvent0.getLocalState();
                    A.checkNotNull(object2, "null cannot be cast to non-null type android.view.View");
                    ((View)object2).setAlpha(0.5f);
                    AutoTemplateLayout autoTemplateLayout6 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                    if(autoTemplateLayout6 != null) {
                        OnCellDragListener autoTemplateLayout$OnCellDragListener2 = autoTemplateLayout6.getCellDragListener();
                        if(autoTemplateLayout$OnCellDragListener2 != null) {
                            autoTemplateLayout$OnCellDragListener2.onDragStateChanged(DragState.ON_DRAG);
                        }
                    }
                }
                else {
                    switch(v) {
                        case 2: {
                            Rect rect0 = new Rect();
                            AutoTemplateLayout autoTemplateLayout0 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            if(autoTemplateLayout0 != null) {
                                autoTemplateLayout0.getLocalVisibleRect(rect0);
                            }
                            LayoutManager autoTemplateLayout$LayoutManager0 = autoTemplateLayout$LayoutManager$DragAndDropManager0.layoutManager;
                            if(autoTemplateLayout$LayoutManager0 != null) {
                                if(dragEvent0.getY() > ((float)rect0.top) && dragEvent0.getY() < ((float)rect0.top) + autoTemplateLayout$LayoutManager$DragAndDropManager0.scrollHotSpotHeight) {
                                    autoTemplateLayout$LayoutManager0.tryScrollUp(dragEvent0.getY(), ((float)rect0.top) + autoTemplateLayout$LayoutManager$DragAndDropManager0.scrollHotSpotHeight);
                                }
                                else if(dragEvent0.getY() >= ((float)rect0.bottom) || dragEvent0.getY() <= ((float)rect0.bottom) - autoTemplateLayout$LayoutManager$DragAndDropManager0.scrollHotSpotHeight) {
                                    autoTemplateLayout$LayoutManager0.stopScroll();
                                }
                                else {
                                    autoTemplateLayout$LayoutManager0.tryScrollDown(dragEvent0.getY(), ((float)rect0.bottom) - autoTemplateLayout$LayoutManager$DragAndDropManager0.scrollHotSpotHeight);
                                }
                            }
                            AutoTemplateLayout autoTemplateLayout1 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            View view1 = autoTemplateLayout1 == null ? null : autoTemplateLayout1.findCellAtPosition(dragEvent0.getX(), dragEvent0.getY());
                            AutoTemplateLayout autoTemplateLayout2 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            int v1 = autoTemplateLayout2 == null ? -1 : autoTemplateLayout2.indexOfChild(view1);
                            boolean z = false;
                            if(view1 != null && v1 != -1) {
                                boolean z1 = Float.compare(dragEvent0.getX(), view1.getX()) > 0 && dragEvent0.getX() < view1.getX() + autoTemplateLayout$LayoutManager$DragAndDropManager0.cellHotSpotWidth && dragEvent0.getY() > view1.getY() && dragEvent0.getY() < view1.getY() + ((float)view1.getMeasuredHeight());
                                if(dragEvent0.getX() < view1.getX() + ((float)view1.getMeasuredWidth()) && dragEvent0.getX() > view1.getX() + ((float)view1.getMeasuredWidth()) - autoTemplateLayout$LayoutManager$DragAndDropManager0.cellHotSpotWidth && dragEvent0.getY() > view1.getY() && dragEvent0.getY() < view1.getY() + ((float)view1.getMeasuredHeight())) {
                                    z = true;
                                }
                                if(z1) {
                                    autoTemplateLayout$GuideLineInfo0 = new GuideLineInfo(v1, Orientation.TO_LEFT);
                                }
                                else if(z) {
                                    autoTemplateLayout$GuideLineInfo0 = new GuideLineInfo(v1, Orientation.TO_RIGHT);
                                }
                                autoTemplateLayout$LayoutManager$DragAndDropManager0.setGuideLineInfo(autoTemplateLayout$GuideLineInfo0);
                                return true;
                            }
                            return true;
                        }
                        case 3: {
                            LayoutManager autoTemplateLayout$LayoutManager2 = autoTemplateLayout$LayoutManager$DragAndDropManager0.layoutManager;
                            if(autoTemplateLayout$LayoutManager2 != null) {
                                autoTemplateLayout$LayoutManager2.stopScroll();
                            }
                            if(autoTemplateLayout$LayoutManager$DragAndDropManager0.guideLineInfo == null) {
                                return true;
                            }
                            Object object0 = dragEvent0.getLocalState();
                            A.checkNotNull(object0, "null cannot be cast to non-null type android.view.View");
                            AutoTemplateLayout autoTemplateLayout3 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            if(autoTemplateLayout3 == null) {
                                return true;
                            }
                            int v2 = autoTemplateLayout3.indexOfChild(((View)object0));
                            ((View)object0).setAlpha(1.0f);
                            GuideLineInfo autoTemplateLayout$GuideLineInfo1 = autoTemplateLayout$LayoutManager$DragAndDropManager0.guideLineInfo;
                            A.checkNotNull(autoTemplateLayout$GuideLineInfo1);
                            if(autoTemplateLayout$GuideLineInfo1.getHoverIndex() >= 0) {
                                GuideLineInfo autoTemplateLayout$GuideLineInfo2 = autoTemplateLayout$LayoutManager$DragAndDropManager0.guideLineInfo;
                                A.checkNotNull(autoTemplateLayout$GuideLineInfo2);
                                if(autoTemplateLayout$GuideLineInfo2.getOrientation() == Orientation.TO_RIGHT) {
                                    GuideLineInfo autoTemplateLayout$GuideLineInfo3 = autoTemplateLayout$LayoutManager$DragAndDropManager0.guideLineInfo;
                                    A.checkNotNull(autoTemplateLayout$GuideLineInfo3);
                                    v3 = autoTemplateLayout$GuideLineInfo3.getHoverIndex() + 1;
                                }
                                else {
                                    GuideLineInfo autoTemplateLayout$GuideLineInfo4 = autoTemplateLayout$LayoutManager$DragAndDropManager0.guideLineInfo;
                                    A.checkNotNull(autoTemplateLayout$GuideLineInfo4);
                                    v3 = autoTemplateLayout$GuideLineInfo4.getHoverIndex();
                                }
                                LayoutManager autoTemplateLayout$LayoutManager3 = autoTemplateLayout$LayoutManager$DragAndDropManager0.layoutManager;
                                if(autoTemplateLayout$LayoutManager3 != null) {
                                    autoTemplateLayout$LayoutManager3.moveCellTo(v2, v3);
                                }
                            }
                            autoTemplateLayout$LayoutManager$DragAndDropManager0.setGuideLineInfo(null);
                            AutoTemplateLayout autoTemplateLayout4 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            if(autoTemplateLayout4 != null) {
                                OnCellDragListener autoTemplateLayout$OnCellDragListener0 = autoTemplateLayout4.getCellDragListener();
                                if(autoTemplateLayout$OnCellDragListener0 != null) {
                                    autoTemplateLayout$OnCellDragListener0.onDragStateChanged(DragState.DROP_ON_LAYOUT);
                                    return true;
                                }
                            }
                            break;
                        }
                        case 4: {
                            Object object1 = dragEvent0.getLocalState();
                            A.checkNotNull(object1, "null cannot be cast to non-null type android.view.View");
                            ((View)object1).setAlpha(1.0f);
                            autoTemplateLayout$LayoutManager$DragAndDropManager0.setGuideLineInfo(null);
                            AutoTemplateLayout autoTemplateLayout5 = autoTemplateLayout$LayoutManager$DragAndDropManager0.getAutoTemplateLayout();
                            if(autoTemplateLayout5 != null) {
                                OnCellDragListener autoTemplateLayout$OnCellDragListener1 = autoTemplateLayout5.getCellDragListener();
                                if(autoTemplateLayout$OnCellDragListener1 != null) {
                                    autoTemplateLayout$OnCellDragListener1.onDragStateChanged(DragState.IDLE);
                                    return true;
                                }
                            }
                            break;
                        }
                        case 6: {
                            LayoutManager autoTemplateLayout$LayoutManager1 = autoTemplateLayout$LayoutManager$DragAndDropManager0.layoutManager;
                            if(autoTemplateLayout$LayoutManager1 != null) {
                                autoTemplateLayout$LayoutManager1.stopScroll();
                            }
                            autoTemplateLayout$LayoutManager$DragAndDropManager0.setGuideLineInfo(null);
                            return true;
                        }
                        default: {
                            return true;
                        }
                    }
                }
                return true;
            }

            public final AutoTemplateLayout getAutoTemplateLayout() {
                return this.layoutManager == null ? null : this.layoutManager.getAutoTemplateLayout();
            }

            public final float getCellHotSpotWidth() {
                return this.cellHotSpotWidth;
            }

            public final GuideLineInfo getGuideLineInfo() {
                return this.guideLineInfo;
            }

            public final LayoutManager getLayoutManager() {
                return this.layoutManager;
            }

            public final float getScrollHotSpotHeight() {
                return this.scrollHotSpotHeight;
            }

            public final void setGuideLineInfo(GuideLineInfo autoTemplateLayout$GuideLineInfo0) {
                GuideLineInfo autoTemplateLayout$GuideLineInfo1 = this.guideLineInfo;
                this.guideLineInfo = autoTemplateLayout$GuideLineInfo0;
                this.updateLayoutWithGuideLine(autoTemplateLayout$GuideLineInfo1);
            }

            public final void setLayoutManager(LayoutManager autoTemplateLayout$LayoutManager0) {
                this.layoutManager = autoTemplateLayout$LayoutManager0;
            }

            private final void updateLayoutWithGuideLine(GuideLineInfo autoTemplateLayout$GuideLineInfo0) {
                if(autoTemplateLayout$GuideLineInfo0 != null) {
                    LayoutManager autoTemplateLayout$LayoutManager0 = this.layoutManager;
                    if(autoTemplateLayout$LayoutManager0 != null) {
                        autoTemplateLayout$LayoutManager0.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo0.getHoverIndex());
                        if(!autoTemplateLayout$LayoutManager0.isAtStart(autoTemplateLayout$GuideLineInfo0.getHoverIndex()) && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_LEFT) {
                            autoTemplateLayout$LayoutManager0.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo0.getHoverIndex() - 1);
                        }
                        else if(!autoTemplateLayout$LayoutManager0.isAtEnd(autoTemplateLayout$GuideLineInfo0.getHoverIndex()) && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_RIGHT) {
                            autoTemplateLayout$LayoutManager0.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo0.getHoverIndex() + 1);
                        }
                    }
                }
                GuideLineInfo autoTemplateLayout$GuideLineInfo1 = this.guideLineInfo;
                if(autoTemplateLayout$GuideLineInfo1 != null) {
                    LayoutManager autoTemplateLayout$LayoutManager1 = this.layoutManager;
                    if(autoTemplateLayout$LayoutManager1 != null) {
                        autoTemplateLayout$LayoutManager1.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo1.getHoverIndex());
                        if(!autoTemplateLayout$LayoutManager1.isAtStart(autoTemplateLayout$GuideLineInfo1.getHoverIndex()) && autoTemplateLayout$GuideLineInfo1.getOrientation() == Orientation.TO_LEFT) {
                            autoTemplateLayout$LayoutManager1.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo1.getHoverIndex() - 1);
                        }
                        else if(!autoTemplateLayout$LayoutManager1.isAtEnd(autoTemplateLayout$GuideLineInfo1.getHoverIndex()) && autoTemplateLayout$GuideLineInfo1.getOrientation() == Orientation.TO_RIGHT) {
                            autoTemplateLayout$LayoutManager1.updateCellPaddingAndMargins(autoTemplateLayout$GuideLineInfo1.getHoverIndex() + 1);
                        }
                    }
                }
                AutoTemplateLayout autoTemplateLayout0 = this.getAutoTemplateLayout();
                if(autoTemplateLayout0 != null) {
                    autoTemplateLayout0.invalidate();
                }
            }
        }

        @Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001F\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000F\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001F\u0010\r\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u001D\u0010\u000F\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\n¢\u0006\u0004\b\u000F\u0010\u000EJ\u001D\u0010\u0010\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\f\u001A\u00020\n¢\u0006\u0004\b\u0010\u0010\u000EJ\r\u0010\u0011\u001A\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003R$\u0010\u0013\u001A\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\u0016\u0010\u001B\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001B\u0010\u001AR\u0016\u0010\u001D\u001A\u00020\u001C8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001D\u0010\u001ER\u0014\u0010 \u001A\u00020\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0013\u0010%\u001A\u0004\u0018\u00010\"8F¢\u0006\u0006\u001A\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$Scroller;", "", "<init>", "()V", "Lkotlin/L;", "startAutoScroll", "", "isTopShown", "()Z", "isBottomShown", "", "y", "threshold", "calculateScrollVelocity", "(FF)V", "tryScrollUp", "tryScrollDown", "stopScroll", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "autoTemplateLayout", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "getAutoTemplateLayout", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "setAutoTemplateLayout", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;)V", "isInTopScrollHotSpot", "Z", "isInBottomScrollHotSpot", "", "autoScrollVelocity", "I", "com/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$Scroller$autoScrollRunnable$1", "autoScrollRunnable", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutManager$Scroller$autoScrollRunnable$1;", "Landroid/view/View;", "getScrollableLayout", "()Landroid/view/View;", "scrollableLayout", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Scroller {
            private final com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.LayoutManager.Scroller.autoScrollRunnable.1 autoScrollRunnable;
            private int autoScrollVelocity;
            private AutoTemplateLayout autoTemplateLayout;
            private boolean isInBottomScrollHotSpot;
            private boolean isInTopScrollHotSpot;

            public Scroller() {
                super();
                this.autoScrollRunnable = new Runnable() {
                    {
                        Scroller.this = autoTemplateLayout$LayoutManager$Scroller0;
                        super();
                    }

                    @Override
                    public void run() {
                        if(Scroller.access$getAutoScrollVelocity$p(Scroller.this) < 0 && Scroller.access$isTopShown(Scroller.this)) {
                            return;
                        }
                        if(Scroller.access$getAutoScrollVelocity$p(Scroller.this) > 0 && Scroller.access$isBottomShown(Scroller.this)) {
                            return;
                        }
                        View view0 = Scroller.this.getScrollableLayout();
                        if(view0 != null) {
                            view0.scrollBy(0, Scroller.access$getAutoScrollVelocity$p(Scroller.this));
                        }
                        View view1 = Scroller.this.getScrollableLayout();
                        if(view1 != null) {
                            Handler handler0 = view1.getHandler();
                            if(handler0 != null) {
                                handler0.postDelayed(this, 10L);
                            }
                        }
                    }
                };
            }

            public static final int access$getAutoScrollVelocity$p(Scroller autoTemplateLayout$LayoutManager$Scroller0) {
                return autoTemplateLayout$LayoutManager$Scroller0.autoScrollVelocity;
            }

            public static final boolean access$isBottomShown(Scroller autoTemplateLayout$LayoutManager$Scroller0) {
                return autoTemplateLayout$LayoutManager$Scroller0.isBottomShown();
            }

            public static final boolean access$isTopShown(Scroller autoTemplateLayout$LayoutManager$Scroller0) {
                return autoTemplateLayout$LayoutManager$Scroller0.isTopShown();
            }

            private final void calculateScrollVelocity(float f, float f1) {
                this.autoScrollVelocity = (int)((f - f1) / 2.0f);
            }

            public final AutoTemplateLayout getAutoTemplateLayout() {
                return this.autoTemplateLayout;
            }

            public final View getScrollableLayout() {
                return this.autoTemplateLayout == null ? null : this.autoTemplateLayout.getScrollableLayout();
            }

            private final boolean isBottomShown() {
                Rect rect0 = new Rect();
                AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
                if(autoTemplateLayout0 != null) {
                    autoTemplateLayout0.getLocalVisibleRect(rect0);
                }
                return this.autoTemplateLayout != null && rect0.bottom == this.autoTemplateLayout.getMeasuredWidth();
            }

            private final boolean isTopShown() {
                Rect rect0 = new Rect();
                AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
                if(autoTemplateLayout0 != null) {
                    autoTemplateLayout0.getLocalVisibleRect(rect0);
                }
                return rect0.top == 0;
            }

            public final void setAutoTemplateLayout(AutoTemplateLayout autoTemplateLayout0) {
                this.autoTemplateLayout = autoTemplateLayout0;
            }

            private final void startAutoScroll() {
                View view0 = this.getScrollableLayout();
                if(view0 != null) {
                    Handler handler0 = view0.getHandler();
                    if(handler0 != null) {
                        handler0.removeCallbacks(this.autoScrollRunnable);
                    }
                }
                View view1 = this.getScrollableLayout();
                if(view1 != null) {
                    Handler handler1 = view1.getHandler();
                    if(handler1 != null) {
                        handler1.post(this.autoScrollRunnable);
                    }
                }
            }

            public final void stopScroll() {
                this.isInBottomScrollHotSpot = false;
                this.isInTopScrollHotSpot = false;
                View view0 = this.getScrollableLayout();
                if(view0 != null) {
                    Handler handler0 = view0.getHandler();
                    if(handler0 != null) {
                        handler0.removeCallbacks(this.autoScrollRunnable);
                    }
                }
            }

            public final void tryScrollDown(float f, float f1) {
                this.calculateScrollVelocity(f, f1);
                if(!this.isInBottomScrollHotSpot) {
                    this.isInBottomScrollHotSpot = true;
                    this.startAutoScroll();
                }
            }

            public final void tryScrollUp(float f, float f1) {
                this.calculateScrollVelocity(f, f1);
                if(!this.isInTopScrollHotSpot) {
                    this.isInTopScrollHotSpot = true;
                    this.startAutoScroll();
                }
            }
        }

        private final LayoutTransition animation;
        private AutoTemplateLayout autoTemplateLayout;
        private final DragAndDropManager dragAndDropManager;
        private final Scroller scroller;
        private List sizes;
        private List template;

        public LayoutManager() {
            super();
            this.sizes = new ArrayList();
            this.template = h0.emptyList();
            DragAndDropManager autoTemplateLayout$LayoutManager$DragAndDropManager0 = new DragAndDropManager();
            autoTemplateLayout$LayoutManager$DragAndDropManager0.setLayoutManager(this);
            this.dragAndDropManager = autoTemplateLayout$LayoutManager$DragAndDropManager0;
            Scroller autoTemplateLayout$LayoutManager$Scroller0 = new Scroller();
            autoTemplateLayout$LayoutManager$Scroller0.setAutoTemplateLayout(this.autoTemplateLayout);
            this.scroller = autoTemplateLayout$LayoutManager$Scroller0;
            this.animation = new LayoutTransition();
        }

        public final void addCellAt(int v, CellSize autoTemplateLayout$CellSize0) {
            View view0;
            A.checkNotNullParameter(autoTemplateLayout$CellSize0, "size");
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            this.sizes.add(v, autoTemplateLayout$CellSize0);
            Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
            if(autoTemplateLayout$Adapter0 == null) {
                view0 = null;
            }
            else {
                Cell autoTemplateLayout$Cell0 = autoTemplateLayout$Adapter0.createViewHolder();
                view0 = autoTemplateLayout$Cell0 == null ? null : autoTemplateLayout$Cell0.getView();
            }
            autoTemplateLayout0.addView(view0, v);
            this.updateChildCellsInRange(v, h0.getLastIndex(this.sizes));
        }

        public final void addCellsAt(int v, List list0) {
            View view0;
            A.checkNotNullParameter(list0, "items");
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            int v1 = 0;
            for(Object object0: list0) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                int v2 = v1 + v;
                this.sizes.add(v2, ((CellSize)object0));
                Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
                if(autoTemplateLayout$Adapter0 == null) {
                    view0 = null;
                }
                else {
                    Cell autoTemplateLayout$Cell0 = autoTemplateLayout$Adapter0.createViewHolder();
                    if(autoTemplateLayout$Cell0 != null) {
                        view0 = autoTemplateLayout$Cell0.getView();
                    }
                }
                autoTemplateLayout0.addView(view0, v2);
                ++v1;
            }
            this.updateChildCellsInRange(v, h0.getLastIndex(this.sizes));
        }

        private final void createEmptyChildren() {
            View view0;
            int v1;
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 != null) {
                autoTemplateLayout0.setAnimationEnabled(false);
            }
            AutoTemplateLayout autoTemplateLayout1 = this.autoTemplateLayout;
            if(autoTemplateLayout1 != null) {
                autoTemplateLayout1.removeAllViews();
            }
            AutoTemplateLayout autoTemplateLayout2 = this.autoTemplateLayout;
            if(autoTemplateLayout2 == null) {
                v1 = 0;
            }
            else {
                Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout2.getAdapter();
                if(autoTemplateLayout$Adapter0 == null) {
                    v1 = 0;
                }
                else {
                    List list0 = autoTemplateLayout$Adapter0.getItems();
                    v1 = list0 == null ? 0 : list0.size();
                }
            }
            for(int v = 0; v < v1; ++v) {
                AutoTemplateLayout autoTemplateLayout3 = this.autoTemplateLayout;
                if(autoTemplateLayout3 != null) {
                    Adapter autoTemplateLayout$Adapter1 = autoTemplateLayout3.getAdapter();
                    if(autoTemplateLayout$Adapter1 == null) {
                        view0 = null;
                    }
                    else {
                        Cell autoTemplateLayout$Cell0 = autoTemplateLayout$Adapter1.createViewHolder();
                        if(autoTemplateLayout$Cell0 != null) {
                            view0 = autoTemplateLayout$Cell0.getView();
                        }
                    }
                    autoTemplateLayout3.addView(view0);
                }
            }
            AutoTemplateLayout autoTemplateLayout4 = this.autoTemplateLayout;
            if(autoTemplateLayout4 != null) {
                autoTemplateLayout4.setAnimationEnabled(true);
            }
        }

        public final void drawGuideLine(Canvas canvas0) {
            this.dragAndDropManager.drawGuideLine(canvas0);
        }

        public final void enableAnimation(boolean z) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 != null) {
                autoTemplateLayout0.setLayoutTransition((z ? this.animation : null));
            }
        }

        public final void enableDragAndDrop(boolean z) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 != null) {
                autoTemplateLayout0.setWillNotDraw(!z);
            }
            this.dragAndDropManager.enableDragAndDrop(z);
        }

        public final void enableDragAndDropForChild(View view0, boolean z) {
            A.checkNotNullParameter(view0, "view");
            this.dragAndDropManager.enableDragAndDropForChild(view0, z);
        }

        private final int findLineWith(int v) {
            int v1 = 0;
            for(Object object0: this.template) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                v -= ((Number)object0).intValue();
                if(v < 0) {
                    return v1;
                }
                ++v1;
            }
            return h0.getLastIndex(this.template);
        }

        public final AutoTemplateLayout getAutoTemplateLayout() {
            return this.autoTemplateLayout;
        }

        public final void initAllCells(List list0) {
            A.checkNotNullParameter(list0, "sizes");
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            List list1 = s0.toMutableList(list0);
            this.sizes = list1;
            this.setTemplate(autoTemplateLayout0.makeTemplate(list1.size()));
            this.createEmptyChildren();
            autoTemplateLayout0.post(new com.kakao.keditor.plugin.pluginspec.imagegrid.layout.a(this));
        }

        private static final void initAllCells$lambda$2(LayoutManager autoTemplateLayout$LayoutManager0) {
            A.checkNotNullParameter(autoTemplateLayout$LayoutManager0, "this$0");
            autoTemplateLayout$LayoutManager0.updateChildCellsInRange(0, autoTemplateLayout$LayoutManager0.sizes.size());
        }

        public final boolean isAtBottom(int v) {
            int v1 = this.sizes.size();
            int v2 = ((Number)this.template.get(h0.getLastIndex(this.template))).intValue();
            return v < this.sizes.size() && v1 - v2 <= v;
        }

        public final boolean isAtEnd(int v) {
            Iterable iterable0 = this.template;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            int v1 = 0;
            for(Object object0: iterable0) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                ((Number)object0).intValue();
                arrayList0.add(((int)(s0.sumOfInt(this.template.subList(0, v1 + 1)) - 1)));
                ++v1;
            }
            return arrayList0.contains(v);
        }

        public final boolean isAtStart(int v) {
            Iterable iterable0 = this.template;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            int v1 = 0;
            for(Object object0: iterable0) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                ((Number)object0).intValue();
                arrayList0.add(s0.sumOfInt(this.template.subList(0, v1)));
                ++v1;
            }
            return arrayList0.contains(v);
        }

        public final boolean isAtTop(int v) {
            return v >= 0 && v < ((Number)this.template.get(0)).intValue();
        }

        // 去混淆评级： 低(20)
        private final boolean isLeftTo(GuideLineInfo autoTemplateLayout$GuideLineInfo0, int v) {
            return autoTemplateLayout$GuideLineInfo0.getHoverIndex() == v && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_LEFT || !this.isAtStart(v) && autoTemplateLayout$GuideLineInfo0.getHoverIndex() == v - 1 && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_RIGHT;
        }

        // 去混淆评级： 低(20)
        private final boolean isRightTo(GuideLineInfo autoTemplateLayout$GuideLineInfo0, int v) {
            return autoTemplateLayout$GuideLineInfo0.getHoverIndex() == v && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_RIGHT || !this.isAtEnd(v) && autoTemplateLayout$GuideLineInfo0.getHoverIndex() == v + 1 && autoTemplateLayout$GuideLineInfo0.getOrientation() == Orientation.TO_LEFT;
        }

        public final void moveCellTo(int v, int v1) {
            View view0;
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            if(v == v1) {
                return;
            }
            Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
            if(autoTemplateLayout$Adapter0 != null) {
                autoTemplateLayout$Adapter0.onMoveCell(v, v1);
            }
            CellSize autoTemplateLayout$CellSize0 = (CellSize)this.sizes.get(v);
            this.sizes.remove(v);
            autoTemplateLayout0.removeViewAt(v);
            if(v1 > v) {
                --v1;
            }
            this.sizes.add(v1, autoTemplateLayout$CellSize0);
            Adapter autoTemplateLayout$Adapter1 = autoTemplateLayout0.getAdapter();
            if(autoTemplateLayout$Adapter1 == null) {
                view0 = null;
            }
            else {
                Cell autoTemplateLayout$Cell0 = autoTemplateLayout$Adapter1.createViewHolder();
                view0 = autoTemplateLayout$Cell0 == null ? null : autoTemplateLayout$Cell0.getView();
            }
            autoTemplateLayout0.addView(view0, v1);
            this.updateChildCellsInRange(Math.min(v, v1), Math.max(B.coerceAtMost(v + 1, h0.getLastIndex(this.sizes)), B.coerceAtMost(v1 + 1, h0.getLastIndex(this.sizes))));
        }

        private final List popAsList(List list0, int v) {
            if(v > 0) {
                List list1 = s0.take(list0, v);
                for(int v1 = 0; v1 < v; ++v1) {
                    list0.remove(0);
                }
                return list1;
            }
            return h0.emptyList();
        }

        public final void removeCellAt(int v) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            this.sizes.remove(v);
            autoTemplateLayout0.removeViewAt(v);
            this.updateChildCellsInRange(v, h0.getLastIndex(this.sizes));
        }

        public final void removeCellsAt(int v, int v1) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            for(int v2 = 0; v2 < v1; ++v2) {
                this.sizes.remove(v);
            }
            autoTemplateLayout0.removeViews(v, v1);
            this.updateChildCellsInRange(v, h0.getLastIndex(this.sizes));
        }

        public final void setAutoTemplateLayout(AutoTemplateLayout autoTemplateLayout0) {
            this.autoTemplateLayout = autoTemplateLayout0;
            this.scroller.setAutoTemplateLayout(autoTemplateLayout0);
        }

        private final void setTemplate(List list0) {
            this.template = list0;
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 != null) {
                Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
                if(autoTemplateLayout$Adapter0 != null) {
                    autoTemplateLayout$Adapter0.onTemplateChanged(this.template);
                }
            }
        }

        public final void stopScroll() {
            this.scroller.stopScroll();
        }

        public final void tryScrollDown(float f, float f1) {
            this.scroller.tryScrollDown(f, f1);
        }

        public final void tryScrollUp(float f, float f1) {
            this.scroller.tryScrollUp(f, f1);
        }

        public final void updateCellAt(int v, CellSize autoTemplateLayout$CellSize0) {
            A.checkNotNullParameter(autoTemplateLayout$CellSize0, "size");
            if(this.autoTemplateLayout == null) {
                return;
            }
            this.sizes.set(v, autoTemplateLayout$CellSize0);
            this.updateChildCellsInRange(v, v);
        }

        public final void updateCellPaddingAndMargins(int v) {
            int v8;
            int v4;
            int v3;
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            int v1 = autoTemplateLayout0.getInnerPadding();
            GuideLineInfo autoTemplateLayout$GuideLineInfo0 = this.dragAndDropManager.getGuideLineInfo();
            int v2 = 0;
            if(autoTemplateLayout$GuideLineInfo0 == null || !this.isLeftTo(autoTemplateLayout$GuideLineInfo0, v)) {
                v3 = this.isAtStart(v) ? 0 : v1 / 2;
            }
            else {
                v3 = autoTemplateLayout0.getInnerPadding();
            }
            GuideLineInfo autoTemplateLayout$GuideLineInfo1 = this.dragAndDropManager.getGuideLineInfo();
            if(autoTemplateLayout$GuideLineInfo1 == null || !this.isRightTo(autoTemplateLayout$GuideLineInfo1, v)) {
                v4 = this.isAtEnd(v) ? 0 : autoTemplateLayout0.getInnerPadding() - v1 / 2;
            }
            else {
                v4 = autoTemplateLayout0.getInnerPadding();
            }
            int v5 = this.isAtTop(v) ? 0 : v1 / 2;
            int v6 = this.isAtBottom(v) ? 0 : autoTemplateLayout0.getInnerPadding() - v1 / 2;
            View view0 = autoTemplateLayout0.getChildAt(v);
            if(view0 != null) {
                view0.setPadding(v3, v5, v4, v6);
            }
            Drawable drawable0 = autoTemplateLayout0.getGuideLineDrawable();
            int v7 = B.coerceAtLeast((drawable0 == null ? 0 : drawable0.getIntrinsicWidth()), 10);
            View view1 = autoTemplateLayout0.getChildAt(v);
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = null;
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1 == null ? null : view1.getLayoutParams();
            if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
                viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0;
            }
            if(viewGroup$MarginLayoutParams0 != null) {
                GuideLineInfo autoTemplateLayout$GuideLineInfo2 = this.dragAndDropManager.getGuideLineInfo();
                if(autoTemplateLayout$GuideLineInfo2 == null || !this.isRightTo(autoTemplateLayout$GuideLineInfo2, v)) {
                    v8 = 0;
                }
                else if(this.isAtEnd(v)) {
                    v8 = (autoTemplateLayout0.getInnerPadding() + v7) * 2;
                }
                else {
                    v8 = v7 / 2;
                }
                viewGroup$MarginLayoutParams0.setMarginEnd(v8);
            }
            if(viewGroup$MarginLayoutParams0 != null) {
                GuideLineInfo autoTemplateLayout$GuideLineInfo3 = this.dragAndDropManager.getGuideLineInfo();
                if(autoTemplateLayout$GuideLineInfo3 != null && this.isLeftTo(autoTemplateLayout$GuideLineInfo3, v)) {
                    v2 = this.isAtStart(v) ? (autoTemplateLayout0.getInnerPadding() + v7) * 2 : v7 - v7 / 2;
                }
                viewGroup$MarginLayoutParams0.setMarginStart(v2);
            }
            if(view1 != null) {
                view1.setLayoutParams(viewGroup$MarginLayoutParams0);
            }
        }

        public final void updateCellWithSameSizeAt(int v) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            if(v < 0 || v > h0.getLastIndex(this.sizes)) {
                throw new IndexOutOfBoundsException();
            }
            Cell autoTemplateLayout$Cell0 = autoTemplateLayout0.getViewHolderAt(v);
            if(autoTemplateLayout$Cell0 != null) {
                Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
                if(autoTemplateLayout$Adapter0 != null) {
                    autoTemplateLayout$Adapter0.onBindViewHolder(autoTemplateLayout$Cell0, v);
                }
            }
        }

        public final void updateCellsAt(int v, int v1, List list0) {
            A.checkNotNullParameter(list0, "items");
            if(this.autoTemplateLayout == null) {
                return;
            }
            if(v1 != list0.size()) {
                throw new IllegalArgumentException("Given count(" + v1 + ") does not match item count(" + list0.size() + ").");
            }
            int v2 = 0;
            for(Object object0: list0) {
                if(v2 < 0) {
                    h0.throwIndexOverflow();
                }
                this.sizes.set(v2 + v, ((CellSize)object0));
                ++v2;
            }
            this.updateChildCellsInRange(v, v1 + v - 1);
        }

        public final void updateChildCellsInRange(int v, int v1) {
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            this.setTemplate(autoTemplateLayout0.makeTemplate(this.sizes.size()));
            int v2 = B.coerceAtLeast(this.findLineWith(v) - 1, 0);
            int v3 = this.findLineWith(v1);
            this.updateLinesIn(v2, v3 + 1);
            int v4 = s0.sumOfInt(this.template.subList(0, v2));
            int v5 = s0.sumOfInt(this.template.subList(0, v3 + 1));
            if(v4 <= v5 - 1) {
                while(true) {
                    Cell autoTemplateLayout$Cell0 = autoTemplateLayout0.getViewHolderAt(v4);
                    if(autoTemplateLayout$Cell0 != null) {
                        Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
                        if(autoTemplateLayout$Adapter0 != null) {
                            autoTemplateLayout$Adapter0.onBindViewHolder(autoTemplateLayout$Cell0, v4);
                        }
                    }
                    if(v4 == v5 - 1) {
                        break;
                    }
                    ++v4;
                }
            }
        }

        private final void updateLinesIn(int v, int v1) {
            Iterator iterator7;
            ViewGroup.LayoutParams viewGroup$LayoutParams0;
            Iterator iterator6;
            int v9;
            View view2;
            AutoTemplateLayout autoTemplateLayout0 = this.autoTemplateLayout;
            if(autoTemplateLayout0 == null) {
                return;
            }
            if(v >= 0 && v1 >= v) {
                Iterable iterable0 = this.sizes;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    CellSize autoTemplateLayout$CellSize0 = (CellSize)object0;
                    arrayList0.add(((double)(autoTemplateLayout$CellSize0.getCellHeight() == 0 ? 0.0 : ((double)autoTemplateLayout$CellSize0.getCellWidth()) / ((double)autoTemplateLayout$CellSize0.getCellHeight()))));
                }
                List list0 = s0.toMutableList(arrayList0);
                Iterable iterable1 = this.template;
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                for(Object object1: iterable1) {
                    arrayList1.add(s0.toMutableList(this.popAsList(list0, B.coerceAtMost(((Number)object1).intValue(), list0.size()))));
                }
                if(autoTemplateLayout0.getMinSingleCellWidth() > 0) {
                    for(Object object2: arrayList1) {
                        List list1 = (List)object2;
                        if(list1.size() <= 1) {
                            break;
                        }
                        double f = Math.sqrt(((double)(autoTemplateLayout0.getMeasuredWidth() - autoTemplateLayout0.getMinSingleCellWidth())) / ((double)(autoTemplateLayout0.getMinSingleCellWidth() * (list1.size() - 1))));
                        int v3 = 0;
                        for(Object object3: list1) {
                            if(v3 < 0) {
                                h0.throwIndexOverflow();
                            }
                            double f1 = ((Number)object3).doubleValue();
                            if(f < 1.0) {
                                throw new ArithmeticException(e.k(autoTemplateLayout0.getMinSingleCellWidth(), "A cell in given template cannot be calculated as smaller than minSingleCellWidth(", ")."));
                            }
                            list1.set(v3, B.coerceIn(f1, 1.0 / f, f));
                            ++v3;
                        }
                    }
                }
                int v4 = s0.sumOfInt(this.template.subList(0, v));
                View view0 = this.autoTemplateLayout == null ? null : this.autoTemplateLayout.getChildAt(v4 - 1);
                View view1 = this.autoTemplateLayout == null ? null : this.autoTemplateLayout.getChildAt(v4 - 1);
                int v5 = 0;
                Iterator iterator4 = arrayList1.subList(v, v1).iterator();
                for(int v2 = 0; iterator4.hasNext(); v2 = 0) {
                    Object object4 = iterator4.next();
                    if(v5 < 0) {
                        h0.throwIndexOverflow();
                    }
                    List list2 = (List)object4;
                    int v6 = v5 + v;
                    if(v6 > 0) {
                        view1 = view0;
                    }
                    double f2 = s0.sumOfDouble(list2);
                    if(f2 == 0.0) {
                        view2 = view1;
                    }
                    else {
                        view2 = view1;
                        v2 = (int)(((double)autoTemplateLayout0.getMeasuredWidth()) / f2);
                    }
                    int v7 = 0;
                    int v8 = 0;
                    for(Iterator iterator5 = list2.iterator(); iterator5.hasNext(); iterator5 = iterator7) {
                        Object object5 = iterator5.next();
                        if(v7 < 0) {
                            h0.throwIndexOverflow();
                        }
                        double f3 = ((Number)object5).doubleValue();
                        View view3 = autoTemplateLayout0.getChildAt(v4);
                        if(v7 == h0.getLastIndex(list2)) {
                            v9 = autoTemplateLayout0.getMeasuredWidth() - v8;
                            iterator6 = iterator4;
                        }
                        else {
                            iterator6 = iterator4;
                            v9 = (int)(((double)v2) * f3);
                            v8 += v9;
                        }
                        if(view3 == null) {
                            iterator7 = iterator5;
                            viewGroup$LayoutParams0 = null;
                        }
                        else {
                            viewGroup$LayoutParams0 = view3.getLayoutParams();
                            iterator7 = iterator5;
                        }
                        LayoutParams autoTemplateLayout$LayoutParams0 = viewGroup$LayoutParams0 instanceof LayoutParams ? ((LayoutParams)viewGroup$LayoutParams0) : null;
                        if(autoTemplateLayout$LayoutParams0 != null) {
                            autoTemplateLayout$LayoutParams0.resetConstraints();
                            autoTemplateLayout$LayoutParams0.width = v9;
                            autoTemplateLayout$LayoutParams0.height = v2;
                            if(v6 > 0) {
                                A.checkNotNull(view2);
                                autoTemplateLayout$LayoutParams0.topToBottom = view2.getId();
                            }
                            else {
                                autoTemplateLayout$LayoutParams0.topToTop = autoTemplateLayout0.getId();
                            }
                            if(v7 == h0.getLastIndex(list2)) {
                                autoTemplateLayout$LayoutParams0.endToEnd = autoTemplateLayout0.getId();
                            }
                            else if(v7 == 0) {
                                autoTemplateLayout$LayoutParams0.startToStart = autoTemplateLayout0.getId();
                            }
                            if(v7 > 0) {
                                A.checkNotNull(view0);
                                autoTemplateLayout$LayoutParams0.startToEnd = view0.getId();
                            }
                            if(v7 < h0.getLastIndex(list2)) {
                                autoTemplateLayout$LayoutParams0.endToStart = autoTemplateLayout0.getChildAt(v4 + 1).getId();
                            }
                        }
                        if(view3 != null) {
                            this.updateCellPaddingAndMargins(v4);
                            view0 = view3;
                        }
                        ++v4;
                        ++v7;
                        iterator4 = iterator6;
                    }
                    Adapter autoTemplateLayout$Adapter0 = autoTemplateLayout0.getAdapter();
                    if(autoTemplateLayout$Adapter0 != null) {
                        autoTemplateLayout$Adapter0.onChildrenSizesChanged();
                    }
                    view1 = view2;
                    ++v5;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tR$\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u000B\u0010\f\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$LayoutParams;", "Landroidx/constraintlayout/widget/e;", "", "width", "height", "<init>", "(II)V", "Lkotlin/L;", "resetConstraints", "()V", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "cell", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "getCell", "()Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "setCell", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class LayoutParams extends androidx.constraintlayout.widget.e {
        private Cell cell;

        public LayoutParams(int v, int v1) {
            super(v, v1);
        }

        public final Cell getCell() {
            return this.cell;
        }

        public final void resetConstraints() {
            this.topToBottom = -1;
            this.topToTop = -1;
            this.bottomToTop = -1;
            this.bottomToBottom = -1;
            this.startToEnd = -1;
            this.startToStart = -1;
            this.endToStart = -1;
            this.endToEnd = -1;
        }

        public final void setCell(Cell autoTemplateLayout$Cell0) {
            this.cell = autoTemplateLayout$Cell0;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$OnCellDragListener;", "", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$DragState;", "dragState", "Lkotlin/L;", "onDragStateChanged", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$DragState;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public interface OnCellDragListener {
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        public static final class DefaultImpls {
            public static void onDragStateChanged(OnCellDragListener autoTemplateLayout$OnCellDragListener0, DragState autoTemplateLayout$DragState0) {
                A.checkNotNullParameter(autoTemplateLayout$DragState0, "dragState");
            }
        }

        void onDragStateChanged(DragState arg1);
    }

    private static final int AUTO_SCROLL_DELAY = 10;
    private static final float CELL_HOTSPOT_WIDTH_DP = 30.0f;
    public static final Companion Companion = null;
    private static final int DEFAULT_GUIDELINE_WIDTH = 10;
    private static final float SCROLL_HOTSPOT_HEIGHT_DP = 50.0f;
    private Adapter adapter;
    private OnCellDragListener cellDragListener;
    private Drawable guideLineDrawable;
    private Integer guideLineTint;
    private int innerPadding;
    private boolean isAnimationEnabled;
    private boolean isDragAndDropEnabled;
    private LayoutManager layoutManager;
    private int minSingleCellWidth;
    private View scrollableLayout;

    static {
        AutoTemplateLayout.Companion = new Companion(null);
    }

    public AutoTemplateLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public AutoTemplateLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public AutoTemplateLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        LayoutManager autoTemplateLayout$LayoutManager0 = new LayoutManager();
        autoTemplateLayout$LayoutManager0.setAutoTemplateLayout(this);
        this.layoutManager = autoTemplateLayout$LayoutManager0;
    }

    public AutoTemplateLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final View findCellAtPosition(float f, float f1) {
        for(Object object0: ViewGroupKt.getChildren(this)) {
            View view0 = (View)object0;
            if(f > view0.getX() && f < view0.getX() + ((float)view0.getMeasuredWidth()) && f1 > view0.getY() && f1 < view0.getY() + ((float)view0.getMeasuredHeight())) {
                return view0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final Adapter getAdapter() {
        return this.adapter;
    }

    public final OnCellDragListener getCellDragListener() {
        return this.cellDragListener;
    }

    public Drawable getGuideLineDrawable() {
        return this.guideLineDrawable;
    }

    public Integer getGuideLineTint() {
        return this.guideLineTint;
    }

    public int getInnerPadding() {
        return this.innerPadding;
    }

    public int getMinSingleCellWidth() {
        return this.minSingleCellWidth;
    }

    public final View getScrollableLayout() {
        return this.scrollableLayout;
    }

    private final Cell getViewHolderAt(int v) {
        View view0 = this.getChildAt(v);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0 == null ? null : view0.getLayoutParams();
        LayoutParams autoTemplateLayout$LayoutParams0 = viewGroup$LayoutParams0 instanceof LayoutParams ? ((LayoutParams)viewGroup$LayoutParams0) : null;
        return autoTemplateLayout$LayoutParams0 == null ? null : autoTemplateLayout$LayoutParams0.getCell();
    }

    public final boolean isAnimationEnabled() {
        return this.isAnimationEnabled;
    }

    public final boolean isDragAndDropEnabled() {
        return this.isDragAndDropEnabled;
    }

    public List makeTemplate(int v) {
        List list0 = new ArrayList();
        while(true) {
            int v1 = 3;
            if(v < 3) {
                break;
            }
            if(list0.size() % 2 == 0) {
                v1 = 2;
            }
            list0.add(v1);
            v -= v1;
        }
        switch(v) {
            case 1: {
                if(list0.size() == 0) {
                    list0.add(1);
                    return list0;
                }
                switch(((Number)s0.last(list0)).intValue()) {
                    case 2: {
                        list0.set(h0.getLastIndex(list0), 3);
                        return list0;
                    }
                    case 3: {
                        list0.set(h0.getLastIndex(list0), 2);
                        list0.add(2);
                        return list0;
                    }
                    default: {
                        return list0;
                    }
                }
            }
            case 2: {
                list0.add(2);
                return list0;
            }
            default: {
                return list0;
            }
        }
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        super.onDraw(canvas0);
        this.layoutManager.drawGuideLine(canvas0);
    }

    public final void setAdapter(Adapter autoTemplateLayout$Adapter0) {
        this.adapter = autoTemplateLayout$Adapter0;
        if(autoTemplateLayout$Adapter0 != null) {
            autoTemplateLayout$Adapter0.onAttachedToLayout(this);
        }
    }

    public final void setAnimationEnabled(boolean z) {
        this.isAnimationEnabled = z;
        this.layoutManager.enableAnimation(z);
    }

    public final void setCellDragListener(OnCellDragListener autoTemplateLayout$OnCellDragListener0) {
        this.cellDragListener = autoTemplateLayout$OnCellDragListener0;
    }

    public final void setDragAndDropEnabled(boolean z) {
        this.isDragAndDropEnabled = z;
        this.layoutManager.enableDragAndDrop(z);
    }

    public void setGuideLineDrawable(Drawable drawable0) {
        this.guideLineDrawable = drawable0;
    }

    public void setGuideLineTint(Integer integer0) {
        this.guideLineTint = integer0;
    }

    public void setInnerPadding(int v) {
        this.innerPadding = v;
        this.requestLayout();
    }

    public void setMinSingleCellWidth(int v) {
        this.minSingleCellWidth = v;
        this.requestLayout();
    }

    public final void setScrollableLayout(View view0) {
        this.scrollableLayout = view0;
    }
}


package com.kakao.keditor.plugin.pluginspec.imagegrid;

import Bd.e;
import U7.l;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.delegate.ImageLoader.DefaultImpls;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.plugin.databinding.KeItemImageGridSingleBinding;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.Adapter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout.Cell;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0015\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00013B/\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\n\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001A\u00020\u00032\u0006\u0010\u0014\u001A\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001F\u0010\u0019\u001A\u00020\u000F2\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u001F\u0010\u001D\u001A\u00020\u000F2\u0006\u0010\u001B\u001A\u00020\r2\u0006\u0010\u001C\u001A\u00020\rH\u0016¢\u0006\u0004\b\u001D\u0010\u001EJ\u001D\u0010!\u001A\u00020\u000F2\f\u0010 \u001A\b\u0012\u0004\u0012\u00020\r0\u001FH\u0016¢\u0006\u0004\b!\u0010\"J\u000F\u0010#\u001A\u00020\u000FH\u0016¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001A\u00020\r*\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u0013\u0010\'\u001A\u00020\r*\u00020\u0002H\u0014¢\u0006\u0004\b\'\u0010&R$\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u0010\t\u001A\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b\t\u0010.R\u0017\u0010\n\u001A\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001A\u0004\b/\u0010.R\u001A\u00102\u001A\b\u0012\u0004\u0012\u00020\u00020\u001F8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Adapter;", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter$ImageGridCell;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;", "autoTemplateLayout", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "imageGridItem", "", "isEditable", "representativeImageEnabled", "<init>", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout;Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;ZZ)V", "", "position", "Lkotlin/L;", "setFocus", "(I)V", "setRepresentativeImage", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter$ImageGridCell;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "holder", "onBindViewHolder", "(Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;I)V", "fromIndex", "toIndex", "onMoveCell", "(II)V", "", "template", "onTemplateChanged", "(Ljava/util/List;)V", "onChildrenSizesChanged", "()V", "getWidth", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)I", "getHeight", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "getImageGridItem", "()Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;", "setImageGridItem", "(Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridItem;)V", "Z", "()Z", "getRepresentativeImageEnabled", "getItems", "()Ljava/util/List;", "items", "ImageGridCell", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ImageGridAdapter extends Adapter {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u001D\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u00052\u0006\u0010\r\u001A\u00020\f¢\u0006\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R \u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R \u0010\b\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/ImageGridAdapter$ImageGridCell;", "Lcom/kakao/keditor/plugin/pluginspec/imagegrid/layout/AutoTemplateLayout$Cell;", "Lcom/kakao/keditor/plugin/databinding/KeItemImageGridSingleBinding;", "binding", "Lkotlin/Function1;", "", "Lkotlin/L;", "onFocusClicked", "onRepresentativeClicked", "<init>", "(Lcom/kakao/keditor/plugin/databinding/KeItemImageGridSingleBinding;LU7/l;LU7/l;)V", "position", "Lcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;", "item", "bind", "(ILcom/kakao/keditor/plugin/itemspec/imagegrid/ImageGridCellItem;)V", "Lcom/kakao/keditor/plugin/databinding/KeItemImageGridSingleBinding;", "getBinding", "()Lcom/kakao/keditor/plugin/databinding/KeItemImageGridSingleBinding;", "LU7/l;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ImageGridCell extends Cell {
        private final KeItemImageGridSingleBinding binding;
        private final l onFocusClicked;
        private final l onRepresentativeClicked;

        public ImageGridCell(KeItemImageGridSingleBinding keItemImageGridSingleBinding0, l l0, l l1) {
            A.checkNotNullParameter(keItemImageGridSingleBinding0, "binding");
            A.checkNotNullParameter(l0, "onFocusClicked");
            A.checkNotNullParameter(l1, "onRepresentativeClicked");
            View view0 = keItemImageGridSingleBinding0.getRoot();
            A.checkNotNullExpressionValue(view0, "getRoot(...)");
            super(view0);
            this.binding = keItemImageGridSingleBinding0;
            this.onFocusClicked = l0;
            this.onRepresentativeClicked = l1;
        }

        public final void bind(int v, ImageGridCellItem imageGridCellItem0) {
            A.checkNotNullParameter(imageGridCellItem0, "item");
            e e0 = new e(28, this, imageGridCellItem0);
            this.binding.keItemImage.post(e0);
            KeItemImageGridSingleBinding keItemImageGridSingleBinding0 = this.binding;
            if(keItemImageGridSingleBinding0.getIsEditable()) {
                keItemImageGridSingleBinding0.setHasFocus(imageGridCellItem0.isFocused());
                keItemImageGridSingleBinding0.getRoot().setOnClickListener(new a(this, v, 0));
            }
            if(keItemImageGridSingleBinding0.getRepresentativeImageEnabled()) {
                keItemImageGridSingleBinding0.setIsRepresent(imageGridCellItem0.isRepresent());
                a a0 = new a(this, v, 1);
                keItemImageGridSingleBinding0.keItemImageRepresentImageBtn.setOnClickListener(a0);
            }
        }

        private static final void bind$lambda$0(ImageGridCell imageGridAdapter$ImageGridCell0, ImageGridCellItem imageGridCellItem0) {
            A.checkNotNullParameter(imageGridAdapter$ImageGridCell0, "this$0");
            A.checkNotNullParameter(imageGridCellItem0, "$item");
            ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
            if(imageLoader0 != null) {
                A.checkNotNullExpressionValue(imageGridAdapter$ImageGridCell0.binding.keItemImage, "keItemImage");
                DefaultImpls.loadImage$default(imageLoader0, imageGridAdapter$ImageGridCell0.binding.keItemImage, imageGridCellItem0.getSrc(), "imageGrid", null, null, null, null, null, false, 504, null);
            }
        }

        private static final void bind$lambda$3$lambda$1(ImageGridCell imageGridAdapter$ImageGridCell0, int v, View view0) {
            A.checkNotNullParameter(imageGridAdapter$ImageGridCell0, "this$0");
            imageGridAdapter$ImageGridCell0.onFocusClicked.invoke(v);
        }

        private static final void bind$lambda$3$lambda$2(ImageGridCell imageGridAdapter$ImageGridCell0, int v, View view0) {
            A.checkNotNullParameter(imageGridAdapter$ImageGridCell0, "this$0");
            Keditor.clickEvent$default(Keditor.INSTANCE, "kImageGrid", "representation", null, 4, null);
            imageGridAdapter$ImageGridCell0.onRepresentativeClicked.invoke(v);
        }

        public final KeItemImageGridSingleBinding getBinding() {
            return this.binding;
        }
    }

    private ImageGridItem imageGridItem;
    private final boolean isEditable;
    private final boolean representativeImageEnabled;

    public ImageGridAdapter(AutoTemplateLayout autoTemplateLayout0, ImageGridItem imageGridItem0, boolean z, boolean z1) {
        A.checkNotNullParameter(autoTemplateLayout0, "autoTemplateLayout");
        super(autoTemplateLayout0);
        this.imageGridItem = imageGridItem0;
        this.isEditable = z;
        this.representativeImageEnabled = z1;
    }

    public ImageGridAdapter(AutoTemplateLayout autoTemplateLayout0, ImageGridItem imageGridItem0, boolean z, boolean z1, int v, s s0) {
        if((v & 2) != 0) {
            imageGridItem0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            z1 = false;
        }
        this(autoTemplateLayout0, imageGridItem0, z, z1);
    }

    public int getHeight(ImageGridCellItem imageGridCellItem0) {
        A.checkNotNullParameter(imageGridCellItem0, "<this>");
        return imageGridCellItem0.getOriginHeight();
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public int getHeight(Object object0) {
        return this.getHeight(((ImageGridCellItem)object0));
    }

    public final ImageGridItem getImageGridItem() {
        return this.imageGridItem;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public List getItems() {
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            List list0 = imageGridItem0.getImages();
            return list0 == null ? h0.emptyList() : list0;
        }
        return h0.emptyList();
    }

    public final boolean getRepresentativeImageEnabled() {
        return this.representativeImageEnabled;
    }

    public int getWidth(ImageGridCellItem imageGridCellItem0) {
        A.checkNotNullParameter(imageGridCellItem0, "<this>");
        return imageGridCellItem0.getOriginWidth();
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public int getWidth(Object object0) {
        return this.getWidth(((ImageGridCellItem)object0));
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public void onBindViewHolder(Cell autoTemplateLayout$Cell0, int v) {
        A.checkNotNullParameter(autoTemplateLayout$Cell0, "holder");
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            List list0 = imageGridItem0.getImages();
            if(list0 != null) {
                ImageGridCellItem imageGridCellItem0 = (ImageGridCellItem)list0.get(v);
                if(imageGridCellItem0 != null) {
                    ((ImageGridCell)autoTemplateLayout$Cell0).bind(v, imageGridCellItem0);
                }
            }
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public void onChildrenSizesChanged() {
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            Iterable iterable0 = imageGridItem0.getShape();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            int v = 0;
            for(Object object0: iterable0) {
                int v1 = ((Number)object0).intValue() + v;
                Iterable iterable1 = imageGridItem0.getImages().subList(v, v1);
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                Iterator iterator1 = iterable1.iterator();
                while(true) {
                    double f = 0.0;
                    if(!iterator1.hasNext()) {
                        break;
                    }
                    Object object1 = iterator1.next();
                    ImageGridCellItem imageGridCellItem0 = (ImageGridCellItem)object1;
                    if(imageGridCellItem0.getOriginHeight() != 0) {
                        f = ((double)imageGridCellItem0.getOriginWidth()) / ((double)imageGridCellItem0.getOriginHeight());
                    }
                    arrayList1.add(f);
                }
                double f1 = s0.sumOfDouble(arrayList1);
                int v2 = 0;
                for(Object object2: arrayList1) {
                    if(v2 < 0) {
                        h0.throwIndexOverflow();
                    }
                    ((ImageGridCellItem)imageGridItem0.getImages().get(v2 + v)).setWidthPercent((f1 == 0.0 ? 0.0 : ((Number)object2).doubleValue() * 100.0 / f1));
                    ++v2;
                }
                arrayList0.add(L.INSTANCE);
                v = v1;
            }
        }
    }

    public ImageGridCell onCreateViewHolder(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        KeItemImageGridSingleBinding keItemImageGridSingleBinding0 = KeItemImageGridSingleBinding.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        keItemImageGridSingleBinding0.setIsEditable(this.isEditable);
        keItemImageGridSingleBinding0.setRepresentativeImageEnabled(this.representativeImageEnabled);
        A.checkNotNullExpressionValue(keItemImageGridSingleBinding0, "apply(...)");
        return new ImageGridCell(keItemImageGridSingleBinding0, new l() {
            {
                super(1, object0, ImageGridAdapter.class, "setFocus", "setFocus(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                ((ImageGridAdapter)this.receiver).setFocus(v);
            }
        }, new l() {
            {
                super(1, object0, ImageGridAdapter.class, "setRepresentativeImage", "setRepresentativeImage(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                ((ImageGridAdapter)this.receiver).setRepresentativeImage(v);
            }
        });
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public Cell onCreateViewHolder(ViewGroup viewGroup0) {
        return this.onCreateViewHolder(viewGroup0);
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public void onMoveCell(int v, int v1) {
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            imageGridItem0.moveImageTo(v, v1);
        }
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.layout.AutoTemplateLayout$Adapter
    public void onTemplateChanged(List list0) {
        A.checkNotNullParameter(list0, "template");
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            imageGridItem0.setShape(list0);
        }
    }

    private final void setFocus(int v) {
        int v1 = this.imageGridItem == null ? -1 : this.imageGridItem.getFocusedImageIndex();
        ImageGridItem imageGridItem0 = this.imageGridItem;
        if(imageGridItem0 != null) {
            imageGridItem0.setFocusedImage(v);
        }
        if(v1 >= 0) {
            this.notifyItemChangedWithSameSize(v1);
        }
        this.notifyItemChangedWithSameSize(v);
    }

    public final void setImageGridItem(ImageGridItem imageGridItem0) {
        this.imageGridItem = imageGridItem0;
    }

    private final void setRepresentativeImage(int v) {
        int v1 = this.imageGridItem == null ? -1 : this.imageGridItem.getRepresentativeImageIndex();
        if(v1 == v) {
            ImageGridItem imageGridItem0 = this.imageGridItem;
            if(imageGridItem0 != null) {
                imageGridItem0.clearRepresentativeInternal();
            }
        }
        else {
            ImageGridItem imageGridItem1 = this.imageGridItem;
            if(imageGridItem1 != null) {
                imageGridItem1.setRepresentativeImageInternal(v);
            }
            if(v1 >= 0) {
                this.notifyItemChangedWithSameSize(v1);
            }
        }
        this.notifyItemChangedWithSameSize(v);
    }
}


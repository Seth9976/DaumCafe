package com.kakao.keditor.util.eventbus;

import B.e;
import U7.l;
import android.text.Editable;
import android.view.View;
import androidx.compose.animation.j0;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.itemspec.ItemSpec;
import com.kakao.keditor.request.KeditorRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/kakao/keditor/util/eventbus/ItemSpecRequest;", "Lcom/kakao/keditor/request/KeditorRequest;", "()V", "FocusCategory", "TextSelectionChanged", "UpdateItemSpec", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class ItemSpecRequest implements KeditorRequest {
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000B\u0010\u000B\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$FocusCategory;", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest;", "item", "Lcom/kakao/keditor/KeditorItem;", "view", "Landroid/view/View;", "(Lcom/kakao/keditor/KeditorItem;Landroid/view/View;)V", "getItem", "()Lcom/kakao/keditor/KeditorItem;", "getView", "()Landroid/view/View;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class FocusCategory extends ItemSpecRequest {
        private final KeditorItem item;
        private final View view;

        public FocusCategory() {
            this(null, null, 3, null);
        }

        public FocusCategory(KeditorItem keditorItem0, View view0) {
            super();
            this.item = keditorItem0;
            this.view = view0;
        }

        public FocusCategory(KeditorItem keditorItem0, View view0, int v, s s0) {
            if((v & 1) != 0) {
                keditorItem0 = null;
            }
            if((v & 2) != 0) {
                view0 = null;
            }
            this(keditorItem0, view0);
        }

        public final KeditorItem component1() {
            return this.item;
        }

        public final View component2() {
            return this.view;
        }

        public final FocusCategory copy(KeditorItem keditorItem0, View view0) {
            return new FocusCategory(keditorItem0, view0);
        }

        public static FocusCategory copy$default(FocusCategory itemSpecRequest$FocusCategory0, KeditorItem keditorItem0, View view0, int v, Object object0) {
            if((v & 1) != 0) {
                keditorItem0 = itemSpecRequest$FocusCategory0.item;
            }
            if((v & 2) != 0) {
                view0 = itemSpecRequest$FocusCategory0.view;
            }
            return itemSpecRequest$FocusCategory0.copy(keditorItem0, view0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof FocusCategory)) {
                return false;
            }
            return A.areEqual(this.item, ((FocusCategory)object0).item) ? A.areEqual(this.view, ((FocusCategory)object0).view) : false;
        }

        public final KeditorItem getItem() {
            return this.item;
        }

        public final View getView() {
            return this.view;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.item == null ? 0 : this.item.hashCode();
            View view0 = this.view;
            if(view0 != null) {
                v = view0.hashCode();
            }
            return v1 * 0x1F + v;
        }

        @Override
        public String toString() {
            return "FocusCategory(item=" + this.item + ", view=" + this.view + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0002\u0010\fJ\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001A\u00020\bHÆ\u0003J\t\u0010\u0019\u001A\u00020\nHÆ\u0003J\t\u0010\u001A\u001A\u00020\nHÆ\u0003JA\u0010\u001B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\nHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\u0006\u0010 \u001A\u00020\u001DJ\t\u0010!\u001A\u00020\nHÖ\u0001J\t\u0010\"\u001A\u00020#HÖ\u0001R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u000B\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$TextSelectionChanged;", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest;", "spans", "", "Landroid/text/style/CharacterStyle;", "s", "Landroid/text/Editable;", "alignment", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "start", "", "end", "(Ljava/util/List;Landroid/text/Editable;Lcom/kakao/keditor/plugin/attrs/Alignment;II)V", "getAlignment", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "getEnd", "()I", "getS", "()Landroid/text/Editable;", "getSpans", "()Ljava/util/List;", "getStart", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hasLength", "hashCode", "toString", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class TextSelectionChanged extends ItemSpecRequest {
        private final Alignment alignment;
        private final int end;
        private final Editable s;
        private final List spans;
        private final int start;

        public TextSelectionChanged(List list0, Editable editable0, Alignment alignment0, int v, int v1) {
            A.checkNotNullParameter(list0, "spans");
            A.checkNotNullParameter(editable0, "s");
            A.checkNotNullParameter(alignment0, "alignment");
            super();
            this.spans = list0;
            this.s = editable0;
            this.alignment = alignment0;
            this.start = v;
            this.end = v1;
        }

        public final List component1() {
            return this.spans;
        }

        public final Editable component2() {
            return this.s;
        }

        public final Alignment component3() {
            return this.alignment;
        }

        public final int component4() {
            return this.start;
        }

        public final int component5() {
            return this.end;
        }

        public final TextSelectionChanged copy(List list0, Editable editable0, Alignment alignment0, int v, int v1) {
            A.checkNotNullParameter(list0, "spans");
            A.checkNotNullParameter(editable0, "s");
            A.checkNotNullParameter(alignment0, "alignment");
            return new TextSelectionChanged(list0, editable0, alignment0, v, v1);
        }

        public static TextSelectionChanged copy$default(TextSelectionChanged itemSpecRequest$TextSelectionChanged0, List list0, Editable editable0, Alignment alignment0, int v, int v1, int v2, Object object0) {
            if((v2 & 1) != 0) {
                list0 = itemSpecRequest$TextSelectionChanged0.spans;
            }
            if((v2 & 2) != 0) {
                editable0 = itemSpecRequest$TextSelectionChanged0.s;
            }
            if((v2 & 4) != 0) {
                alignment0 = itemSpecRequest$TextSelectionChanged0.alignment;
            }
            if((v2 & 8) != 0) {
                v = itemSpecRequest$TextSelectionChanged0.start;
            }
            if((v2 & 16) != 0) {
                v1 = itemSpecRequest$TextSelectionChanged0.end;
            }
            return itemSpecRequest$TextSelectionChanged0.copy(list0, editable0, alignment0, v, v1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TextSelectionChanged)) {
                return false;
            }
            if(!A.areEqual(this.spans, ((TextSelectionChanged)object0).spans)) {
                return false;
            }
            if(!A.areEqual(this.s, ((TextSelectionChanged)object0).s)) {
                return false;
            }
            if(!A.areEqual(this.alignment, ((TextSelectionChanged)object0).alignment)) {
                return false;
            }
            return this.start == ((TextSelectionChanged)object0).start ? this.end == ((TextSelectionChanged)object0).end : false;
        }

        public final Alignment getAlignment() {
            return this.alignment;
        }

        public final int getEnd() {
            return this.end;
        }

        public final Editable getS() {
            return this.s;
        }

        public final List getSpans() {
            return this.spans;
        }

        public final int getStart() {
            return this.start;
        }

        public final boolean hasLength() {
            return this.end > this.start;
        }

        @Override
        public int hashCode() {
            return this.end + j0.c(this.start, (this.alignment.hashCode() + (this.s.hashCode() + this.spans.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("TextSelectionChanged(spans=");
            stringBuilder0.append(this.spans);
            stringBuilder0.append(", s=");
            stringBuilder0.append(this.s);
            stringBuilder0.append(", alignment=");
            stringBuilder0.append(this.alignment);
            stringBuilder0.append(", start=");
            stringBuilder0.append(this.start);
            stringBuilder0.append(", end=");
            return e.l(this.end, ")", stringBuilder0);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\b\u0086\b\u0018\u0000  *\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001 B)\u0012\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001C\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ\u0016\u0010\r\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ<\u0010\u000F\u001A\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u000E\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007HÆ\u0001¢\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0012\u001A\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001A\u0010\u001A\u001A\u00020\u00192\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001A\u0010\u001BR#\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001C\u001A\u0004\b\u001D\u0010\fR\u001D\u0010\b\u001A\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001E\u001A\u0004\b\u001F\u0010\u000E¨\u0006!"}, d2 = {"Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/ItemSpec;", "T", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest;", "Lkotlin/Function1;", "Lkotlin/L;", "update", "Lkotlin/reflect/d;", "type", "<init>", "(LU7/l;Lkotlin/reflect/d;)V", "component1", "()LU7/l;", "component2", "()Lkotlin/reflect/d;", "copy", "(LU7/l;Lkotlin/reflect/d;)Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LU7/l;", "getUpdate", "Lkotlin/reflect/d;", "getType", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateItemSpec extends ItemSpecRequest {
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001A\b\u0012\u0004\u0012\u00028\u00010\t\"\u000E\b\u0001\u0010\u0005\u0018\u0001*\u0006\u0012\u0002\b\u00030\u00042\u0014\b\b\u0010\b\u001A\u000E\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec$Companion;", "", "<init>", "()V", "Lcom/kakao/keditor/plugin/itemspec/ItemSpec;", "T", "Lkotlin/Function1;", "Lkotlin/L;", "update", "Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;", "create", "(LU7/l;)Lcom/kakao/keditor/util/eventbus/ItemSpecRequest$UpdateItemSpec;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final UpdateItemSpec create(l l0) {
                A.checkNotNullParameter(l0, "update");
                A.reifiedOperationMarker(4, "T");
                return new UpdateItemSpec(l0, G.getOrCreateKotlinClass(ItemSpec.class));
            }
        }

        public static final Companion Companion;
        private final d type;
        private final l update;

        static {
            UpdateItemSpec.Companion = new Companion(null);
        }

        public UpdateItemSpec(l l0, d d0) {
            A.checkNotNullParameter(l0, "update");
            A.checkNotNullParameter(d0, "type");
            super();
            this.update = l0;
            this.type = d0;
        }

        public final l component1() {
            return this.update;
        }

        public final d component2() {
            return this.type;
        }

        public final UpdateItemSpec copy(l l0, d d0) {
            A.checkNotNullParameter(l0, "update");
            A.checkNotNullParameter(d0, "type");
            return new UpdateItemSpec(l0, d0);
        }

        public static UpdateItemSpec copy$default(UpdateItemSpec itemSpecRequest$UpdateItemSpec0, l l0, d d0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = itemSpecRequest$UpdateItemSpec0.update;
            }
            if((v & 2) != 0) {
                d0 = itemSpecRequest$UpdateItemSpec0.type;
            }
            return itemSpecRequest$UpdateItemSpec0.copy(l0, d0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof UpdateItemSpec)) {
                return false;
            }
            return A.areEqual(this.update, ((UpdateItemSpec)object0).update) ? A.areEqual(this.type, ((UpdateItemSpec)object0).type) : false;
        }

        public final d getType() {
            return this.type;
        }

        public final l getUpdate() {
            return this.update;
        }

        @Override
        public int hashCode() {
            return this.type.hashCode() + this.update.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "UpdateItemSpec(update=" + this.update + ", type=" + this.type + ")";
        }
    }

    public ItemSpecRequest() {
        super();
    }
}


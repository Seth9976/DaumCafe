package com.kakao.kandinsky.selector;

import U7.l;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/selector/SelectorEvent;", "", "()V", "MultipleSelector", "SingleSelector", "Lcom/kakao/kandinsky/selector/SelectorEvent$MultipleSelector;", "Lcom/kakao/kandinsky/selector/SelectorEvent$SingleSelector;", "selector_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class SelectorEvent {
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0018\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ\"\u0010\u0010\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u001A\b\u0002\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000FJ\u001A\u0010\u001B\u001A\u00020\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001B\u0010\u001CR\u001D\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001D\u001A\u0004\b\u001E\u0010\rR\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001F\u001A\u0004\b \u0010\u000FR)\u0010\t\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001A\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lcom/kakao/kandinsky/selector/SelectorEvent$MultipleSelector;", "Lcom/kakao/kandinsky/selector/SelectorEvent;", "", "Lcom/kakao/kandinsky/selector/SelectorImageDate;", "selectItems", "", "fixedIndex", "Lkotlin/Function1;", "Lkotlin/L;", "onSelect", "<init>", "(Ljava/util/List;ILU7/l;)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()LU7/l;", "copy", "(Ljava/util/List;ILU7/l;)Lcom/kakao/kandinsky/selector/SelectorEvent$MultipleSelector;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSelectItems", "I", "getFixedIndex", "LU7/l;", "getOnSelect", "selector_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class MultipleSelector extends SelectorEvent {
        public static final int $stable = 8;
        private final int fixedIndex;
        private final l onSelect;
        private final List selectItems;

        public MultipleSelector(List list0, int v, l l0) {
            A.checkNotNullParameter(list0, "selectItems");
            A.checkNotNullParameter(l0, "onSelect");
            super(null);
            this.selectItems = list0;
            this.fixedIndex = v;
            this.onSelect = l0;
        }

        public final List component1() {
            return this.selectItems;
        }

        public final int component2() {
            return this.fixedIndex;
        }

        public final l component3() {
            return this.onSelect;
        }

        public final MultipleSelector copy(List list0, int v, l l0) {
            A.checkNotNullParameter(list0, "selectItems");
            A.checkNotNullParameter(l0, "onSelect");
            return new MultipleSelector(list0, v, l0);
        }

        public static MultipleSelector copy$default(MultipleSelector selectorEvent$MultipleSelector0, List list0, int v, l l0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                list0 = selectorEvent$MultipleSelector0.selectItems;
            }
            if((v1 & 2) != 0) {
                v = selectorEvent$MultipleSelector0.fixedIndex;
            }
            if((v1 & 4) != 0) {
                l0 = selectorEvent$MultipleSelector0.onSelect;
            }
            return selectorEvent$MultipleSelector0.copy(list0, v, l0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof MultipleSelector)) {
                return false;
            }
            if(!A.areEqual(this.selectItems, ((MultipleSelector)object0).selectItems)) {
                return false;
            }
            return this.fixedIndex == ((MultipleSelector)object0).fixedIndex ? A.areEqual(this.onSelect, ((MultipleSelector)object0).onSelect) : false;
        }

        public final int getFixedIndex() {
            return this.fixedIndex;
        }

        public final l getOnSelect() {
            return this.onSelect;
        }

        public final List getSelectItems() {
            return this.selectItems;
        }

        @Override
        public int hashCode() {
            return this.onSelect.hashCode() + j0.c(this.fixedIndex, this.selectItems.hashCode() * 0x1F, 0x1F);
        }

        @Override
        public String toString() {
            return "MultipleSelector(selectItems=" + this.selectItems + ", fixedIndex=" + this.fixedIndex + ", onSelect=" + this.onSelect + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000BJ\u0016\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ\u001C\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000FJ\u001A\u0010\u001B\u001A\u00020\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001B\u0010\u001CR\u001D\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001D\u001A\u0004\b\u001E\u0010\rR\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001F\u001A\u0004\b \u0010\u000FR#\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001A\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lcom/kakao/kandinsky/selector/SelectorEvent$SingleSelector;", "Lcom/kakao/kandinsky/selector/SelectorEvent;", "", "Lcom/kakao/kandinsky/selector/SelectorImageDate;", "selectItems", "", "selectedIndex", "Lkotlin/Function1;", "Lkotlin/L;", "onSelect", "<init>", "(Ljava/util/List;ILU7/l;)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()LU7/l;", "copy", "(Ljava/util/List;ILU7/l;)Lcom/kakao/kandinsky/selector/SelectorEvent$SingleSelector;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSelectItems", "I", "getSelectedIndex", "LU7/l;", "getOnSelect", "selector_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class SingleSelector extends SelectorEvent {
        public static final int $stable = 8;
        private final l onSelect;
        private final List selectItems;
        private final int selectedIndex;

        public SingleSelector(List list0, int v, l l0) {
            A.checkNotNullParameter(list0, "selectItems");
            A.checkNotNullParameter(l0, "onSelect");
            super(null);
            this.selectItems = list0;
            this.selectedIndex = v;
            this.onSelect = l0;
        }

        public final List component1() {
            return this.selectItems;
        }

        public final int component2() {
            return this.selectedIndex;
        }

        public final l component3() {
            return this.onSelect;
        }

        public final SingleSelector copy(List list0, int v, l l0) {
            A.checkNotNullParameter(list0, "selectItems");
            A.checkNotNullParameter(l0, "onSelect");
            return new SingleSelector(list0, v, l0);
        }

        public static SingleSelector copy$default(SingleSelector selectorEvent$SingleSelector0, List list0, int v, l l0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                list0 = selectorEvent$SingleSelector0.selectItems;
            }
            if((v1 & 2) != 0) {
                v = selectorEvent$SingleSelector0.selectedIndex;
            }
            if((v1 & 4) != 0) {
                l0 = selectorEvent$SingleSelector0.onSelect;
            }
            return selectorEvent$SingleSelector0.copy(list0, v, l0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof SingleSelector)) {
                return false;
            }
            if(!A.areEqual(this.selectItems, ((SingleSelector)object0).selectItems)) {
                return false;
            }
            return this.selectedIndex == ((SingleSelector)object0).selectedIndex ? A.areEqual(this.onSelect, ((SingleSelector)object0).onSelect) : false;
        }

        public final l getOnSelect() {
            return this.onSelect;
        }

        public final List getSelectItems() {
            return this.selectItems;
        }

        public final int getSelectedIndex() {
            return this.selectedIndex;
        }

        @Override
        public int hashCode() {
            return this.onSelect.hashCode() + j0.c(this.selectedIndex, this.selectItems.hashCode() * 0x1F, 0x1F);
        }

        @Override
        public String toString() {
            return "SingleSelector(selectItems=" + this.selectItems + ", selectedIndex=" + this.selectedIndex + ", onSelect=" + this.onSelect + ")";
        }
    }

    public static final int $stable;

    private SelectorEvent() {
        super();
    }

    public SelectorEvent(s s0) {
        this();
    }
}


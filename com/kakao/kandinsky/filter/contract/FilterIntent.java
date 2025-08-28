package com.kakao.kandinsky.filter.contract;

import O.l;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000B\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000B\f\u0082\u0001\u000B\r\u000E\u000F\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "", "Cancel", "ChangeCurrentFeatureMenu", "ChangeEffectValue", "ChangeFilter", "ChangeFilterIntensity", "ClickEffectMenu", "Init", "OnActivityDestroy", "Reset", "UpdateContentBounds", "UpdatePhoto", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$Cancel;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeCurrentFeatureMenu;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeEffectValue;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeFilter;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeFilterIntensity;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$ClickEffectMenu;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$Init;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$OnActivityDestroy;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$Reset;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent$UpdatePhoto;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface FilterIntent {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$Cancel;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Cancel implements FilterIntent {
        public static final int $stable;
        public static final Cancel INSTANCE;

        static {
            Cancel.INSTANCE = new Cancel();
        }

        private Cancel() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Cancel;
        }

        @Override
        public int hashCode() {
            return 0xD1ED4458;
        }

        @Override
        public String toString() {
            return "Cancel";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeCurrentFeatureMenu;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "featureMenu", "Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "(Lcom/kakao/kandinsky/filter/contract/FeatureMenu;)V", "getFeatureMenu", "()Lcom/kakao/kandinsky/filter/contract/FeatureMenu;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeCurrentFeatureMenu implements FilterIntent {
        public static final int $stable;
        private final FeatureMenu featureMenu;

        public ChangeCurrentFeatureMenu(FeatureMenu featureMenu0) {
            A.checkNotNullParameter(featureMenu0, "featureMenu");
            super();
            this.featureMenu = featureMenu0;
        }

        public final FeatureMenu component1() {
            return this.featureMenu;
        }

        public final ChangeCurrentFeatureMenu copy(FeatureMenu featureMenu0) {
            A.checkNotNullParameter(featureMenu0, "featureMenu");
            return new ChangeCurrentFeatureMenu(featureMenu0);
        }

        public static ChangeCurrentFeatureMenu copy$default(ChangeCurrentFeatureMenu filterIntent$ChangeCurrentFeatureMenu0, FeatureMenu featureMenu0, int v, Object object0) {
            if((v & 1) != 0) {
                featureMenu0 = filterIntent$ChangeCurrentFeatureMenu0.featureMenu;
            }
            return filterIntent$ChangeCurrentFeatureMenu0.copy(featureMenu0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeCurrentFeatureMenu ? this.featureMenu == ((ChangeCurrentFeatureMenu)object0).featureMenu : false;
        }

        public final FeatureMenu getFeatureMenu() {
            return this.featureMenu;
        }

        @Override
        public int hashCode() {
            return this.featureMenu.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeCurrentFeatureMenu(featureMenu=" + this.featureMenu + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeEffectValue;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "value", "", "(F)V", "getValue", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeEffectValue implements FilterIntent {
        public static final int $stable;
        private final float value;

        public ChangeEffectValue(float f) {
            super();
            this.value = f;
        }

        public final float component1() {
            return this.value;
        }

        public final ChangeEffectValue copy(float f) {
            return new ChangeEffectValue(f);
        }

        public static ChangeEffectValue copy$default(ChangeEffectValue filterIntent$ChangeEffectValue0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = filterIntent$ChangeEffectValue0.value;
            }
            return filterIntent$ChangeEffectValue0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeEffectValue ? Float.compare(this.value, ((ChangeEffectValue)object0).value) == 0 : false;
        }

        public final float getValue() {
            return this.value;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.value);
        }

        @Override
        public String toString() {
            return "ChangeEffectValue(value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeFilter;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "filter", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "(Lcom/kakao/kandinsky/core/kdphoto/Filter;)V", "getFilter", "()Lcom/kakao/kandinsky/core/kdphoto/Filter;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeFilter implements FilterIntent {
        public static final int $stable;
        private final Filter filter;

        public ChangeFilter(Filter filter0) {
            A.checkNotNullParameter(filter0, "filter");
            super();
            this.filter = filter0;
        }

        public final Filter component1() {
            return this.filter;
        }

        public final ChangeFilter copy(Filter filter0) {
            A.checkNotNullParameter(filter0, "filter");
            return new ChangeFilter(filter0);
        }

        public static ChangeFilter copy$default(ChangeFilter filterIntent$ChangeFilter0, Filter filter0, int v, Object object0) {
            if((v & 1) != 0) {
                filter0 = filterIntent$ChangeFilter0.filter;
            }
            return filterIntent$ChangeFilter0.copy(filter0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeFilter ? A.areEqual(this.filter, ((ChangeFilter)object0).filter) : false;
        }

        public final Filter getFilter() {
            return this.filter;
        }

        @Override
        public int hashCode() {
            return this.filter.hashCode();
        }

        @Override
        public String toString() {
            return "ChangeFilter(filter=" + this.filter + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$ChangeFilterIntensity;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "value", "", "(F)V", "getValue", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ChangeFilterIntensity implements FilterIntent {
        public static final int $stable;
        private final float value;

        public ChangeFilterIntensity(float f) {
            super();
            this.value = f;
        }

        public final float component1() {
            return this.value;
        }

        public final ChangeFilterIntensity copy(float f) {
            return new ChangeFilterIntensity(f);
        }

        public static ChangeFilterIntensity copy$default(ChangeFilterIntensity filterIntent$ChangeFilterIntensity0, float f, int v, Object object0) {
            if((v & 1) != 0) {
                f = filterIntent$ChangeFilterIntensity0.value;
            }
            return filterIntent$ChangeFilterIntensity0.copy(f);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ChangeFilterIntensity ? Float.compare(this.value, ((ChangeFilterIntensity)object0).value) == 0 : false;
        }

        public final float getValue() {
            return this.value;
        }

        @Override
        public int hashCode() {
            return Float.hashCode(this.value);
        }

        @Override
        public String toString() {
            return "ChangeFilterIntensity(value=" + this.value + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$ClickEffectMenu;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "menu", "Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "(Lcom/kakao/kandinsky/filter/contract/EffectMenu;)V", "getMenu", "()Lcom/kakao/kandinsky/filter/contract/EffectMenu;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ClickEffectMenu implements FilterIntent {
        public static final int $stable;
        private final EffectMenu menu;

        public ClickEffectMenu(EffectMenu effectMenu0) {
            A.checkNotNullParameter(effectMenu0, "menu");
            super();
            this.menu = effectMenu0;
        }

        public final EffectMenu component1() {
            return this.menu;
        }

        public final ClickEffectMenu copy(EffectMenu effectMenu0) {
            A.checkNotNullParameter(effectMenu0, "menu");
            return new ClickEffectMenu(effectMenu0);
        }

        public static ClickEffectMenu copy$default(ClickEffectMenu filterIntent$ClickEffectMenu0, EffectMenu effectMenu0, int v, Object object0) {
            if((v & 1) != 0) {
                effectMenu0 = filterIntent$ClickEffectMenu0.menu;
            }
            return filterIntent$ClickEffectMenu0.copy(effectMenu0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof ClickEffectMenu ? this.menu == ((ClickEffectMenu)object0).menu : false;
        }

        public final EffectMenu getMenu() {
            return this.menu;
        }

        @Override
        public int hashCode() {
            return this.menu.hashCode();
        }

        @Override
        public String toString() {
            return "ClickEffectMenu(menu=" + this.menu + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001A\u00020\u00032\b\u0010\t\u001A\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000B\u001A\u00020\fHÖ\u0001J\t\u0010\r\u001A\u00020\u000EHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\u0005¨\u0006\u000F"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$Init;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "isSingleImage", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Init implements FilterIntent {
        public static final int $stable;
        private final boolean isSingleImage;

        public Init(boolean z) {
            super();
            this.isSingleImage = z;
        }

        public final boolean component1() {
            return this.isSingleImage;
        }

        public final Init copy(boolean z) {
            return new Init(z);
        }

        public static Init copy$default(Init filterIntent$Init0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = filterIntent$Init0.isSingleImage;
            }
            return filterIntent$Init0.copy(z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Init ? this.isSingleImage == ((Init)object0).isSingleImage : false;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isSingleImage);
        }

        public final boolean isSingleImage() {
            return this.isSingleImage;
        }

        @Override
        public String toString() {
            return "Init(isSingleImage=" + this.isSingleImage + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$OnActivityDestroy;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class OnActivityDestroy implements FilterIntent {
        public static final int $stable;
        public static final OnActivityDestroy INSTANCE;

        static {
            OnActivityDestroy.INSTANCE = new OnActivityDestroy();
        }

        private OnActivityDestroy() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof OnActivityDestroy;
        }

        @Override
        public int hashCode() {
            return 0xAC5D096E;
        }

        @Override
        public String toString() {
            return "OnActivityDestroy";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001A\u00020\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001A\u00020\bHÖ\u0001J\t\u0010\t\u001A\u00020\nHÖ\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$Reset;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Reset implements FilterIntent {
        public static final int $stable;
        public static final Reset INSTANCE;

        static {
            Reset.INSTANCE = new Reset();
        }

        private Reset() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Reset;
        }

        @Override
        public int hashCode() {
            return 0x8379D3B1;
        }

        @Override
        public String toString() {
            return "Reset";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001A\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$UpdateContentBounds;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "LO/l;", "rect", "<init>", "(LO/l;)V", "component1", "()LO/l;", "copy", "(LO/l;)Lcom/kakao/kandinsky/filter/contract/FilterIntent$UpdateContentBounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "LO/l;", "getRect", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdateContentBounds implements FilterIntent {
        public static final int $stable;
        private final l rect;

        public UpdateContentBounds(l l0) {
            A.checkNotNullParameter(l0, "rect");
            super();
            this.rect = l0;
        }

        public final l component1() {
            return this.rect;
        }

        public final UpdateContentBounds copy(l l0) {
            A.checkNotNullParameter(l0, "rect");
            return new UpdateContentBounds(l0);
        }

        public static UpdateContentBounds copy$default(UpdateContentBounds filterIntent$UpdateContentBounds0, l l0, int v, Object object0) {
            if((v & 1) != 0) {
                l0 = filterIntent$UpdateContentBounds0.rect;
            }
            return filterIntent$UpdateContentBounds0.copy(l0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdateContentBounds ? A.areEqual(this.rect, ((UpdateContentBounds)object0).rect) : false;
        }

        public final l getRect() {
            return this.rect;
        }

        @Override
        public int hashCode() {
            return this.rect.hashCode();
        }

        @Override
        public String toString() {
            return "UpdateContentBounds(rect=" + this.rect + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/kandinsky/filter/contract/FilterIntent$UpdatePhoto;", "Lcom/kakao/kandinsky/filter/contract/FilterIntent;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class UpdatePhoto implements FilterIntent {
        public static final int $stable;
        private final KDPhoto photo;

        public UpdatePhoto(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            super();
            this.photo = kDPhoto0;
        }

        public final KDPhoto component1() {
            return this.photo;
        }

        public final UpdatePhoto copy(KDPhoto kDPhoto0) {
            A.checkNotNullParameter(kDPhoto0, "photo");
            return new UpdatePhoto(kDPhoto0);
        }

        public static UpdatePhoto copy$default(UpdatePhoto filterIntent$UpdatePhoto0, KDPhoto kDPhoto0, int v, Object object0) {
            if((v & 1) != 0) {
                kDPhoto0 = filterIntent$UpdatePhoto0.photo;
            }
            return filterIntent$UpdatePhoto0.copy(kDPhoto0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof UpdatePhoto ? A.areEqual(this.photo, ((UpdatePhoto)object0).photo) : false;
        }

        public final KDPhoto getPhoto() {
            return this.photo;
        }

        @Override
        public int hashCode() {
            return this.photo.hashCode();
        }

        @Override
        public String toString() {
            return "UpdatePhoto(photo=" + this.photo + ")";
        }
    }

}


package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class i {
    public static final i COMPACT;
    public static final i COMPACT_WITHOUT_SUPERTYPES;
    public static final i COMPACT_WITH_MODIFIERS;
    public static final i COMPACT_WITH_SHORT_TYPES;
    public static final f Companion;
    public static final i DEBUG_TEXT;
    public static final i FQ_NAMES_IN_TYPES;
    public static final i FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS;
    public static final i HTML;
    public static final i ONLY_NAMES_WITH_SHORT_TYPES;
    public static final i SHORT_NAMES_IN_TYPES;

    static {
        f f0 = new f(null);
        i.Companion = f0;
        i.COMPACT_WITH_MODIFIERS = f0.withOptions(DescriptorRenderer.Companion.COMPACT_WITH_MODIFIERS.1.INSTANCE);
        i.COMPACT = f0.withOptions(DescriptorRenderer.Companion.COMPACT.1.INSTANCE);
        i.COMPACT_WITHOUT_SUPERTYPES = f0.withOptions(DescriptorRenderer.Companion.COMPACT_WITHOUT_SUPERTYPES.1.INSTANCE);
        i.COMPACT_WITH_SHORT_TYPES = f0.withOptions(DescriptorRenderer.Companion.COMPACT_WITH_SHORT_TYPES.1.INSTANCE);
        i.ONLY_NAMES_WITH_SHORT_TYPES = f0.withOptions(DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1.INSTANCE);
        i.FQ_NAMES_IN_TYPES = f0.withOptions(DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES.1.INSTANCE);
        i.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS = f0.withOptions(DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1.INSTANCE);
        i.SHORT_NAMES_IN_TYPES = f0.withOptions(DescriptorRenderer.Companion.SHORT_NAMES_IN_TYPES.1.INSTANCE);
        i.DEBUG_TEXT = f0.withOptions(DescriptorRenderer.Companion.DEBUG_TEXT.1.INSTANCE);
        i.HTML = f0.withOptions(DescriptorRenderer.Companion.HTML.1.INSTANCE);
    }

    public i() {
        super();
    }

    public abstract String render(m arg1);

    public abstract String renderAnnotation(d arg1, AnnotationUseSiteTarget arg2);

    public static String renderAnnotation$default(i i0, d d0, AnnotationUseSiteTarget annotationUseSiteTarget0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if((v & 2) != 0) {
            annotationUseSiteTarget0 = null;
        }
        return i0.renderAnnotation(d0, annotationUseSiteTarget0);
    }

    public abstract String renderFlexibleType(String arg1, String arg2, n arg3);

    public abstract String renderFqName(kotlin.reflect.jvm.internal.impl.name.f arg1);

    public abstract String renderName(kotlin.reflect.jvm.internal.impl.name.i arg1, boolean arg2);

    public abstract String renderType(L arg1);

    public abstract String renderTypeProjection(E0 arg1);

    public final i withOptions(l l0) {
        A.checkNotNullParameter(l0, "changeOptions");
        A.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl0 = ((DescriptorRendererImpl)this).getOptions().copy();
        l0.invoke(descriptorRendererOptionsImpl0);
        descriptorRendererOptionsImpl0.lock();
        return new DescriptorRendererImpl(descriptorRendererOptionsImpl0);
    }
}


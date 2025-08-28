package kotlin.reflect.jvm.internal.impl.load.kotlin;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class AbstractBinaryClassAnnotationLoader.PropertyRelatedElement extends Enum {
    private static final AbstractBinaryClassAnnotationLoader.PropertyRelatedElement[] $VALUES;
    public static final enum AbstractBinaryClassAnnotationLoader.PropertyRelatedElement BACKING_FIELD;
    public static final enum AbstractBinaryClassAnnotationLoader.PropertyRelatedElement DELEGATE_FIELD;
    public static final enum AbstractBinaryClassAnnotationLoader.PropertyRelatedElement PROPERTY;

    private static final AbstractBinaryClassAnnotationLoader.PropertyRelatedElement[] $values() [...] // Inlined contents

    static {
        AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.PROPERTY = new AbstractBinaryClassAnnotationLoader.PropertyRelatedElement("PROPERTY", 0);
        AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.BACKING_FIELD = new AbstractBinaryClassAnnotationLoader.PropertyRelatedElement("BACKING_FIELD", 1);
        AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.DELEGATE_FIELD = new AbstractBinaryClassAnnotationLoader.PropertyRelatedElement("DELEGATE_FIELD", 2);
        AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.$VALUES = new AbstractBinaryClassAnnotationLoader.PropertyRelatedElement[]{AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.PROPERTY, AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.BACKING_FIELD, AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.DELEGATE_FIELD};
    }

    private AbstractBinaryClassAnnotationLoader.PropertyRelatedElement(String s, int v) {
        super(s, v);
    }

    public static AbstractBinaryClassAnnotationLoader.PropertyRelatedElement valueOf(String s) {
        return (AbstractBinaryClassAnnotationLoader.PropertyRelatedElement)Enum.valueOf(AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.class, s);
    }

    public static AbstractBinaryClassAnnotationLoader.PropertyRelatedElement[] values() {
        return (AbstractBinaryClassAnnotationLoader.PropertyRelatedElement[])AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.$VALUES.clone();
    }
}


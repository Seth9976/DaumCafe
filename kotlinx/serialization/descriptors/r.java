package kotlinx.serialization.descriptors;

import java.util.List;

public interface r {
    List getAnnotations();

    List getElementAnnotations(int arg1);

    r getElementDescriptor(int arg1);

    int getElementIndex(String arg1);

    String getElementName(int arg1);

    int getElementsCount();

    z getKind();

    String getSerialName();

    boolean isElementOptional(int arg1);

    boolean isInline();

    boolean isNullable();
}


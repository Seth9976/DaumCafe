package com.google.common.collect;

import java.util.Iterator;

public interface I5 extends Iterator {
    @Override
    Object next();

    Object peek();

    @Override
    void remove();
}


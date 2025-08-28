package h4;

public interface b {
    a allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(a arg1);

    void release(a[] arg1);

    void trim();
}


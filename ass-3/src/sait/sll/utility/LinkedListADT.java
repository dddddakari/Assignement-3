package sait.sll.utility;

/**
 * Abstract data type for a linked list.
 */
public interface LinkedListADT<T>
{
    boolean isEmpty();

    void clear();

    void append(T data);

    void prepend(T data);

    void insert(T data, int index) throws IndexOutOfBoundsException;

    void replace(T data, int index) throws IndexOutOfBoundsException;

    int size();

    void delete(int index) throws IndexOutOfBoundsException;

    T retrieve(int index) throws IndexOutOfBoundsException;

    int indexOf(T data);

    boolean contains(T data);

    // Aliases used by tests
    T get(int index) throws IndexOutOfBoundsException;

    void set(T data, int index) throws IndexOutOfBoundsException;

    void remove(int index) throws IndexOutOfBoundsException;
}
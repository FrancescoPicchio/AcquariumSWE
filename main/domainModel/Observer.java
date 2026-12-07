package main.domainModel;

public interface Observer<T> {
    // FIXME maybe specify more instead of using Object?
    void update(T data);
}

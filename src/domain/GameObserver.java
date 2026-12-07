package domain;


public interface GameObserver {
    void onEvent(String message);
}
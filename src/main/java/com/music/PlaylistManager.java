package com.music;

import com.music.strategies.SequentialPlay;

import java.util.ArrayList;
import java.util.List;

public class PlaylistManager {
    private List<Song> playlist = new ArrayList<>();
    private List<PlaylistObserver> observers = new ArrayList<>();
    private PlayStrategy strategy = new SequentialPlay();
    private String strategyName = "Sequential";
    private int currentIndex = -1;

    public void addObserver(PlaylistObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (PlaylistObserver observer : observers) {
            observer.updatePlaylist(new ArrayList<>(playlist));
        }
    }

    public void setStrategy(PlayStrategy newStrategy, String strategyName) {
        this.strategy = newStrategy;
        this.strategyName = strategyName;
        notifyObservers();
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void addSong(Song song) {
        playlist.add(song);
        notifyObservers();
    }

    public void removeSong(int index) {
        if (index >= 0 && index < playlist.size()) {
            playlist.remove(index);

            if (playlist.isEmpty()) {
                currentIndex = -1;
            } else if (currentIndex >= playlist.size()) {
                currentIndex = 0;
            }

            notifyObservers();
        }
    }

    public List<Song> getPlaylist() {
        return new ArrayList<>(playlist);
    }

    public Song getNextSong() {
        if (playlist.isEmpty()) {
            return null;
        }

        if (currentIndex == -1) {
            currentIndex = 0;
        } else {
            currentIndex = strategy.getNextSongIndex(playlist, currentIndex);
        }

        return playlist.get(currentIndex);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }
}

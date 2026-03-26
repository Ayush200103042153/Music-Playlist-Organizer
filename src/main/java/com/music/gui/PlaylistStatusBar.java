package com.music.gui;

import com.music.PlaylistManager;
import com.music.PlaylistObserver;
import com.music.Song;

import javax.swing.*;
import java.util.List;

public class PlaylistStatusBar extends JLabel implements PlaylistObserver {
    private PlaylistManager playlistManager;

    public PlaylistStatusBar(PlaylistManager playlistManager) {
        this.playlistManager = playlistManager;
        setText("Playlist: 0 songs | Strategy: Sequential");
    }

    @Override
    public void updatePlaylist(List<Song> playlist) {
        setText("Playlist: " + playlist.size() + " songs | Strategy: " + playlistManager.getStrategyName());
    }
}

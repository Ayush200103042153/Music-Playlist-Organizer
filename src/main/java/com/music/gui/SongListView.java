package com.music.gui;

import com.music.PlaylistObserver;
import com.music.Song;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SongListView extends JPanel implements PlaylistObserver {
    private DefaultListModel<Song> listModel;
    private JList<Song> songList;

    public SongListView() {
        setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        songList = new JList<>(listModel);

        add(new JScrollPane(songList), BorderLayout.CENTER);
    }

    @Override
    public void updatePlaylist(List<Song> playlist) {
        listModel.clear();
        for (Song song : playlist) {
            listModel.addElement(song);
        }
    }

    public int getSelectedIndex() {
        return songList.getSelectedIndex();
    }

    public void highlightSong(int index) {
        if (index >= 0 && index < listModel.size()) {
            songList.setSelectedIndex(index);
            songList.ensureIndexIsVisible(index);
        }
    }
}

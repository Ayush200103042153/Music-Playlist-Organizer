package com.music.gui;

import com.music.PlaylistManager;
import com.music.Song;
import com.music.strategies.RepeatOnePlay;
import com.music.strategies.SequentialPlay;
import com.music.strategies.ShufflePlay;

import javax.swing.*;
import java.awt.*;

public class StrategySelectorPanel extends JPanel {
    private PlaylistManager playlistManager;
    private SongListView songListView;

    private JTextField titleField;
    private JTextField artistField;
    private JTextField durationField;

    public StrategySelectorPanel(PlaylistManager manager, SongListView songListView) {
        this.playlistManager = manager;
        this.songListView = songListView;

        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        titleField = new JTextField();
        artistField = new JTextField();
        durationField = new JTextField();

        inputPanel.add(new JLabel("Title"));
        inputPanel.add(new JLabel("Artist"));
        inputPanel.add(new JLabel("Duration (sec)"));
        inputPanel.add(new JLabel(""));

        inputPanel.add(titleField);
        inputPanel.add(artistField);
        inputPanel.add(durationField);

        JButton addButton = new JButton("Add Song");
        inputPanel.add(addButton);

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton removeButton = new JButton("Remove Selected");
        JButton sequentialBtn = new JButton("Sequential");
        JButton shuffleBtn = new JButton("Shuffle");
        JButton repeatBtn = new JButton("Repeat One");
        JButton nextBtn = new JButton("▶ Next Song");

        addButton.addActionListener(e -> addSong());
        removeButton.addActionListener(e -> removeSelectedSong());

        sequentialBtn.addActionListener(e ->
            playlistManager.setStrategy(new SequentialPlay(), "Sequential")
        );

        shuffleBtn.addActionListener(e ->
            playlistManager.setStrategy(new ShufflePlay(), "Shuffle")
        );

        repeatBtn.addActionListener(e ->
            playlistManager.setStrategy(new RepeatOnePlay(), "Repeat One")
        );

        nextBtn.addActionListener(e -> {
            Song next = playlistManager.getNextSong();
            if (next != null) {
                songListView.highlightSong(playlistManager.getCurrentIndex());
                JOptionPane.showMessageDialog(this, "Playing: " + next);
            } else {
                JOptionPane.showMessageDialog(this, "Playlist empty!");
            }
        });

        buttonPanel.add(removeButton);
        buttonPanel.add(sequentialBtn);
        buttonPanel.add(shuffleBtn);
        buttonPanel.add(repeatBtn);
        buttonPanel.add(nextBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addSong() {
        String title = titleField.getText().trim();
        String artist = artistField.getText().trim();
        String durationText = durationField.getText().trim();

        if (title.isEmpty() || artist.isEmpty() || durationText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            int duration = Integer.parseInt(durationText);
            playlistManager.addSong(new Song(title, artist, duration));

            titleField.setText("");
            artistField.setText("");
            durationField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Duration must be a number.");
        }
    }

    private void removeSelectedSong() {
        int selectedIndex = songListView.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a song to remove.");
            return;
        }

        playlistManager.removeSong(selectedIndex);
    }
}

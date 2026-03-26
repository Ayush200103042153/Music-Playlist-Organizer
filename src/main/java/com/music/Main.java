package com.music;

import com.music.gui.PlaylistStatusBar;
import com.music.gui.SongListView;
import com.music.gui.StrategySelectorPanel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlaylistManager manager = new PlaylistManager();

            JFrame frame = new JFrame("Music Playlist Organizer");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            SongListView songList = new SongListView();
            PlaylistStatusBar statusBar = new PlaylistStatusBar(manager);
            StrategySelectorPanel strategyPanel = new StrategySelectorPanel(manager, songList);

            manager.addObserver(songList);
            manager.addObserver(statusBar);

            loadDemoSongs(manager);

            frame.add(statusBar, BorderLayout.NORTH);
            frame.add(songList, BorderLayout.CENTER);
            frame.add(strategyPanel, BorderLayout.SOUTH);

            frame.setSize(750, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static void loadDemoSongs(PlaylistManager manager) {
        manager.addSong(new Song("Shape of You", "Ed Sheeran", 232));
        manager.addSong(new Song("Blinding Lights", "The Weeknd", 200));
        manager.addSong(new Song("Levitating", "Dua Lipa", 203));
        manager.addSong(new Song("Perfect", "Ed Sheeran", 263));
        manager.addSong(new Song("Closer", "The Chainsmokers", 244));
        manager.addSong(new Song("Senorita", "Shawn Mendes", 191));
        manager.addSong(new Song("Stay", "Justin Bieber", 141));
        manager.addSong(new Song("Believer", "Imagine Dragons", 204));
        manager.addSong(new Song("Thunder", "Imagine Dragons", 187));
        manager.addSong(new Song("Bad Guy", "Billie Eilish", 194));
        manager.addSong(new Song("Happier", "Marshmello", 214));
        manager.addSong(new Song("Attention", "Charlie Puth", 211));
        manager.addSong(new Song("Memories", "Maroon 5", 189));
        manager.addSong(new Song("Counting Stars", "OneRepublic", 257));
        manager.addSong(new Song("Love Me Like You Do", "Ellie Goulding", 253));
        manager.addSong(new Song("Starboy", "The Weeknd", 230));
        manager.addSong(new Song("Faded", "Alan Walker", 212));
        manager.addSong(new Song("Cheap Thrills", "Sia", 225));
        manager.addSong(new Song("Girls Like You", "Maroon 5", 235));
        manager.addSong(new Song("Roar", "Katy Perry", 223));
        manager.addSong(new Song("Dark Horse", "Katy Perry", 215));
        manager.addSong(new Song("See You Again", "Wiz Khalifa", 229));
        manager.addSong(new Song("Someone You Loved", "Lewis Capaldi", 182));
        manager.addSong(new Song("Sunflower", "Post Malone", 158));
        manager.addSong(new Song("Heat Waves", "Glass Animals", 239));
        manager.addSong(new Song("As It Was", "Harry Styles", 167));
        manager.addSong(new Song("Calm Down", "Rema", 239));
        manager.addSong(new Song("Peaches", "Justin Bieber", 198));
        manager.addSong(new Song("Unstoppable", "Sia", 217));
        manager.addSong(new Song("Photograph", "Ed Sheeran", 258));
        manager.addSong(new Song("Let Me Love You", "DJ Snake", 205));
        manager.addSong(new Song("Watermelon Sugar", "Harry Styles", 174));
        manager.addSong(new Song("Industry Baby", "Lil Nas X", 212));
    }
}

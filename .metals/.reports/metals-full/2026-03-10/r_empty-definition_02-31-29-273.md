error id: file:///C:/Users/AYUSH%20PATEL/Desktop/msrk1/src/main/java/com/music/Main.java:_empty_/PlaylistStatusBar#
file:///C:/Users/AYUSH%20PATEL/Desktop/msrk1/src/main/java/com/music/Main.java
empty definition using pc, found symbol in pc: _empty_/PlaylistStatusBar#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 653
uri: file:///C:/Users/AYUSH%20PATEL/Desktop/msrk1/src/main/java/com/music/Main.java
text:
```scala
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

            JFrame frame = new JFrame("Music Playlist Organizer - Observer + Strategy");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            SongListView songList = new SongListView();
            PlaylistS@@tatusBar statusBar = new PlaylistStatusBar(manager);
            StrategySelectorPanel strategyPanel = new StrategySelectorPanel(manager, songList);

            manager.addObserver(songList);
            manager.addObserver(statusBar);

            manager.addSong(new Song("Shape of You", "Ed Sheeran", 232));
            manager.addSong(new Song("Blinding Lights", "The Weeknd", 200));
            manager.addSong(new Song("Levitating", "Dua Lipa", 203));

            frame.add(statusBar, BorderLayout.NORTH);
            frame.add(songList, BorderLayout.CENTER);
            frame.add(strategyPanel, BorderLayout.SOUTH);

            frame.setSize(750, 450);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/PlaylistStatusBar#
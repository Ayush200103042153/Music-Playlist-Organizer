
package com.music.strategies;

import com.music.PlayStrategy;
import com.music.Song;
import java.util.List;

public class SequentialPlay implements PlayStrategy {
    @Override
    public int getNextSongIndex(List<Song> playlist, int currentIndex) {
        return (currentIndex + 1) % playlist.size();
    }
}

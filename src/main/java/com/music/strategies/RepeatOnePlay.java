
package com.music.strategies;

import com.music.PlayStrategy;
import com.music.Song;
import java.util.List;

public class RepeatOnePlay implements PlayStrategy {
    @Override
    public int getNextSongIndex(List<Song> playlist, int currentIndex) {
        return currentIndex;
    }
}

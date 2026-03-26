
package com.music.strategies;

import com.music.PlayStrategy;
import com.music.Song;
import java.util.List;
import java.util.Random;

public class ShufflePlay implements PlayStrategy {
    private Random random = new Random();

    @Override
    public int getNextSongIndex(List<Song> playlist, int currentIndex) {
        return random.nextInt(playlist.size());
    }
}

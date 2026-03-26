
package com.music;

import java.util.List;

public interface PlayStrategy {
    int getNextSongIndex(List<Song> playlist, int currentIndex);
}
